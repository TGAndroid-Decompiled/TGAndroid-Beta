package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class xb8 extends FrameLayout {
    public final byte a;
    public final wc8 b;

    public xb8(wc8 wc8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = wc8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        float f = 1.0f;
        wc8 wc8Var = this.b;
        switch (b) {
            case 0:
                if (wc8Var.z2.getVisibility() == 0 && wc8Var.z2.getLayoutParams().width != (x = (int) (((wc8Var.u2.getX() + wc8Var.u2.getMeasuredWidth()) - wc8Var.z2.getX()) + pl.M(10.0f)))) {
                    wc8Var.z2.getLayoutParams().width = x;
                    wc8Var.z2.invalidate();
                    wc8Var.z2.requestLayout();
                }
                super.dispatchDraw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (wc8Var.x1 && wc8Var.L0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - wc8Var.L0.c()) - pl.M(6.0f), 0.0f);
                    um umVar = wc8Var.N0;
                    if (!wc8Var.P0) {
                        f = 0.0f;
                    }
                    float e = umVar.e(false, f);
                    canvas.scale(e, e, wc8Var.L0.c() / 2.0f, pl.M(20.0f));
                    un unVar = wc8Var.L0;
                    unVar.C = 255;
                    unVar.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                if (wc8Var.x1 && wc8Var.K0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - wc8Var.K0.c()) - pl.M(6.0f), 0.0f);
                    um umVar2 = wc8Var.M0;
                    if (!wc8Var.O0) {
                        f = 0.0f;
                    }
                    float e2 = umVar2.e(false, f);
                    canvas.scale(e2, e2, wc8Var.K0.c() / 2.0f, pl.M(20.0f));
                    un unVar2 = wc8Var.K0;
                    unVar2.C = 255;
                    unVar2.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        wc8 wc8Var = this.b;
        switch (b) {
            case 1:
                if (drawable == wc8Var.L0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 2:
                if (drawable == wc8Var.K0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
