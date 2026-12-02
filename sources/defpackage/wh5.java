package defpackage;
public final class wh5 implements dx3 {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final z4a a;
    public final d38 b;
    public final boolean[] c = new boolean[4];
    public final uh5 d;
    public final ao7 e;
    public vh5 f;
    public long g;
    public String h;
    public v7c i;
    public boolean j;
    public long k;

    public wh5(z4a z4aVar) {
        this.a = z4aVar;
        ?? obj = new Object();
        obj.e = new byte[128];
        this.d = obj;
        this.k = -9223372036854775807L;
        this.e = new ao7(178);
        this.b = new d38();
    }

    @Override
    public final void b(defpackage.d38 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh5.b(d38):void");
    }

    @Override
    public final void d() {
        lmd.a(this.c);
        uh5 uh5Var = this.d;
        uh5Var.c = false;
        uh5Var.a = 0;
        uh5Var.d = (byte) 0;
        vh5 vh5Var = this.f;
        if (vh5Var != null) {
            vh5Var.b = false;
            vh5Var.c = false;
            vh5Var.d = false;
            vh5Var.e = -1;
        }
        ao7 ao7Var = this.e;
        if (ao7Var != null) {
            ao7Var.c();
        }
        this.g = 0L;
        this.k = -9223372036854775807L;
    }

    @Override
    public final void f() {
        this.f.getClass();
        this.f.b(0, this.g, this.j);
        vh5 vh5Var = this.f;
        vh5Var.b = false;
        vh5Var.c = false;
        vh5Var.d = false;
        vh5Var.e = -1;
    }

    @Override
    public final void g(int i, long j) {
        this.k = j;
    }

    @Override
    public final void h(ha4 ha4Var, jcc jccVar) {
        jccVar.a();
        jccVar.b();
        this.h = jccVar.e;
        jccVar.b();
        v7c e0 = ha4Var.e0(jccVar.d, 2);
        this.i = e0;
        this.f = new vh5(e0);
        this.a.b(ha4Var, jccVar);
    }

    @Override
    public final void e() {
    }
}
