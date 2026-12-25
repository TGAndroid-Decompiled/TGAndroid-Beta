package defpackage;

import java.util.Arrays;
public final class zs4 extends wvb {
    public bt4 n;
    public p11 o;

    @Override
    public final boolean c(yd8 yd8Var, long j, t7b t7bVar) {
        byte[] bArr = yd8Var.a;
        bt4 bt4Var = this.n;
        if (bt4Var == null) {
            bt4 bt4Var2 = new bt4(17, bArr);
            this.n = bt4Var2;
            fx4 a = bt4Var2.c(Arrays.copyOfRange(bArr, 9, yd8Var.c), null).a();
            a.r = lt7.n("audio/ogg");
            t7bVar.b = new gx4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) == 3) {
            at4 b2 = u9f.b(yd8Var);
            bt4 bt4Var3 = new bt4(bt4Var.a, bt4Var.b, bt4Var.c, bt4Var.d, bt4Var.e, bt4Var.g, bt4Var.h, bt4Var.j, b2, bt4Var.l);
            this.n = bt4Var3;
            ?? obj = new Object();
            obj.c = bt4Var3;
            obj.d = b2;
            obj.a = -1L;
            obj.b = -1L;
            this.o = obj;
            return true;
        } else if (b != -1) {
            return true;
        } else {
            p11 p11Var = this.o;
            if (p11Var != null) {
                p11Var.a = j;
                t7bVar.c = p11Var;
            }
            ((gx4) t7bVar.b).getClass();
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
