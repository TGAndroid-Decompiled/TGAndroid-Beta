package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class y14 extends FrameLayout {
    public final w44 a;

    public y14(w44 w44Var, Context context) {
        super(context);
        this.a = w44Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        w44 w44Var = this.a;
        b24 b24Var = w44Var.p0;
        if (view == w44Var.i0) {
            canvas.save();
            canvas.clipRect(0.0f, b24Var.getY() + b24Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }
}
