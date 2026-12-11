package defpackage;

import android.graphics.Point;
public final class zi4 implements Runnable {
    public final byte a;
    public final cj4 b;
    public final int c;
    public final int d;

    public zi4(cj4 cj4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = cj4Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                cj4 cj4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (cj4Var.X != i2 || cj4Var.Y != i3) {
                    cj4Var.X = i2;
                    cj4Var.Y = i3;
                    int o = uma.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = am.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (uma.o() == 0 && ((i = cj4Var.X) > 1280 || cj4Var.Y > 1280)) {
                        cj4Var.X = i / 2;
                        cj4Var.Y /= 2;
                    }
                    int i5 = cj4Var.X;
                    if (i5 > i4 || cj4Var.Y > i4) {
                        int i6 = cj4Var.Y;
                        if (i5 > i6) {
                            cj4Var.Y = (int) (i6 / (i4 / i5));
                            cj4Var.X = i4;
                        } else {
                            cj4Var.X = (int) (i5 / (i4 / i6));
                            cj4Var.Y = i4;
                        }
                    }
                    cj4Var.a0 = false;
                    cj4Var.d();
                    cj4Var.e0.run();
                    return;
                }
                return;
            case 1:
                cj4 cj4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                cj4Var2.n = i7;
                cj4Var2.r = i8;
                return;
            default:
                cj4 cj4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                hn0 hn0Var = cj4Var3.J;
                hn0Var.l = i9;
                hn0Var.m = i10;
                return;
        }
    }
}
