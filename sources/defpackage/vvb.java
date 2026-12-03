package defpackage;

import android.graphics.Point;
public final class vvb extends jzd {
    public final byte a;
    public final as7 b;

    public vvb(as7 as7Var, byte b) {
        this.a = b;
        this.b = as7Var;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 1:
                ((qqc) this.b).w.invalidate();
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
                Point point = pl.q;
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
