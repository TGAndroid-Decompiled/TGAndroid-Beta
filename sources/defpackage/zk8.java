package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class zk8 extends FrameLayout {
    public final byte a;
    public final xl8 b;

    public zk8(xl8 xl8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = xl8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        float f = 1.0f;
        xl8 xl8Var = this.b;
        switch (b) {
            case 0:
                if (xl8Var.j2.getVisibility() == 0 && xl8Var.j2.getLayoutParams().width != (x = (int) (((xl8Var.e2.getX() + xl8Var.e2.getMeasuredWidth()) - xl8Var.j2.getX()) + cm.M(10.0f)))) {
                    xl8Var.j2.getLayoutParams().width = x;
                    xl8Var.j2.invalidate();
                    xl8Var.j2.requestLayout();
                }
                super.dispatchDraw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (xl8Var.h1 && xl8Var.v0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - xl8Var.v0.c()) - cm.M(6.0f), 0.0f);
                    hn hnVar = xl8Var.x0;
                    if (!xl8Var.z0) {
                        f = 0.0f;
                    }
                    float e = hnVar.e(false, f);
                    canvas.scale(e, e, xl8Var.v0.c() / 2.0f, cm.M(20.0f));
                    jo joVar = xl8Var.v0;
                    joVar.C = 255;
                    joVar.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                if (xl8Var.h1 && xl8Var.u0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - xl8Var.u0.c()) - cm.M(6.0f), 0.0f);
                    hn hnVar2 = xl8Var.w0;
                    if (!xl8Var.y0) {
                        f = 0.0f;
                    }
                    float e2 = hnVar2.e(false, f);
                    canvas.scale(e2, e2, xl8Var.u0.c() / 2.0f, cm.M(20.0f));
                    jo joVar2 = xl8Var.u0;
                    joVar2.C = 255;
                    joVar2.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        xl8 xl8Var = this.b;
        switch (b) {
            case 1:
                if (drawable == xl8Var.v0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 2:
                if (drawable == xl8Var.u0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
