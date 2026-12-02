package defpackage;

import java.util.Arrays;
public final class ym4 extends rib {
    public zm4 n;
    public rz0 o;

    @Override
    public final boolean c(d38 d38Var, long j, qib qibVar) {
        byte[] bArr = d38Var.a;
        zm4 zm4Var = this.n;
        if (zm4Var == null) {
            zm4 zm4Var2 = new zm4(17, bArr);
            this.n = zm4Var2;
            cr4 a = zm4Var2.c(Arrays.copyOfRange(bArr, 9, d38Var.c), null).a();
            a.r = jk7.n("audio/ogg");
            qibVar.b = new dr4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) == 3) {
            n17 b2 = ose.b(d38Var);
            zm4 zm4Var3 = new zm4(zm4Var.a, zm4Var.b, zm4Var.c, zm4Var.d, zm4Var.e, zm4Var.g, zm4Var.h, zm4Var.j, b2, zm4Var.l);
            this.n = zm4Var3;
            ?? obj = new Object();
            obj.c = zm4Var3;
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
                qibVar.c = rz0Var;
            }
            ((dr4) qibVar.b).getClass();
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
