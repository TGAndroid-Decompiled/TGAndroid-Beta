package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class x04 extends FrameLayout {
    public final x24 a;

    public x04(x24 x24Var, Context context) {
        super(context);
        this.a = x24Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x24 x24Var = this.a;
        c14 c14Var = x24Var.J;
        xz3 xz3Var = x24Var.W;
        k14 k14Var = x24Var.Q;
        if (view != k14Var && view != xz3Var) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = c14Var.getY() + c14Var.getMeasuredHeight() + 1.0f;
        if (view == k14Var && xz3Var != null) {
            y = Math.max(y, xz3Var.getY() + xz3Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (gl.M(16.0f) * x24Var.b.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
