package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class y98 extends FrameLayout {
    public final byte a;
    public final ya8 b;

    public y98(ya8 ya8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ya8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        float f = 1.0f;
        ya8 ya8Var = this.b;
        switch (b) {
            case 0:
                if (ya8Var.v2.getVisibility() == 0 && ya8Var.v2.getLayoutParams().width != (x = (int) (((ya8Var.q2.getX() + ya8Var.q2.getMeasuredWidth()) - ya8Var.v2.getX()) + gl.M(10.0f)))) {
                    ya8Var.v2.getLayoutParams().width = x;
                    ya8Var.v2.invalidate();
                    ya8Var.v2.requestLayout();
                }
                super.dispatchDraw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (ya8Var.t1 && ya8Var.H0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - ya8Var.H0.c()) - gl.M(6.0f), 0.0f);
                    lm lmVar = ya8Var.J0;
                    if (!ya8Var.L0) {
                        f = 0.0f;
                    }
                    float e = lmVar.e(false, f);
                    canvas.scale(e, e, ya8Var.H0.c() / 2.0f, gl.M(20.0f));
                    gn gnVar = ya8Var.H0;
                    gnVar.C = 255;
                    gnVar.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                if (ya8Var.t1 && ya8Var.G0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - ya8Var.G0.c()) - gl.M(6.0f), 0.0f);
                    lm lmVar2 = ya8Var.I0;
                    if (!ya8Var.K0) {
                        f = 0.0f;
                    }
                    float e2 = lmVar2.e(false, f);
                    canvas.scale(e2, e2, ya8Var.G0.c() / 2.0f, gl.M(20.0f));
                    gn gnVar2 = ya8Var.G0;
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
        ya8 ya8Var = this.b;
        switch (b) {
            case 1:
                if (drawable == ya8Var.H0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 2:
                if (drawable == ya8Var.G0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
