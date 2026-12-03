package defpackage;

import android.graphics.Point;
public final class vvb extends jzd {
    public final byte a;
    public final zr7 b;

    public vvb(zr7 zr7Var, byte b) {
        this.a = b;
        this.b = zr7Var;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 1:
                ((pqc) this.b).w.invalidate();
                return;
            default:
                return;
        }
    }

    @Override
    public final void b(int i, int i2) {
        boolean z;
        switch (this.a) {
            case 0:
                Point point = ol.q;
                boolean z2 = false;
                if (point.x <= point.y) {
                    z = true;
                } else {
                    z = false;
                }
                if (i <= i2) {
                    z2 = true;
                }
                if (z == z2) {
                    ((mwb) this.b).z0.invalidate();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
