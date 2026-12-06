package defpackage;

import android.graphics.Point;
public final class wi4 implements Runnable {
    public final byte a;
    public final zi4 b;
    public final int c;
    public final int d;

    public wi4(zi4 zi4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = zi4Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                zi4 zi4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (zi4Var.X != i2 || zi4Var.Y != i3) {
                    zi4Var.X = i2;
                    zi4Var.Y = i3;
                    int o = fma.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = ul.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (fma.o() == 0 && ((i = zi4Var.X) > 1280 || zi4Var.Y > 1280)) {
                        zi4Var.X = i / 2;
                        zi4Var.Y /= 2;
                    }
                    int i5 = zi4Var.X;
                    if (i5 > i4 || zi4Var.Y > i4) {
                        int i6 = zi4Var.Y;
                        if (i5 > i6) {
                            zi4Var.Y = (int) (i6 / (i4 / i5));
                            zi4Var.X = i4;
                        } else {
                            zi4Var.X = (int) (i5 / (i4 / i6));
                            zi4Var.Y = i4;
                        }
                    }
                    zi4Var.a0 = false;
                    zi4Var.d();
                    zi4Var.e0.run();
                    return;
                }
                return;
            case 1:
                zi4 zi4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                zi4Var2.n = i7;
                zi4Var2.r = i8;
                return;
            default:
                zi4 zi4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                bn0 bn0Var = zi4Var3.J;
                bn0Var.l = i9;
                bn0Var.m = i10;
                return;
        }
    }
}
