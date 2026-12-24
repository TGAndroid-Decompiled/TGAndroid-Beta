package defpackage;
public final class wk5 implements dy3 {
    public static final double[] r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public wec b;
    public final kaa c;
    public final String d;
    public final m88 e;
    public final pr7 f;
    public final boolean[] g = new boolean[4];
    public final vk5 h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    public boolean q;

    public wk5(kaa kaaVar, String str) {
        this.c = kaaVar;
        this.d = str;
        ?? obj = new Object();
        obj.a = new byte[128];
        this.h = obj;
        if (kaaVar != null) {
            this.f = new pr7(178);
            this.e = new m88();
        } else {
            this.f = null;
            this.e = null;
        }
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    @Override
    public final void b(defpackage.m88 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wk5.b(m88):void");
    }

    @Override
    public final void d() {
        eud.a(this.g);
        vk5 vk5Var = this.h;
        vk5Var.d = false;
        vk5Var.b = 0;
        vk5Var.c = 0;
        pr7 pr7Var = this.f;
        if (pr7Var != null) {
            pr7Var.c();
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
    public final void h(bb4 bb4Var, ljc ljcVar) {
        ljcVar.a();
        ljcVar.b();
        this.a = ljcVar.e;
        ljcVar.b();
        this.b = bb4Var.r0(ljcVar.d, 2);
        kaa kaaVar = this.c;
        if (kaaVar != null) {
            kaaVar.b(bb4Var, ljcVar);
        }
    }

    @Override
    public final void e() {
    }
}
