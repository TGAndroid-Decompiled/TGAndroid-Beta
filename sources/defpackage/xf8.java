package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class xf8 extends FrameLayout {
    public final byte a;
    public final vg8 b;

    public xf8(vg8 vg8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = vg8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        float f = 1.0f;
        vg8 vg8Var = this.b;
        switch (b) {
            case 0:
                if (vg8Var.g2.getVisibility() == 0 && vg8Var.g2.getLayoutParams().width != (x = (int) (((vg8Var.b2.getX() + vg8Var.b2.getMeasuredWidth()) - vg8Var.g2.getX()) + bm.M(10.0f)))) {
                    vg8Var.g2.getLayoutParams().width = x;
                    vg8Var.g2.invalidate();
                    vg8Var.g2.requestLayout();
                }
                super.dispatchDraw(canvas);
                return;
            case 1:
                super.dispatchDraw(canvas);
                if (vg8Var.e1 && vg8Var.s0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - vg8Var.s0.c()) - bm.M(6.0f), 0.0f);
                    gn gnVar = vg8Var.u0;
                    if (!vg8Var.w0) {
                        f = 0.0f;
                    }
                    float f2 = gnVar.f(false, f);
                    canvas.scale(f2, f2, vg8Var.s0.c() / 2.0f, bm.M(20.0f));
                    io ioVar = vg8Var.s0;
                    ioVar.C = 255;
                    ioVar.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                if (vg8Var.e1 && vg8Var.r0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - vg8Var.r0.c()) - bm.M(6.0f), 0.0f);
                    gn gnVar2 = vg8Var.t0;
                    if (!vg8Var.v0) {
                        f = 0.0f;
                    }
                    float f3 = gnVar2.f(false, f);
                    canvas.scale(f3, f3, vg8Var.r0.c() / 2.0f, bm.M(20.0f));
                    io ioVar2 = vg8Var.r0;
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
        vg8 vg8Var = this.b;
        switch (b) {
            case 1:
                if (drawable == vg8Var.s0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            case 2:
                if (drawable == vg8Var.r0 || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
