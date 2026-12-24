package defpackage;
public final class yv7 implements e24 {
    public final ye8 a;
    public final zv7 b;
    public final String c;
    public final int d;
    public final String e;
    public vmc f;
    public String g;
    public byte h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public yv7(String str, int i, String str2) {
        ye8 ye8Var = new ye8(4);
        this.a = ye8Var;
        ye8Var.a[0] = -1;
        this.b = new Object();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override
    public final void a(ye8 ye8Var) {
        boolean z;
        boolean z2;
        this.f.getClass();
        while (ye8Var.a() > 0) {
            byte b = this.h;
            ye8 ye8Var2 = this.a;
            boolean z3 = true;
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        int min = Math.min(ye8Var.a(), this.m - this.i);
                        this.f.e(min, ye8Var);
                        int i = this.i + min;
                        this.i = i;
                        if (i >= this.m) {
                            if (this.n == -9223372036854775807L) {
                                z3 = false;
                            }
                            alf.q(z3);
                            this.f.a(this.n, 1, this.m, 0, null);
                            this.n += this.l;
                            this.i = 0;
                            this.h = (byte) 0;
                        }
                    } else {
                        w5c.e();
                        return;
                    }
                } else {
                    int min2 = Math.min(ye8Var.a(), 4 - this.i);
                    ye8Var.k(this.i, min2, ye8Var2.a);
                    int i2 = this.i + min2;
                    this.i = i2;
                    if (i2 >= 4) {
                        ye8Var2.N(0);
                        int m = ye8Var2.m();
                        zv7 zv7Var = this.b;
                        if (!zv7Var.a(m)) {
                            this.i = 0;
                            this.h = (byte) 1;
                        } else {
                            this.m = zv7Var.c;
                            if (!this.j) {
                                this.l = (zv7Var.g * 1000000) / zv7Var.d;
                                hx4 hx4Var = new hx4();
                                hx4Var.a = this.g;
                                hx4Var.r = zt7.n(this.e);
                                hx4Var.s = zt7.n(zv7Var.b);
                                hx4Var.t = 4096;
                                hx4Var.M = zv7Var.e;
                                hx4Var.O = zv7Var.d;
                                hx4Var.d = this.c;
                                hx4Var.f = this.d;
                                this.f.g(new ix4(hx4Var));
                                this.j = true;
                            }
                            ye8Var2.N(0);
                            this.f.e(4, ye8Var2);
                            this.h = (byte) 2;
                        }
                    }
                }
            } else {
                byte[] bArr = ye8Var.a;
                int i3 = ye8Var.b;
                int i4 = ye8Var.c;
                while (true) {
                    if (i3 < i4) {
                        byte b2 = bArr[i3];
                        if ((b2 & 255) == 255) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (this.k && (b2 & 224) == 224) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.k = z;
                        if (z2) {
                            ye8Var.N(i3 + 1);
                            this.k = false;
                            ye8Var2.a[1] = bArr[i3];
                            this.i = 2;
                            this.h = (byte) 1;
                            break;
                        }
                        i3++;
                    } else {
                        ye8Var.N(i4);
                        break;
                    }
                }
            }
        }
    }

    @Override
    public final void c() {
        this.h = (byte) 0;
        this.i = 0;
        this.k = false;
        this.n = -9223372036854775807L;
    }

    @Override
    public final void f(int i, long j) {
        this.n = j;
    }

    @Override
    public final void g(vf4 vf4Var, rrc rrcVar) {
        rrcVar.a();
        rrcVar.b();
        this.g = rrcVar.e;
        rrcVar.b();
        this.f = vf4Var.n1(rrcVar.d, 1);
    }

    @Override
    public final void d() {
    }

    @Override
    public final void e() {
    }
}
