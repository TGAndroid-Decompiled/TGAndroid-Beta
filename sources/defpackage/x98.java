package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class x98 extends FrameLayout {
    public final byte a;
    public final xa8 b;

    public x98(xa8 xa8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = xa8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        float f = 1.0f;
        xa8 xa8Var = this.b;
        switch (b) {
            case 0:
                if (xa8Var.v2.getVisibility() == 0 && xa8Var.v2.getLayoutParams().width != (x = (int) (((xa8Var.q2.getX() + xa8Var.q2.getMeasuredWidth()) - xa8Var.v2.getX()) + gl.M(10.0f)))) {
                    xa8Var.v2.getLayoutParams().width = x;
                    xa8Var.v2.invalidate();
                    xa8Var.v2.requestLayout();
                }
                super.dispatchDraw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (xa8Var.t1 && xa8Var.H0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - xa8Var.H0.c()) - gl.M(6.0f), 0.0f);
                    lm lmVar = xa8Var.J0;
                    if (!xa8Var.L0) {
                        f = 0.0f;
                    }
                    float e = lmVar.e(false, f);
                    canvas.scale(e, e, xa8Var.H0.c() / 2.0f, gl.M(20.0f));
                    gn gnVar = xa8Var.H0;
                    gnVar.C = 255;
                    gnVar.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                if (xa8Var.t1 && xa8Var.G0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - xa8Var.G0.c()) - gl.M(6.0f), 0.0f);
                    lm lmVar2 = xa8Var.I0;
                    if (!xa8Var.K0) {
                        f = 0.0f;
                    }
                    float e2 = lmVar2.e(false, f);
                    canvas.scale(e2, e2, xa8Var.G0.c() / 2.0f, gl.M(20.0f));
                    gn gnVar2 = xa8Var.G0;
                    gnVar2.C = 255;
                    gnVar2.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        xa8 xa8Var = this.b;
        switch (b) {
            case 1:
                if (drawable == xa8Var.H0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 2:
                if (drawable == xa8Var.G0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
