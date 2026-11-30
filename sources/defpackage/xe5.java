package defpackage;
public final class xe5 implements jv3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public o4c b;
    public final z1a c;
    public final String d;
    public final b08 e;
    public final il7 f;
    public final boolean[] g = new boolean[4];
    public final we5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public xe5(z1a z1aVar, String str) {
        this.c = z1aVar;
        this.d = str;
        ?? obj = new Object();
        obj.a = new byte[128];
        this.h = obj;
        if (z1aVar != null) {
            this.f = new il7(178);
            this.e = new b08();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override
    public final void b(defpackage.b08 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xe5.b(b08):void");
    }

    @Override
    public final void d() {
        oid.a(this.g);
        we5 we5Var = this.h;
        we5Var.d = false;
        we5Var.b = 0;
        we5Var.c = 0;
        il7 il7Var = this.f;
        if (il7Var != null) {
            il7Var.c();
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
    public final void h(p84 p84Var, b9c b9cVar) {
        b9cVar.a();
        b9cVar.b();
        this.a = b9cVar.e;
        b9cVar.b();
        this.b = p84Var.e0(b9cVar.d, 2);
        z1a z1aVar = this.c;
        if (z1aVar != null) {
            z1aVar.b(p84Var, b9cVar);
        }
    }

    @Override
    public final void e() {
    }
}
