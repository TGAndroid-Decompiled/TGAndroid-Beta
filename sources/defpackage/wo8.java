package defpackage;

import android.os.Handler;
public final class wo8 implements wbc {
    public final s1a a;
    public final oq4 b = new oq4((byte) 2);
    public final jm7 c = new jm7();
    public long d = -9223372036854775807L;
    public final xo8 e;

    public wo8(xo8 xo8Var, s37 s37Var) {
        this.e = xo8Var;
        this.a = new s1a(s37Var, null, null);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, vbc vbcVar) {
        long j2;
        long j3;
        this.a.a(j, i, i2, i3, vbcVar);
        while (this.a.A(false)) {
            jm7 jm7Var = this.c;
            jm7Var.clear();
            if (this.a.F(this.b, jm7Var, 0, false) == -4) {
                jm7Var.e();
            } else {
                jm7Var = null;
            }
            if (jm7Var != null) {
                long j4 = jm7Var.e;
                hm7 a = this.e.c.a(jm7Var);
                if (a != null) {
                    b84 b84Var = (b84) a.a[0];
                    String str = b84Var.a;
                    String str2 = b84Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j3 = gmc.W(gmc.r(b84Var.e));
                        } catch (s68 unused) {
                            j3 = -9223372036854775807L;
                        }
                        if (j3 != -9223372036854775807L) {
                            vo8 vo8Var = new vo8(j4, j3);
                            Handler handler = this.e.d;
                            handler.sendMessage(handler.obtainMessage(1, vo8Var));
                        }
                    }
                }
            }
        }
        s1a s1aVar = this.a;
        o1a o1aVar = s1aVar.a;
        synchronized (s1aVar) {
            int i4 = s1aVar.s;
            if (i4 == 0) {
                j2 = -1;
            } else {
                j2 = s1aVar.j(i4);
            }
        }
        o1aVar.b(j2);
    }

    @Override
    public final void b(p68 p68Var, int i, int i2) {
        this.a.b(p68Var, i, 0);
    }

    @Override
    public final int c(u93 u93Var, int i, boolean z) {
        return this.a.c(u93Var, i, z);
    }

    @Override
    public final void e(int i, p68 p68Var) {
        b(p68Var, i, 0);
    }

    @Override
    public final int f(u93 u93Var, int i, boolean z) {
        return c(u93Var, i, z);
    }

    @Override
    public final void g(fs4 fs4Var) {
        this.a.g(fs4Var);
    }

    @Override
    public final void d(long j) {
    }
}
