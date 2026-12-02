package defpackage;
public final class x3a implements kcc {
    public final w3a a;
    public final d38 b = new d38(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public x3a(w3a w3aVar) {
        this.a = w3aVar;
    }

    @Override
    public final void a(int i, d38 d38Var) {
        boolean z;
        int i2;
        boolean z2;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = d38Var.b + d38Var.A();
        } else {
            i2 = -1;
        }
        if (this.f) {
            if (z) {
                this.f = false;
                d38Var.N(i2);
                this.d = 0;
            } else {
                return;
            }
        }
        while (d38Var.a() > 0) {
            int i3 = this.d;
            d38 d38Var2 = this.b;
            if (i3 < 3) {
                if (i3 == 0) {
                    int A = d38Var.A();
                    d38Var.N(d38Var.b - 1);
                    if (A == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(d38Var.a(), 3 - this.d);
                d38Var.k(this.d, min, d38Var2.a);
                int i4 = this.d + min;
                this.d = i4;
                if (i4 == 3) {
                    d38Var2.N(0);
                    d38Var2.M(3);
                    d38Var2.O(1);
                    int A2 = d38Var2.A();
                    int A3 = d38Var2.A();
                    if ((A2 & 128) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                    int i5 = (((A2 & 15) << 8) | A3) + 3;
                    this.c = i5;
                    byte[] bArr = d38Var2.a;
                    if (bArr.length < i5) {
                        d38Var2.c(Math.min(4098, Math.max(i5, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(d38Var.a(), this.c - this.d);
                d38Var.k(this.d, min2, d38Var2.a);
                int i6 = this.d + min2;
                this.d = i6;
                int i7 = this.c;
                if (i6 != i7) {
                    continue;
                } else {
                    if (this.e) {
                        if (hic.p(0, i7, -1, d38Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        d38Var2.M(this.c - 4);
                    } else {
                        d38Var2.M(i7);
                    }
                    d38Var2.N(0);
                    this.a.b(d38Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override
    public final void c(syb sybVar, ha4 ha4Var, jcc jccVar) {
        this.a.c(sybVar, ha4Var, jccVar);
        this.f = true;
    }

    @Override
    public final void d() {
        this.f = true;
    }
}
