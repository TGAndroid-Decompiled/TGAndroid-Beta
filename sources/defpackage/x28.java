package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class x28 extends zkb {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(z68 z68Var, byte[] bArr) {
        if (z68Var.a() < bArr.length) {
            return false;
        }
        int i = z68Var.b;
        byte[] bArr2 = new byte[bArr.length];
        z68Var.k(0, bArr.length, bArr2);
        z68Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override
    public final long b(z68 z68Var) {
        byte[] bArr = z68Var.a;
        byte b = 0;
        byte b2 = bArr[0];
        if (bArr.length > 1) {
            b = bArr[1];
        }
        return (this.i * wth.b(b2, b)) / 1000000;
    }

    @Override
    public final boolean c(z68 z68Var, long j, ck9 ck9Var) {
        if (e(z68Var, o)) {
            byte[] copyOf = Arrays.copyOf(z68Var.a, z68Var.c);
            int i = copyOf[9] & 255;
            ArrayList a = wth.a(copyOf);
            if (((dt4) ck9Var.b) == null) {
                ct4 ct4Var = new ct4();
                ct4Var.r = sm7.n("audio/ogg");
                ct4Var.s = sm7.n("audio/opus");
                ct4Var.M = i;
                ct4Var.O = 48000;
                ct4Var.v = a;
                ck9Var.b = new dt4(ct4Var);
                return true;
            }
        } else {
            boolean e = e(z68Var, p);
            dt4 dt4Var = (dt4) ck9Var.b;
            if (e) {
                dt4Var.getClass();
                if (!this.n) {
                    this.n = true;
                    z68Var.O(8);
                    jm7 a2 = slf.a(dv5.r(j2i.b(z68Var, false, false).a));
                    if (a2 != null) {
                        ct4 a3 = ((dt4) ck9Var.b).a();
                        a3.l = a2.b(((dt4) ck9Var.b).m);
                        ck9Var.b = new dt4(a3);
                        return true;
                    }
                }
            } else {
                dt4Var.getClass();
                return false;
            }
        }
        return true;
    }

    @Override
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = false;
        }
    }
}
