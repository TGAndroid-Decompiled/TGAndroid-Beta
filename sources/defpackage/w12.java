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
                tb9 tb9Var = (tb9) x12Var.y;
                int width = tb9Var.getWidth();
                int height = tb9Var.getHeight();
                if ((tb9Var.getParent() instanceof ViewGroup) && ((ViewGroup) tb9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (tb9Var.getClipToPadding()) {
                    canvas.clipRect(tb9Var.getPaddingLeft(), tb9Var.getPaddingTop(), width - tb9Var.getPaddingRight(), height - tb9Var.getPaddingBottom());
                }
                tb9Var.e(canvas, rectF);
                return;
            default:
                x12Var.f(canvas, rectF);
                return;
        }
    }
}
