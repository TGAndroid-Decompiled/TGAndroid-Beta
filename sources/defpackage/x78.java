package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class x78 extends FrameLayout {
    public final byte a;
    public final x88 b;

    public x78(x88 x88Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = x88Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        float f = 1.0f;
        x88 x88Var = this.b;
        switch (b) {
            case 0:
                if (x88Var.v2.getVisibility() == 0 && x88Var.v2.getLayoutParams().width != (x = (int) (((x88Var.q2.getX() + x88Var.q2.getMeasuredWidth()) - x88Var.v2.getX()) + hm.L(10.0f)))) {
                    x88Var.v2.getLayoutParams().width = x;
                    x88Var.v2.invalidate();
                    x88Var.v2.requestLayout();
                }
                super.dispatchDraw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (x88Var.t1 && x88Var.H0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - x88Var.H0.c()) - hm.L(6.0f), 0.0f);
                    mn mnVar = x88Var.J0;
                    if (!x88Var.L0) {
                        f = 0.0f;
                    }
                    float e = mnVar.e(false, f);
                    canvas.scale(e, e, x88Var.H0.c() / 2.0f, hm.L(20.0f));
                    io ioVar = x88Var.H0;
                    ioVar.C = 255;
                    ioVar.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                if (x88Var.t1 && x88Var.G0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - x88Var.G0.c()) - hm.L(6.0f), 0.0f);
                    mn mnVar2 = x88Var.I0;
                    if (!x88Var.K0) {
                        f = 0.0f;
                    }
                    float e2 = mnVar2.e(false, f);
                    canvas.scale(e2, e2, x88Var.G0.c() / 2.0f, hm.L(20.0f));
                    io ioVar2 = x88Var.G0;
                    ioVar2.C = 255;
                    ioVar2.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        x88 x88Var = this.b;
        switch (b) {
            case 1:
                if (drawable == x88Var.H0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 2:
                if (drawable == x88Var.G0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
