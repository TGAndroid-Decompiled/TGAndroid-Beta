package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class z04 extends FrameLayout {
    public final x34 a;

    public z04(x34 x34Var, Context context) {
        super(context);
        this.a = x34Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x34 x34Var = this.a;
        c14 c14Var = x34Var.p0;
        if (view == x34Var.i0) {
            canvas.save();
            canvas.clipRect(0.0f, c14Var.getY() + c14Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }
}
