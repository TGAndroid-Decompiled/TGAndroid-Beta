package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class wq8 extends lr8 {
    public final xq8 O;

    public wq8(xq8 xq8Var, Context context) {
        super(context);
        this.O = xq8Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        yq8 yq8Var = this.O.d;
        TextView textView = this.r;
        if (textView.getVisibility() == 0) {
            RectF rectF = pl.P;
            rectF.set(textView.getLeft(), textView.getTop(), textView.getRight(), textView.getBottom());
            yq8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, yq8Var.n.P);
            canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), yq8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}
