package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class zy7 extends qib {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(c38 c38Var, byte[] bArr) {
        if (c38Var.a() < bArr.length) {
            return false;
        }
        int i = c38Var.b;
        byte[] bArr2 = new byte[bArr.length];
        c38Var.k(0, bArr.length, bArr2);
        c38Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override
    public final long b(c38 c38Var) {
        byte[] bArr = c38Var.a;
        byte b = 0;
        byte b2 = bArr[0];
        if (bArr.length > 1) {
            b = bArr[1];
        }
        return (this.i * x1f.b(b2, b)) / 1000000;
    }

    @Override
    public final boolean c(c38 c38Var, long j, pib pibVar) {
        if (e(c38Var, o)) {
            byte[] copyOf = Arrays.copyOf(c38Var.a, c38Var.c);
            int i = copyOf[9] & 255;
            ArrayList a = x1f.a(copyOf);
            if (((cr4) pibVar.b) == null) {
                br4 br4Var = new br4();
                br4Var.r = ik7.n("audio/ogg");
                br4Var.s = ik7.n("audio/opus");
                br4Var.M = i;
                br4Var.O = 48000;
                br4Var.v = a;
                pibVar.b = new cr4(br4Var);
                return true;
            }
        } else {
            boolean e = e(c38Var, p);
            cr4 cr4Var = (cr4) pibVar.b;
            if (e) {
                cr4Var.getClass();
                if (!this.n) {
                    this.n = true;
                    c38Var.O(8);
                    zj7 a2 = puc.a(is5.r((String[]) o9f.b(c38Var, false, false).b));
                    if (a2 != null) {
                        br4 a3 = ((cr4) pibVar.b).a();
                        a3.l = a2.b(((cr4) pibVar.b).m);
                        pibVar.b = new cr4(a3);
                        return true;
                    }
                }
            } else {
                cr4Var.getClass();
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
