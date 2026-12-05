package defpackage;

import java.util.Arrays;
public abstract class xmd {
    public static nw4[] a(nw4[] nw4VarArr, nw4[] nw4VarArr2, long[] jArr) {
        nw4[] nw4VarArr3 = (nw4[]) nw4VarArr2.clone();
        Arrays.sort(nw4VarArr3, new b23((byte) 22));
        long[] jArr2 = new long[nw4VarArr3.length];
        for (int i = 0; i < nw4VarArr3.length; i++) {
            jArr2[i] = nw4VarArr3[i].b();
        }
        nw4[] nw4VarArr4 = new nw4[nw4VarArr.length];
        int i2 = 0;
        boolean z = false;
        for (nw4 nw4Var : nw4VarArr) {
            long b = nw4Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (nw4Var.c(nw4VarArr3[binarySearch])) {
                    nw4VarArr3[binarySearch] = nw4Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    nw4VarArr4[i2] = nw4Var;
                    i2++;
                }
                z = true;
            }
        }
        nw4[] nw4VarArr5 = new nw4[nw4VarArr3.length];
        int i3 = 0;
        for (nw4 nw4Var2 : nw4VarArr3) {
            if (Arrays.binarySearch(jArr, nw4Var2.b()) >= 0) {
                nw4VarArr5[i3] = nw4Var2;
                i3++;
            }
        }
        b23 b23Var = nw4.k;
        Arrays.sort(nw4VarArr5, 0, i3, b23Var);
        if (!z) {
            for (int i4 = 0; i4 < i3; i4++) {
                nw4 nw4Var3 = nw4VarArr5[i4];
                int binarySearch2 = Arrays.binarySearch(nw4VarArr, nw4Var3, b23Var);
                if (binarySearch2 >= 0 && nw4VarArr[binarySearch2] == nw4Var3) {
                }
            }
            return nw4VarArr;
        }
        return nx4.e(nw4VarArr4, i2, nw4VarArr5, 0, i3);
    }
}
