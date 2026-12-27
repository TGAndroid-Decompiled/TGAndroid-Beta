package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.FrameLayout;
public final class xa1 extends FrameLayout {
    public final byte a;
    public int b;
    public final a38 c;

    public xa1(a38 a38Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.c = a38Var;
        this.b = -1;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.a;
        a38 a38Var = this.c;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int measuredWidth = (getMeasuredWidth() + getMeasuredHeight()) << 16;
                if (this.b != measuredWidth) {
                    this.b = measuredWidth;
                    ((ib1) a38Var).P.f();
                    return;
                }
                return;
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                int i5 = i4 - i2;
                int i6 = this.b;
                if (i6 != -1 && Math.abs(i6 - i5) > an.M(20.0f)) {
                    uh2 uh2Var = (uh2) a38Var;
                    uh2Var.b.E0(uh2Var.Z - 1);
                }
                this.b = i5;
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                Point point = an.q;
                int i7 = point.x + point.y;
                int i8 = this.b;
                if (i8 > 0 && i8 != i7) {
                    setVisibility(8);
                    wm5 wm5Var = (wm5) a38Var;
                    wm5Var.y = false;
                    wm5Var.a();
                }
                this.b = i7;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 2:
                super.setVisibility(i);
                if (i == 8) {
                    this.b = -1;
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    public xa1(ib1 ib1Var, Context context) {
        super(context);
        this.a = (byte) 0;
        this.c = ib1Var;
    }
}
