package defpackage;

import java.util.Arrays;
public abstract class xsd {
    public static sx4[] a(sx4[] sx4VarArr, sx4[] sx4VarArr2, long[] jArr) {
        sx4[] sx4VarArr3 = (sx4[]) sx4VarArr2.clone();
        Arrays.sort(sx4VarArr3, new t23((byte) 22));
        long[] jArr2 = new long[sx4VarArr3.length];
        for (int i = 0; i < sx4VarArr3.length; i++) {
            jArr2[i] = sx4VarArr3[i].b();
        }
        sx4[] sx4VarArr4 = new sx4[sx4VarArr.length];
        int i2 = 0;
        boolean z = false;
        for (sx4 sx4Var : sx4VarArr) {
            long b = sx4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (sx4Var.c(sx4VarArr3[binarySearch])) {
                    sx4VarArr3[binarySearch] = sx4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    sx4VarArr4[i2] = sx4Var;
                    i2++;
                }
                z = true;
            }
        }
        sx4[] sx4VarArr5 = new sx4[sx4VarArr3.length];
        int i3 = 0;
        for (sx4 sx4Var2 : sx4VarArr3) {
            if (Arrays.binarySearch(jArr, sx4Var2.b()) >= 0) {
                sx4VarArr5[i3] = sx4Var2;
                i3++;
            }
        }
        t23 t23Var = sx4.k;
        Arrays.sort(sx4VarArr5, 0, i3, t23Var);
        if (!z) {
            for (int i4 = 0; i4 < i3; i4++) {
                sx4 sx4Var3 = sx4VarArr5[i4];
                int binarySearch2 = Arrays.binarySearch(sx4VarArr, sx4Var3, t23Var);
                if (binarySearch2 >= 0 && sx4VarArr[binarySearch2] == sx4Var3) {
                }
            }
            return sx4VarArr;
        }
        return sy4.e(sx4VarArr4, i2, sx4VarArr5, 0, i3);
    }
}
