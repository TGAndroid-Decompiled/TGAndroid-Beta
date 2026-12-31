package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class yq8 extends lr8 {
    public final st R;

    public yq8(st stVar, Context context) {
        super(context);
        this.R = stVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        zq8 zq8Var = (zq8) this.R.e;
        TextView textView = this.r;
        if (textView.getVisibility() == 0) {
            RectF rectF = pm.P;
            rectF.set(textView.getLeft(), textView.getTop(), textView.getRight(), textView.getBottom());
            zq8Var.n.r0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, zq8Var.n.S);
            canvas.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), zq8Var.n.r0.f);
        }
        super.dispatchDraw(canvas);
    }
}
