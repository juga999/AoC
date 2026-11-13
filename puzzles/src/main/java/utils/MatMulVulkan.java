package utils;

import java.lang.foreign.Arena;
import java.lang.foreign.FunctionDescriptor;
import java.lang.foreign.Linker;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.SymbolLookup;
import java.lang.invoke.MethodHandle;
import java.util.Arrays;

import static java.lang.foreign.ValueLayout.ADDRESS;
import static java.lang.foreign.ValueLayout.JAVA_INT;

public class MatMulVulkan implements AutoCloseable {

    private static final Linker LINKER = Linker.nativeLinker();

    private static final SymbolLookup LIB =
            SymbolLookup.libraryLookup(
                    "/home/jgaston/projets/perso/matmul-vulkan/release/libmatmul_vulkan.so",
                    Arena.global());

    private final MethodHandle matmulContextDestroyMethod;
    private final MethodHandle matmulComputeMethod;

    private MemorySegment handle;

    public MatMulVulkan(int m, int k, int n) {
        MemorySegment matmulContextCreateSymbol = LIB.find("matmul_context_create").orElseThrow();
        MemorySegment matmulComputeSymbol = LIB.find("matmul_compute").orElseThrow();
        MemorySegment matmulContextDestroySymbol = LIB.find("matmul_context_destroy").orElseThrow();

        matmulContextDestroyMethod = LINKER.downcallHandle(
                matmulContextDestroySymbol,
                FunctionDescriptor.ofVoid(ADDRESS));

        matmulComputeMethod = LINKER.downcallHandle(matmulComputeSymbol,
                FunctionDescriptor.ofVoid(ADDRESS, ADDRESS, ADDRESS, ADDRESS));

        MethodHandle matmulContextCreateMethod = LINKER.downcallHandle(
                matmulContextCreateSymbol,
                FunctionDescriptor.of(ADDRESS, ADDRESS, JAVA_INT, JAVA_INT, JAVA_INT)
        );

        try (Arena arena = Arena.ofConfined()) {
            MemorySegment shaderPath = arena.allocateFrom("/home/jgaston/projets/perso/matmul-vulkan/release/matmul.spv");

            handle = (MemorySegment) matmulContextCreateMethod.invokeExact(shaderPath, m, k, n);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    void compute(Integer[] matrixA, Integer[] matrixB, Integer[] result) {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment nativeMatrixA =
                    arena.allocate(JAVA_INT, matrixA.length);

            MemorySegment nativeMatrixB =
                    arena.allocate(JAVA_INT, matrixB.length);

            MemorySegment nativeMatrixC =
                    arena.allocate(JAVA_INT, result.length);

            for (int i = 0; i < matrixA.length; ++i) {
                nativeMatrixA.setAtIndex(JAVA_INT, i, matrixA[i]);
            }

            for (int i = 0; i < matrixB.length; ++i) {
                nativeMatrixB.setAtIndex(JAVA_INT, i, matrixB[i]);
            }

            try {
                matmulComputeMethod.invokeExact(handle,
                        nativeMatrixA, nativeMatrixB, nativeMatrixC);
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }

            Arrays.setAll(result, i -> nativeMatrixC.getAtIndex(JAVA_INT, i));
        }
    }

    @Override
    public void close() {
        if (handle == null) {
            return;
        }

        try {
            matmulContextDestroyMethod.invokeExact(handle);
        } catch (Throwable e) {
            throw new RuntimeException("Destruction failed", e);
        } finally {
            handle = null;
        }
    }

}
