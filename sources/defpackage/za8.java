package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class za8 extends FrameLayout {
    public final byte a;
    public final xb8 b;

    public za8(xb8 xb8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = xb8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        float f = 1.0f;
        xb8 xb8Var = this.b;
        switch (b) {
            case 0:
                if (xb8Var.j2.getVisibility() == 0 && xb8Var.j2.getLayoutParams().width != (x = (int) (((xb8Var.e2.getX() + xb8Var.e2.getMeasuredWidth()) - xb8Var.j2.getX()) + pm.M(10.0f)))) {
                    xb8Var.j2.getLayoutParams().width = x;
                    xb8Var.j2.invalidate();
                    xb8Var.j2.requestLayout();
                }
                super.dispatchDraw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (xb8Var.h1 && xb8Var.v0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - xb8Var.v0.c()) - pm.M(6.0f), 0.0f);
                    un unVar = xb8Var.x0;
                    if (!xb8Var.z0) {
                        f = 0.0f;
                    }
                    float f2 = unVar.f(false, f);
                    canvas.scale(f2, f2, xb8Var.v0.c() / 2.0f, pm.M(20.0f));
                    wo woVar = xb8Var.v0;
                    woVar.C = 255;
                    woVar.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                if (xb8Var.h1 && xb8Var.u0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - xb8Var.u0.c()) - pm.M(6.0f), 0.0f);
                    un unVar2 = xb8Var.w0;
                    if (!xb8Var.y0) {
                        f = 0.0f;
                    }
                    float f3 = unVar2.f(false, f);
                    canvas.scale(f3, f3, xb8Var.u0.c() / 2.0f, pm.M(20.0f));
                    wo woVar2 = xb8Var.u0;
                    woVar2.C = 255;
                    woVar2.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        xb8 xb8Var = this.b;
        switch (b) {
            case 1:
                if (drawable == xb8Var.v0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 2:
                if (drawable == xb8Var.u0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
