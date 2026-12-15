package defpackage;

import android.os.Handler;
public final class zo8 implements dcc {
    public final v1a a;
    public final qq4 b = new qq4((byte) 2);
    public final mm7 c = new mm7();
    public long d = -9223372036854775807L;
    public final ap8 e;

    public zo8(ap8 ap8Var, v37 v37Var) {
        this.e = ap8Var;
        this.a = new v1a(v37Var, null, null);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, ccc cccVar) {
        long j2;
        long j3;
        this.a.a(j, i, i2, i3, cccVar);
        while (this.a.A(false)) {
            mm7 mm7Var = this.c;
            mm7Var.clear();
            if (this.a.F(this.b, mm7Var, 0, false) == -4) {
                mm7Var.e();
            } else {
                mm7Var = null;
            }
            if (mm7Var != null) {
                long j4 = mm7Var.e;
                km7 a = this.e.c.a(mm7Var);
                if (a != null) {
                    d84 d84Var = (d84) a.a[0];
                    String str = d84Var.a;
                    String str2 = d84Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j3 = nmc.W(nmc.r(d84Var.e));
                        } catch (v68 unused) {
                            j3 = -9223372036854775807L;
                        }
                        if (j3 != -9223372036854775807L) {
                            yo8 yo8Var = new yo8(j4, j3);
                            Handler handler = this.e.d;
                            handler.sendMessage(handler.obtainMessage(1, yo8Var));
                        }
                    }
                }
            }
        }
        v1a v1aVar = this.a;
        r1a r1aVar = v1aVar.a;
        synchronized (v1aVar) {
            int i4 = v1aVar.s;
            if (i4 == 0) {
                j2 = -1;
            } else {
                j2 = v1aVar.j(i4);
            }
        }
        r1aVar.b(j2);
    }

    @Override
    public final void b(s68 s68Var, int i, int i2) {
        this.a.b(s68Var, i, 0);
    }

    @Override
    public final int c(u93 u93Var, int i, boolean z) {
        return this.a.c(u93Var, i, z);
    }

    @Override
    public final void e(int i, s68 s68Var) {
        b(s68Var, i, 0);
    }

    @Override
    public final int f(u93 u93Var, int i, boolean z) {
        return c(u93Var, i, z);
    }

    @Override
    public final void g(hs4 hs4Var) {
        this.a.g(hs4Var);
    }

    @Override
    public final void d(long j) {
    }
}
