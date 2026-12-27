package defpackage;

import java.util.Arrays;
public abstract class xlf {
    public static o25[] a(o25[] o25VarArr, o25[] o25VarArr2, long[] jArr) {
        o25[] o25VarArr3 = (o25[]) o25VarArr2.clone();
        Arrays.sort(o25VarArr3, new v43((byte) 22));
        long[] jArr2 = new long[o25VarArr3.length];
        for (int i = 0; i < o25VarArr3.length; i++) {
            jArr2[i] = o25VarArr3[i].b();
        }
        o25[] o25VarArr4 = new o25[o25VarArr.length];
        int i2 = 0;
        boolean z = false;
        for (o25 o25Var : o25VarArr) {
            long b = o25Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (o25Var.c(o25VarArr3[binarySearch])) {
                    o25VarArr3[binarySearch] = o25Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    o25VarArr4[i2] = o25Var;
                    i2++;
                }
                z = true;
            }
        }
        o25[] o25VarArr5 = new o25[o25VarArr3.length];
        int i3 = 0;
        for (o25 o25Var2 : o25VarArr3) {
            if (Arrays.binarySearch(jArr, o25Var2.b()) >= 0) {
                o25VarArr5[i3] = o25Var2;
                i3++;
            }
        }
        v43 v43Var = o25.k;
        Arrays.sort(o25VarArr5, 0, i3, v43Var);
        if (!z) {
            for (int i4 = 0; i4 < i3; i4++) {
                o25 o25Var3 = o25VarArr5[i4];
                int binarySearch2 = Arrays.binarySearch(o25VarArr, o25Var3, v43Var);
                if (binarySearch2 >= 0 && o25VarArr[binarySearch2] == o25Var3) {
                }
            }
            return o25VarArr;
        }
        return o35.e(o25VarArr4, i2, o25VarArr5, 0, i3);
    }
}
