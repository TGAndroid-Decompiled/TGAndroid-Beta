package defpackage;
public final class w3a implements jcc {
    public final v3a a;
    public final c38 b = new c38(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public w3a(v3a v3aVar) {
        this.a = v3aVar;
    }

    @Override
    public final void a(int i, c38 c38Var) {
        boolean z;
        int i2;
        boolean z2;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = c38Var.b + c38Var.A();
        } else {
            i2 = -1;
        }
        if (this.f) {
            if (z) {
                this.f = false;
                c38Var.N(i2);
                this.d = 0;
            } else {
                return;
            }
        }
        while (c38Var.a() > 0) {
            int i3 = this.d;
            c38 c38Var2 = this.b;
            if (i3 < 3) {
                if (i3 == 0) {
                    int A = c38Var.A();
                    c38Var.N(c38Var.b - 1);
                    if (A == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(c38Var.a(), 3 - this.d);
                c38Var.k(this.d, min, c38Var2.a);
                int i4 = this.d + min;
                this.d = i4;
                if (i4 == 3) {
                    c38Var2.N(0);
                    c38Var2.M(3);
                    c38Var2.O(1);
                    int A2 = c38Var2.A();
                    int A3 = c38Var2.A();
                    if ((A2 & 128) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                    int i5 = (((A2 & 15) << 8) | A3) + 3;
                    this.c = i5;
                    byte[] bArr = c38Var2.a;
                    if (bArr.length < i5) {
                        c38Var2.c(Math.min(4098, Math.max(i5, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(c38Var.a(), this.c - this.d);
                c38Var.k(this.d, min2, c38Var2.a);
                int i6 = this.d + min2;
                this.d = i6;
                int i7 = this.c;
                if (i6 != i7) {
                    continue;
                } else {
                    if (this.e) {
                        if (gic.p(0, i7, -1, c38Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        c38Var2.M(this.c - 4);
                    } else {
                        c38Var2.M(i7);
                    }
                    c38Var2.N(0);
                    this.a.b(c38Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override
    public final void c(ryb rybVar, ga4 ga4Var, icc iccVar) {
        this.a.c(rybVar, ga4Var, iccVar);
        this.f = true;
    }

    @Override
    public final void d() {
        this.f = true;
    }
}
