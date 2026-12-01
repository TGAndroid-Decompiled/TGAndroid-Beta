package defpackage;
public final class zg5 implements kw3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public a7c b;
    public final i4a c;
    public final String d;
    public final m28 e;
    public final kn7 f;
    public final boolean[] g = new boolean[4];
    public final yg5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public zg5(i4a i4aVar, String str) {
        this.c = i4aVar;
        this.d = str;
        ?? obj = new Object();
        obj.a = new byte[128];
        this.h = obj;
        if (i4aVar != null) {
            this.f = new kn7(178);
            this.e = new m28();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override
    public final void b(defpackage.m28 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zg5.b(m28):void");
    }

    @Override
    public final void d() {
        kld.a(this.g);
        yg5 yg5Var = this.h;
        yg5Var.d = false;
        yg5Var.b = 0;
        yg5Var.c = 0;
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
    public final void h(n94 n94Var, nbc nbcVar) {
        nbcVar.a();
        nbcVar.b();
        this.a = nbcVar.e;
        nbcVar.b();
        this.b = n94Var.c0(nbcVar.d, 2);
        i4a i4aVar = this.c;
        if (i4aVar != null) {
            i4aVar.b(n94Var, nbcVar);
        }
    }

    @Override
    public final void e() {
    }
}
