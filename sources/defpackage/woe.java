package defpackage;

import java.util.Arrays;
public abstract class woe {
    public static yh7 a(kc3 kc3Var, boolean z, boolean z2) {
        qj4 qj4Var;
        if (!z) {
            qj4Var = pn5.b;
        } else if (z2) {
            qj4Var = pn5.c;
        } else {
            qj4Var = null;
        }
        yh7 U = new a54((byte) 10).U(kc3Var, qj4Var, 0);
        if (U == null || U.a.length == 0) {
            return null;
        }
        return U;
    }

    public static nz6 b(n08 n08Var) {
        n08Var.O(1);
        int D = n08Var.D();
        long j = n08Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = n08Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = n08Var.u();
            n08Var.O(2);
            i2++;
        }
        n08Var.O((int) (j - n08Var.b));
        return new nz6(jArr, jArr2, (byte) 28);
    }
}
