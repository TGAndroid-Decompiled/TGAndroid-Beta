package defpackage;
public final class yg5 implements jw3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public c7c b;
    public final j4a c;
    public final String d;
    public final n28 e;
    public final kn7 f;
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

    public yg5(j4a j4aVar, String str) {
        this.c = j4aVar;
        this.d = str;
        ?? obj = new Object();
        obj.a = new byte[128];
        this.h = obj;
        if (j4aVar != null) {
            this.f = new kn7(178);
            this.e = new n28();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override
    public final void b(defpackage.n28 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yg5.b(n28):void");
    }

    @Override
    public final void d() {
        lld.a(this.g);
        xg5 xg5Var = this.h;
        xg5Var.d = false;
        xg5Var.b = 0;
        xg5Var.c = 0;
        kn7 kn7Var = this.f;
        if (kn7Var != null) {
            kn7Var.c();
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
    public final void h(m94 m94Var, qbc qbcVar) {
        qbcVar.a();
        qbcVar.b();
        this.a = qbcVar.e;
        qbcVar.b();
        this.b = m94Var.c0(qbcVar.d, 2);
        j4a j4aVar = this.c;
        if (j4aVar != null) {
            j4aVar.b(m94Var, qbcVar);
        }
    }

    @Override
    public final void e() {
    }
}
