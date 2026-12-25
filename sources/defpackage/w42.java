package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class w42 extends View {
    public final oa5 a;
    public final v42 b;

    public w42(Context context, y42 y42Var, v42 v42Var) {
        super(context);
        this.b = v42Var;
        oa5 a = zi0.a(y42Var.e, y42Var.L4, y42Var.M4, this);
        this.a = a;
        a.setCallback(this);
        a.setAlpha(0);
        y42Var.j1.add(a);
        setVisibility(4);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int min = Math.min(getHeight(), (int) Math.ceil(this.b.get() + cn.M(5.33f)));
        oa5 oa5Var = this.a;
        Rect bounds = oa5Var.getBounds();
        if (bounds.right != getWidth() || bounds.bottom != min || bounds.left != 0 || bounds.top != 0) {
            oa5Var.setBounds(0, 0, getWidth(), min);
        }
        oa5Var.draw(canvas);
    }

    public void setFadeAlpha(float f) {
        int i;
        int i2 = (int) (f * 255.0f);
        oa5 oa5Var = this.a;
        if (oa5Var.c != i2) {
            oa5Var.setAlpha(i2);
        }
        if (i2 > 0) {
            i = 0;
        } else {
            i = 4;
        }
        setVisibility(i);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.a && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
