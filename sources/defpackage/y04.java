package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class y04 extends FrameLayout {
    public final w34 a;

    public y04(w34 w34Var, Context context) {
        super(context);
        this.a = w34Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        w34 w34Var = this.a;
        b14 b14Var = w34Var.p0;
        if (view == w34Var.i0) {
            canvas.save();
            canvas.clipRect(0.0f, b14Var.getY() + b14Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }
}
