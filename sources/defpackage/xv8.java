package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class xv8 extends kw8 {
    public final n82 R;

    public xv8(n82 n82Var, Context context) {
        super(context);
        this.R = n82Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        yv8 yv8Var = (yv8) this.R.e;
        TextView textView = this.r;
        if (textView.getVisibility() == 0) {
            RectF rectF = nm.P;
            rectF.set(textView.getLeft(), textView.getTop(), textView.getRight(), textView.getBottom());
            yv8Var.n.r0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, yv8Var.n.S);
            canvas.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), yv8Var.n.r0.f);
        }
        super.dispatchDraw(canvas);
    }
}
