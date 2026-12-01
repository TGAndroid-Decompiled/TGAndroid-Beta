package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class w12 {
    public final byte a;
    public final x12 b;

    public w12(x12 x12Var, byte b) {
        this.a = b;
        this.b = x12Var;
    }

    public final void a(Canvas canvas, RectF rectF) {
        byte b = this.a;
        x12 x12Var = this.b;
        switch (b) {
            case 0:
                x12Var.g(canvas, rectF);
                return;
            case 1:
                ub9 ub9Var = (ub9) x12Var.y;
                int width = ub9Var.getWidth();
                int height = ub9Var.getHeight();
                if ((ub9Var.getParent() instanceof ViewGroup) && ((ViewGroup) ub9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (ub9Var.getClipToPadding()) {
                    canvas.clipRect(ub9Var.getPaddingLeft(), ub9Var.getPaddingTop(), width - ub9Var.getPaddingRight(), height - ub9Var.getPaddingBottom());
                }
                ub9Var.e(canvas, rectF);
                return;
            default:
                x12Var.f(canvas, rectF);
                return;
        }
    }
}
