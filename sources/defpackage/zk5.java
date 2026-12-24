package defpackage;
public final class zk5 implements dy3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final kaa a;
    public final m88 b;
    public final boolean[] c = new boolean[4];
    public final xk5 d;
    public final pr7 e;
    public yk5 f;
    public long g;
    public String h;
    public wec i;
    public boolean j;
    public long k;

    public zk5(kaa kaaVar) {
        this.a = kaaVar;
        ?? obj = new Object();
        obj.e = new byte[128];
        this.d = obj;
        this.k = -9223372036854775807L;
        this.e = new pr7(178);
        this.b = new m88();
    }

    @Override
    public final void b(defpackage.m88 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zk5.b(m88):void");
    }

    @Override
    public final void d() {
        eud.a(this.c);
        xk5 xk5Var = this.d;
        xk5Var.c = false;
        xk5Var.a = 0;
        xk5Var.d = (byte) 0;
        yk5 yk5Var = this.f;
        if (yk5Var != null) {
            yk5Var.b = false;
            yk5Var.c = false;
            yk5Var.d = false;
            yk5Var.e = -1;
        }
        pr7 pr7Var = this.e;
        if (pr7Var != null) {
            pr7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        yk5 yk5Var = this.f;
        yk5Var.b = false;
        yk5Var.c = false;
        yk5Var.d = false;
        yk5Var.e = -1;
    }

    @Override
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override
    public final void h(bb4 bb4Var, ljc ljcVar) {
        ljcVar.a();
        ljcVar.b();
        this.h = ljcVar.e;
        ljcVar.b();
        wec r0 = bb4Var.r0(ljcVar.d, 2);
        this.i = r0;
        this.f = new yk5(r0);
        this.a.b(bb4Var, ljcVar);
    }

    @Override
    public final void e() {
    }
}
