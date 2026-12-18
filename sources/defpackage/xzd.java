package defpackage;

import java.util.Arrays;
public abstract class xzd {
    public static q15[] a(q15[] q15VarArr, q15[] q15VarArr2, long[] jArr) {
        q15[] q15VarArr3 = (q15[]) q15VarArr2.clone();
        Arrays.sort(q15VarArr3, new a43((byte) 22));
        long[] jArr2 = new long[q15VarArr3.length];
        for (int i = 0; i < q15VarArr3.length; i++) {
            jArr2[i] = q15VarArr3[i].b();
        }
        q15[] q15VarArr4 = new q15[q15VarArr.length];
        int i2 = 0;
        boolean z = false;
        for (q15 q15Var : q15VarArr) {
            long b = q15Var.b();
            int binarySearch = Arrays.binarySearch(jArr2, b);
            if (binarySearch >= 0) {
                if (q15Var.c(q15VarArr3[binarySearch])) {
                    q15VarArr3[binarySearch] = q15Var;
                }
                z = true;
            } else {
                if (Arrays.binarySearch(jArr, b) >= 0) {
                    q15VarArr4[i2] = q15Var;
                    i2++;
                }
                z = true;
            }
        }
        q15[] q15VarArr5 = new q15[q15VarArr3.length];
        int i3 = 0;
        for (q15 q15Var2 : q15VarArr3) {
            if (Arrays.binarySearch(jArr, q15Var2.b()) >= 0) {
                q15VarArr5[i3] = q15Var2;
                i3++;
            }
        }
        a43 a43Var = q15.k;
        Arrays.sort(q15VarArr5, 0, i3, a43Var);
        if (!z) {
            for (int i4 = 0; i4 < i3; i4++) {
                q15 q15Var3 = q15VarArr5[i4];
                int binarySearch2 = Arrays.binarySearch(q15VarArr, q15Var3, a43Var);
                if (binarySearch2 >= 0 && q15VarArr[binarySearch2] == q15Var3) {
                }
            }
            return q15VarArr;
        }
        return p25.e(q15VarArr4, i2, q15VarArr5, 0, i3);
    }
}
