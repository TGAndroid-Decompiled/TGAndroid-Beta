package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class zw4 extends jpa {
    public final ex4 g0;

    public zw4(ex4 ex4Var, Context context) {
        super(context, null);
        this.g0 = ex4Var;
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
        if (drawable instanceof pi7) {
            ((pi7) drawable).o();
        }
        ex4 ex4Var = this.g0;
        ex4Var.n1.a = ex4Var.m1.c(drawable);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.M) {
            ex4 ex4Var = this.g0;
            j05 j05Var = ex4Var.n1.a;
            if (j05Var instanceof k05) {
                ((k05) j05Var).b(getWidth(), getHeight());
            }
            ex4Var.n1.e(0.0f, 0.0f, getWidth(), getHeight(), canvas);
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final Drawable getNewDrawable() {
        Drawable drawable = this.g0.x1;
        if (drawable != null) {
            return drawable;
        }
        return super.getNewDrawable();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.g0.E0();
    }
}
