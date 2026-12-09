package defpackage;
public final class xe8 implements zec {
    public final nx3 a;
    public final kf1 b = new kf1(10, new byte[10]);
    public byte c = 0;
    public int d;
    public i1c e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public xe8(nx3 nx3Var) {
        this.a = nx3Var;
    }

    @Override
    public final void a(int i, z58 z58Var) {
        int i2;
        byte b;
        byte b2;
        int i3;
        long j;
        this.e.getClass();
        int i4 = i & 1;
        int i5 = -1;
        byte b3 = 2;
        int i6 = 0;
        byte b4 = 3;
        nx3 nx3Var = this.a;
        if (i4 != 0) {
            byte b5 = this.c;
            if (b5 != 0 && b5 != 1) {
                if (b5 != 2) {
                    if (b5 == 3) {
                        if (this.j != -1) {
                            ood.f("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                        }
                        nx3Var.e();
                    } else {
                        bqb.b();
                        return;
                    }
                } else {
                    ood.f("PesReader", "Unexpected start indicator reading extended header");
                }
            }
            if (z58Var.c == 0) {
                nx3Var.f();
            }
            this.c = (byte) 1;
            this.d = 0;
        }
        int i7 = i;
        while (z58Var.a() > 0) {
            byte b6 = this.c;
            if (b6 != 0) {
                kf1 kf1Var = this.b;
                if (b6 != 1) {
                    if (b6 != b3) {
                        if (b6 == b4) {
                            int a = z58Var.a();
                            int i8 = this.j;
                            if (i8 == i5) {
                                i3 = i6;
                            } else {
                                i3 = a - i8;
                            }
                            if (i3 > 0) {
                                a -= i3;
                                z58Var.M(z58Var.b + a);
                            }
                            nx3Var.b(z58Var);
                            int i9 = this.j;
                            if (i9 != i5) {
                                int i10 = i9 - a;
                                this.j = i10;
                                if (i10 == 0) {
                                    nx3Var.e();
                                    this.c = (byte) 1;
                                    this.d = i6;
                                }
                            }
                            i2 = i6;
                            b = b4;
                        } else {
                            bqb.b();
                            return;
                        }
                    } else {
                        if (b(z58Var, kf1Var.b, Math.min(10, this.i)) && b(z58Var, null, this.i)) {
                            kf1Var.l(i6);
                            int i11 = 4;
                            if (this.f) {
                                kf1Var.n(4);
                                kf1Var.n(1);
                                kf1Var.n(1);
                                long f = (kf1Var.f(b4) << 30) | (kf1Var.f(15) << 15) | kf1Var.f(15);
                                kf1Var.n(1);
                                if (!this.h && this.g) {
                                    kf1Var.n(4);
                                    kf1Var.n(1);
                                    kf1Var.n(1);
                                    kf1Var.n(1);
                                    this.e.b((kf1Var.f(b4) << 30) | (kf1Var.f(15) << 15) | kf1Var.f(15));
                                    this.h = true;
                                }
                                j = this.e.b(f);
                            } else {
                                j = -9223372036854775807L;
                            }
                            if (!this.k) {
                                i11 = 0;
                            }
                            i7 |= i11;
                            nx3Var.g(i7, j);
                            this.c = (byte) 3;
                            this.d = 0;
                            b4 = 3;
                            i5 = -1;
                            b3 = 2;
                            i6 = 0;
                        } else {
                            b = b4;
                            i2 = i6;
                        }
                    }
                } else {
                    b = b4;
                    if (b(z58Var, kf1Var.b, 9)) {
                        if (e()) {
                            b2 = 2;
                        } else {
                            b2 = 0;
                        }
                        this.c = b2;
                        i2 = 0;
                        this.d = 0;
                    } else {
                        i2 = 0;
                    }
                }
            } else {
                i2 = i6;
                b = b4;
                z58Var.O(z58Var.a());
            }
            b4 = b;
            i6 = i2;
            i5 = -1;
            b3 = 2;
        }
    }

    public final boolean b(z58 z58Var, byte[] bArr, int i) {
        int min = Math.min(z58Var.a(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            z58Var.O(min);
        } else {
            z58Var.k(this.d, min, bArr);
        }
        int i2 = this.d + min;
        this.d = i2;
        if (i2 == i) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(i1c i1cVar, oa4 oa4Var, yec yecVar) {
        this.e = i1cVar;
        this.a.h(oa4Var, yecVar);
    }

    @Override
    public final void d() {
        this.c = (byte) 0;
        this.d = 0;
        this.h = false;
        this.a.d();
    }

    public final boolean e() {
        kf1 kf1Var = this.b;
        kf1Var.l(0);
        int f = kf1Var.f(24);
        if (f != 1) {
            k10.p(f, "Unexpected start code prefix: ", "PesReader");
            this.j = -1;
            return false;
        }
        kf1Var.n(8);
        int f2 = kf1Var.f(16);
        kf1Var.n(5);
        this.k = kf1Var.e();
        kf1Var.n(2);
        this.f = kf1Var.e();
        this.g = kf1Var.e();
        kf1Var.n(6);
        int f3 = kf1Var.f(8);
        this.i = f3;
        if (f2 == 0) {
            this.j = -1;
            return true;
        }
        int i = (f2 - 3) - f3;
        this.j = i;
        if (i < 0) {
            ood.f("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }
}
