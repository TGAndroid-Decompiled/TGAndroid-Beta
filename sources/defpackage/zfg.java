package defpackage;

import java.util.Arrays;
public abstract class zfg {
    public static py4[] a(py4[] py4VarArr, py4[] py4VarArr2, long[] jArr) {
        py4[] py4VarArr3 = (py4[]) py4VarArr2.clone();
        Arrays.sort(py4VarArr3, new b23((byte) 23));
        long[] jArr2 = new long[py4VarArr3.length];
        for (int i = 0; i < py4VarArr3.length; i++) {
            jArr2[i] = py4VarArr3[i].b();
        }
        py4[] py4VarArr4 = new py4[py4VarArr.length];
        int i2 = 0;
        boolean z = false;
        for (py4 py4Var : py4VarArr) {
            long b = py4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (py4Var.c(py4VarArr3[binarySearch])) {
                    py4VarArr3[binarySearch] = py4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    py4VarArr4[i2] = py4Var;
                    i2++;
                }
                z = true;
            }
        }
        py4[] py4VarArr5 = new py4[py4VarArr3.length];
        int i3 = 0;
        for (py4 py4Var2 : py4VarArr3) {
            if (Arrays.binarySearch(jArr, py4Var2.b()) >= 0) {
                py4VarArr5[i3] = py4Var2;
                i3++;
            }
        }
        b23 b23Var = py4.k;
        Arrays.sort(py4VarArr5, 0, i3, b23Var);
        if (!z) {
            for (int i4 = 0; i4 < i3; i4++) {
                py4 py4Var3 = py4VarArr5[i4];
                int binarySearch2 = Arrays.binarySearch(py4VarArr, py4Var3, b23Var);
                if (binarySearch2 >= 0 && py4VarArr[binarySearch2] == py4Var3) {
                }
            }
            return py4VarArr;
        }
        return oz4.e(py4VarArr4, i2, py4VarArr5, 0, i3);
    }
}
