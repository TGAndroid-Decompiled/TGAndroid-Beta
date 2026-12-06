package defpackage;

import android.os.Handler;
public final class zm8 implements p9c {
    public final a0a a;
    public final xp4 b = new xp4((byte) 2);
    public final tk7 c = new tk7();
    public long d = -9223372036854775807L;
    public final an8 e;

    public zm8(an8 an8Var, f27 f27Var) {
        this.e = an8Var;
        this.a = new a0a(f27Var, null, null);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, o9c o9cVar) {
        long j2;
        long j3;
        this.a.a(j, i, i2, i3, o9cVar);
        while (this.a.A(false)) {
            tk7 tk7Var = this.c;
            tk7Var.clear();
            if (this.a.F(this.b, tk7Var, 0, false) == -4) {
                tk7Var.e();
            } else {
                tk7Var = null;
            }
            if (tk7Var != null) {
                long j4 = tk7Var.e;
                rk7 a = this.e.c.a(tk7Var);
                if (a != null) {
                    k74 k74Var = (k74) a.a[0];
                    String str = k74Var.a;
                    String str2 = k74Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j3 = dkc.W(dkc.r(k74Var.e));
                        } catch (u48 unused) {
                            j3 = -9223372036854775807L;
                        }
                        if (j3 != -9223372036854775807L) {
                            ym8 ym8Var = new ym8(j4, j3);
                            Handler handler = this.e.d;
                            handler.sendMessage(handler.obtainMessage(1, ym8Var));
                        }
                    }
                }
            }
        }
        a0a a0aVar = this.a;
        wz9 wz9Var = a0aVar.a;
        synchronized (a0aVar) {
            int i4 = a0aVar.s;
            if (i4 == 0) {
                j2 = -1;
            } else {
                j2 = a0aVar.j(i4);
            }
        }
        wz9Var.b(j2);
    }

    @Override
    public final void b(r48 r48Var, int i, int i2) {
        this.a.b(r48Var, i, 0);
    }

    @Override
    public final int c(d93 d93Var, int i, boolean z) {
        return this.a.c(d93Var, i, z);
    }

    @Override
    public final void e(int i, r48 r48Var) {
        b(r48Var, i, 0);
    }

    @Override
    public final int f(d93 d93Var, int i, boolean z) {
        return c(d93Var, i, z);
    }

    @Override
    public final void g(or4 or4Var) {
        this.a.g(or4Var);
    }

    @Override
    public final void d(long j) {
    }
}
