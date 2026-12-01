package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class w14 extends FrameLayout {
    public final w34 a;

    public w14(w34 w34Var, Context context) {
        super(context);
        this.a = w34Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        w34 w34Var = this.a;
        b24 b24Var = w34Var.J;
        w04 w04Var = w34Var.W;
        j24 j24Var = w34Var.Q;
        if (view != j24Var && view != w04Var) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = b24Var.getY() + b24Var.getMeasuredHeight() + 1.0f;
        if (view == j24Var && w04Var != null) {
            y = Math.max(y, w04Var.getY() + w04Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (gl.M(16.0f) * w34Var.b.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
