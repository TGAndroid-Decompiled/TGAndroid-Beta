package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class vx4 extends rpa {
    public final ay4 m0;

    public vx4(ay4 ay4Var, Context context) {
        super(context, null);
        this.m0 = ay4Var;
    }

    @Override
    public final boolean O() {
        return false;
    }

    @Override
    public final boolean P() {
        return false;
    }

    @Override
    public final void T(Drawable drawable) {
        if (drawable instanceof lj7) {
            ((lj7) drawable).o();
        }
        ay4 ay4Var = this.m0;
        ay4Var.n1.a = ay4Var.m1.c(drawable);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.M) {
            ay4 ay4Var = this.m0;
            f15 f15Var = ay4Var.n1.a;
            if (f15Var instanceof g15) {
                ((g15) f15Var).b(getWidth(), getHeight());
            }
            ay4Var.n1.e(0.0f, 0.0f, getWidth(), getHeight(), canvas);
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final Drawable getNewDrawable() {
        Drawable drawable = this.m0.x1;
        if (drawable != null) {
            return drawable;
        }
        return super.getNewDrawable();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.m0.E0();
    }
}
