package defpackage;

import java.nio.ByteBuffer;
public final class yy7 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final int g;
    public final boolean h;

    public yy7(xy7 xy7Var) {
        boolean z;
        boolean z2;
        boolean e;
        boolean z3;
        boolean z4;
        byte b;
        byte b2;
        byte b3;
        byte b4 = xy7Var.a;
        ByteBuffer byteBuffer = xy7Var.b;
        boolean z5 = true;
        if (b4 == 1) {
            z = true;
        } else {
            z = false;
        }
        p5f.f(z);
        int remaining = byteBuffer.remaining();
        byte[] bArr = new byte[remaining];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        kf1 kf1Var = new kf1(remaining, bArr);
        this.g = kf1Var.f(3);
        kf1Var.m();
        boolean e2 = kf1Var.e();
        this.a = e2;
        if (e2) {
            kf1Var.f(5);
            this.b = false;
            this.h = false;
        } else {
            if (kf1Var.e()) {
                kf1Var.n(64);
                if (kf1Var.e()) {
                    int i = 0;
                    while (!kf1Var.e()) {
                        i++;
                    }
                    if (i < 32) {
                        kf1Var.n(i);
                    }
                }
                boolean e3 = kf1Var.e();
                this.b = e3;
                if (e3) {
                    kf1Var.n(47);
                }
            } else {
                this.b = false;
            }
            this.h = kf1Var.e();
            int f = kf1Var.f(5);
            for (int i2 = 0; i2 <= f; i2++) {
                kf1Var.n(12);
                if (i2 == 0) {
                    if (kf1Var.f(5) > 7) {
                        kf1Var.e();
                    }
                } else if (kf1Var.f(5) > 7) {
                    kf1Var.m();
                }
                if (this.b) {
                    kf1Var.m();
                }
                if (this.h && kf1Var.e()) {
                    if (i2 == 0) {
                        kf1Var.f(4);
                    } else {
                        kf1Var.n(4);
                    }
                }
            }
        }
        int f2 = kf1Var.f(4);
        int f3 = kf1Var.f(4);
        kf1Var.n(f2 + 1);
        kf1Var.n(f3 + 1);
        if (!this.a) {
            z2 = kf1Var.e();
            this.c = z2;
        } else {
            this.c = false;
            z2 = false;
        }
        if (z2) {
            kf1Var.n(4);
            kf1Var.n(3);
        }
        kf1Var.n(3);
        if (this.a) {
            this.e = true;
            this.d = true;
            this.f = 0;
        } else {
            kf1Var.n(4);
            boolean e4 = kf1Var.e();
            if (e4) {
                kf1Var.n(2);
            }
            if (kf1Var.e()) {
                this.d = true;
                e = true;
            } else {
                e = kf1Var.e();
                this.d = e;
            }
            if (e) {
                if (kf1Var.e()) {
                    this.e = true;
                } else {
                    this.e = kf1Var.e();
                }
            } else {
                this.e = true;
            }
            if (e4) {
                this.f = kf1Var.f(3) + 1;
            } else {
                this.f = 0;
            }
        }
        kf1Var.n(3);
        boolean e5 = kf1Var.e();
        if (this.g == 2 && e5) {
            z3 = kf1Var.e();
        } else {
            z3 = false;
        }
        if (this.g != 1) {
            z4 = kf1Var.e();
        } else {
            z4 = false;
        }
        if (kf1Var.e()) {
            b2 = (byte) kf1Var.f(8);
            b3 = (byte) kf1Var.f(8);
            b = (byte) kf1Var.f(8);
        } else {
            b = 0;
            b2 = 0;
            b3 = 0;
        }
        if (z4) {
            kf1Var.m();
        } else if (b2 != 1 || b3 != 13 || b != 0) {
            kf1Var.m();
            int i3 = this.g;
            if (i3 == 0) {
                r1 = true;
            } else if (i3 == 1) {
                z5 = false;
            } else if (z3) {
                boolean e6 = kf1Var.e();
                z5 = e6 ? kf1Var.e() : false;
                r1 = e6;
            } else {
                z5 = false;
                r1 = true;
            }
            if (r1 && z5) {
                kf1Var.f(2);
            }
        }
        kf1Var.m();
    }
}
