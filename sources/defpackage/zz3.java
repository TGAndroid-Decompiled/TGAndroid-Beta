package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class zz3 extends FrameLayout {
    public final x24 a;

    public zz3(x24 x24Var, Context context) {
        super(context);
        this.a = x24Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x24 x24Var = this.a;
        c04 c04Var = x24Var.p0;
        if (view == x24Var.i0) {
            canvas.save();
            canvas.clipRect(0.0f, c04Var.getY() + c04Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }
}
