package defpackage;
public final class x0a implements c9c {
    public final w0a a;
    public final b08 b = new b08(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public x0a(w0a w0aVar) {
        this.a = w0aVar;
    }

    @Override
    public final void a(int i, b08 b08Var) {
        boolean z;
        int i2;
        boolean z2;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = b08Var.b + b08Var.A();
        } else {
            i2 = -1;
        }
        if (this.f) {
            if (z) {
                this.f = false;
                b08Var.N(i2);
                this.d = 0;
            } else {
                return;
            }
        }
        while (b08Var.a() > 0) {
            int i3 = this.d;
            b08 b08Var2 = this.b;
            if (i3 < 3) {
                if (i3 == 0) {
                    int A = b08Var.A();
                    b08Var.N(b08Var.b - 1);
                    if (A == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(b08Var.a(), 3 - this.d);
                b08Var.k(this.d, min, b08Var2.a);
                int i4 = this.d + min;
                this.d = i4;
                if (i4 == 3) {
                    b08Var2.N(0);
                    b08Var2.M(3);
                    b08Var2.O(1);
                    int A2 = b08Var2.A();
                    int A3 = b08Var2.A();
                    if ((A2 & 128) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                    int i5 = (((A2 & 15) << 8) | A3) + 3;
                    this.c = i5;
                    byte[] bArr = b08Var2.a;
                    if (bArr.length < i5) {
                        b08Var2.c(Math.min(4098, Math.max(i5, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(b08Var.a(), this.c - this.d);
                b08Var.k(this.d, min2, b08Var2.a);
                int i6 = this.d + min2;
                this.d = i6;
                int i7 = this.c;
                if (i6 != i7) {
                    continue;
                } else {
                    if (this.e) {
                        if (xec.p(0, i7, -1, b08Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        b08Var2.M(this.c - 4);
                    } else {
                        b08Var2.M(i7);
                    }
                    b08Var2.N(0);
                    this.a.b(b08Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override
    public final void c(kvb kvbVar, p84 p84Var, b9c b9cVar) {
        this.a.c(kvbVar, p84Var, b9cVar);
        this.f = true;
    }

    @Override
    public final void d() {
        this.f = true;
    }
}
