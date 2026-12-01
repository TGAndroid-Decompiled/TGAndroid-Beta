package defpackage;
public final class yg5 implements jw3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public x6c b;
    public final f4a c;
    public final String d;
    public final j28 e;
    public final jn7 f;
    public final boolean[] g = new boolean[4];
    public final xg5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public yg5(f4a f4aVar, String str) {
        this.c = f4aVar;
        this.d = str;
        ?? obj = new Object();
        obj.a = new byte[128];
        this.h = obj;
        if (f4aVar != null) {
            this.f = new jn7(178);
            this.e = new j28();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override
    public final void b(defpackage.j28 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yg5.b(j28):void");
    }

    @Override
    public final void d() {
        hld.a(this.g);
        xg5 xg5Var = this.h;
        xg5Var.d = false;
        xg5Var.b = 0;
        xg5Var.c = 0;
        jn7 jn7Var = this.f;
        if (jn7Var != null) {
            jn7Var.c();
        }
        this.i = 0L;
        this.j = false;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override
    public final void f() {
        this.b.getClass();
        long j = this.o;
        if (j != -9223372036854775807L) {
            boolean z = this.p;
            this.b.a(j, z ? 1 : 0, (int) (this.i - this.n), 0, null);
        }
    }

    @Override
    public final void g(int i, long j) {
        this.m = j;
    }

    @Override
    public final void h(m94 m94Var, kbc kbcVar) {
        kbcVar.a();
        kbcVar.b();
        this.a = kbcVar.e;
        kbcVar.b();
        this.b = m94Var.c0(kbcVar.d, 2);
        f4a f4aVar = this.c;
        if (f4aVar != null) {
            f4aVar.b(m94Var, kbcVar);
        }
    }

    @Override
    public final void e() {
    }
}
