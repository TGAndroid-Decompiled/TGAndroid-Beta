package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class z22 extends View {
    public final z25 a;
    public final y22 b;

    public z22(Context context, b32 b32Var, y22 y22Var) {
        super(context);
        this.b = y22Var;
        z25 a = hh0.a(b32Var.e, b32Var.I4, b32Var.J4, this);
        this.a = a;
        a.setCallback(this);
        a.setAlpha(0);
        b32Var.g1.add(a);
        setVisibility(4);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int min = Math.min(getHeight(), (int) Math.ceil(this.b.get() + ul.M(5.33f)));
        z25 z25Var = this.a;
        Rect bounds = z25Var.getBounds();
        if (bounds.right != getWidth() || bounds.bottom != min || bounds.left != 0 || bounds.top != 0) {
            z25Var.setBounds(0, 0, getWidth(), min);
        }
        z25Var.draw(canvas);
    }

    public void setFadeAlpha(float f) {
        int i;
        int i2 = (int) (f * 255.0f);
        z25 z25Var = this.a;
        if (z25Var.c != i2) {
            z25Var.setAlpha(i2);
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
