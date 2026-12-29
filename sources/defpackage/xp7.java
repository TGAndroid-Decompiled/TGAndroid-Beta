package defpackage;
public final class xp7 implements zy3 {
    public String e;
    public e0f f;
    public boolean i;
    public int k;
    public int l;
    public int n;
    public int o;
    public int s;
    public boolean u;
    public byte d = 0;
    public final r88 a = new r88(2, new byte[15]);
    public final pf1 b = new pf1();
    public final r88 c = new r88();
    public final i11 p = new i11();
    public int q = -2147483647;
    public int r = -1;
    public long t = -1;
    public boolean j = true;
    public boolean m = true;
    public double g = -9.223372036854776E18d;
    public double h = -9.223372036854776E18d;

    @Override
    public final void e(defpackage.r88 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xp7.e(r88):void");
    }

    @Override
    public final void g() {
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
    public final void j(int i, long j) {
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
    public final void k(zb4 zb4Var, g5f g5fVar) {
        g5fVar.a();
        g5fVar.b();
        this.e = g5fVar.e;
        g5fVar.b();
        this.f = zb4Var.Z0(g5fVar.d, 1);
    }

    @Override
    public final void h() {
    }

    @Override
    public final void i() {
    }
}
