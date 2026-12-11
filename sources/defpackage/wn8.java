package defpackage;

import android.os.Handler;
public final class wn8 implements dac {
    public final m0a a;
    public final bq4 b = new bq4((byte) 2);
    public final ml7 c = new ml7();
    public long d = -9223372036854775807L;
    public final xn8 e;

    public wn8(xn8 xn8Var, x27 x27Var) {
        this.e = xn8Var;
        this.a = new m0a(x27Var, null, null);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, cac cacVar) {
        long j2;
        long j3;
        this.a.a(j, i, i2, i3, cacVar);
        while (this.a.A(false)) {
            ml7 ml7Var = this.c;
            ml7Var.clear();
            if (this.a.F(this.b, ml7Var, 0, false) == -4) {
                ml7Var.c();
            } else {
                ml7Var = null;
            }
            if (ml7Var != null) {
                long j4 = ml7Var.e;
                kl7 a = this.e.c.a(ml7Var);
                if (a != null) {
                    n74 n74Var = (n74) a.a[0];
                    String str = n74Var.a;
                    String str2 = n74Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j3 = nkc.W(nkc.r(n74Var.e));
                        } catch (r58 unused) {
                            j3 = -9223372036854775807L;
                        }
                        if (j3 != -9223372036854775807L) {
                            vn8 vn8Var = new vn8(j4, j3);
                            Handler handler = this.e.d;
                            handler.sendMessage(handler.obtainMessage(1, vn8Var));
                        }
                    }
                }
            }
        }
        m0a m0aVar = this.a;
        i0a i0aVar = m0aVar.a;
        synchronized (m0aVar) {
            int i4 = m0aVar.s;
            if (i4 == 0) {
                j2 = -1;
            } else {
                j2 = m0aVar.j(i4);
            }
        }
        i0aVar.b(j2);
    }

    @Override
    public final void b(o58 o58Var, int i, int i2) {
        this.a.b(o58Var, i, 0);
    }

    @Override
    public final int c(g93 g93Var, int i, boolean z) {
        return this.a.c(g93Var, i, z);
    }

    @Override
    public final void e(int i, o58 o58Var) {
        b(o58Var, i, 0);
    }

    @Override
    public final int f(g93 g93Var, int i, boolean z) {
        return c(g93Var, i, z);
    }

    @Override
    public final void g(sr4 sr4Var) {
        this.a.g(sr4Var);
    }

    @Override
    public final void d(long j) {
    }
}
