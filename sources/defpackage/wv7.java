package defpackage;
public final class wv7 implements z14 {
    public String e;
    public z5e f;
    public boolean i;
    public int k;
    public int l;
    public int n;
    public int o;
    public int s;
    public boolean u;
    public byte d = 0;
    public final te8 a = new te8(2, new byte[15]);
    public final xg1 b = new xg1();
    public final te8 c = new te8();
    public final j21 p = new j21();
    public int q = -2147483647;
    public int r = -1;
    public long t = -1;
    public boolean j = true;
    public boolean m = true;
    public double g = -9.223372036854776E18d;
    public double h = -9.223372036854776E18d;

    @Override
    public final void a(defpackage.te8 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wv7.a(te8):void");
    }

    @Override
    public final void c() {
        this.d = (byte) 0;
        this.l = 0;
        this.a.K(2);
        this.n = 0;
        this.o = 0;
        this.q = -2147483647;
        this.r = -1;
        this.s = 0;
        this.t = -1L;
        this.u = false;
        this.i = false;
        this.m = true;
        this.j = true;
        this.g = -9.223372036854776E18d;
        this.h = -9.223372036854776E18d;
    }

    @Override
    public final void f(int i, long j) {
        this.k = i;
        if (!this.j && (this.o != 0 || !this.m)) {
            this.i = true;
        }
        if (j != -9223372036854775807L) {
            if (this.i) {
                this.h = j;
            } else {
                this.g = j;
            }
        }
    }

    @Override
    public final void g(of4 of4Var, vae vaeVar) {
        vaeVar.a();
        vaeVar.b();
        this.e = vaeVar.e;
        vaeVar.b();
        this.f = of4Var.E0(vaeVar.d, 1);
    }

    @Override
    public final void d() {
    }

    @Override
    public final void e() {
    }
}
