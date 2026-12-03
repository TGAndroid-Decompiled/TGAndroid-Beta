package defpackage;

import java.util.Arrays;
public final class xm4 extends qib {
    public ym4 n;
    public rz0 o;

    @Override
    public final boolean c(c38 c38Var, long j, pib pibVar) {
        byte[] bArr = c38Var.a;
        ym4 ym4Var = this.n;
        if (ym4Var == null) {
            ym4 ym4Var2 = new ym4(17, bArr);
            this.n = ym4Var2;
            br4 a = ym4Var2.c(Arrays.copyOfRange(bArr, 9, c38Var.c), null).a();
            a.r = ik7.n("audio/ogg");
            pibVar.b = new cr4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) == 3) {
            m17 b2 = nse.b(c38Var);
            ym4 ym4Var3 = new ym4(ym4Var.a, ym4Var.b, ym4Var.c, ym4Var.d, ym4Var.e, ym4Var.g, ym4Var.h, ym4Var.j, b2, ym4Var.l);
            this.n = ym4Var3;
            ?? obj = new Object();
            obj.c = ym4Var3;
            obj.d = b2;
            obj.a = -1L;
            obj.b = -1L;
            this.o = obj;
            return true;
        } else if (b != -1) {
            return true;
        } else {
            rz0 rz0Var = this.o;
            if (rz0Var != null) {
                rz0Var.a = j;
                pibVar.c = rz0Var;
            }
            ((cr4) pibVar.b).getClass();
            return false;
        }
    }

    @Override
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }
}
