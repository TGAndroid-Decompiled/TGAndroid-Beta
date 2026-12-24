package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class w10 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final c20 c;

    public w10(c20 c20Var, Context context) {
        super(context);
        this.c = c20Var;
        this.a = new RectF();
        this.b = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c20 c20Var = this.c;
        x10 x10Var = c20Var.U1;
        FrameLayout frameLayout = x10Var.b;
        RectF rectF = this.a;
        if (c6d.c(frameLayout, this, rectF)) {
            TextView textView = c20Var.V1;
            RectF rectF2 = this.b;
            if (c6d.c(textView, this, rectF2)) {
                float M = rectF2.right - cn.M(32.0f);
                float centerY = rectF2.centerY() - cn.M(16.0f);
                if (!rectF.isEmpty()) {
                    canvas.save();
                    canvas.translate(M, centerY);
                    canvas.scale(cn.M(32.0f) / rectF.width(), cn.M(32.0f) / rectF.height());
                    x10Var.b.draw(canvas);
                    canvas.restore();
                }
            }
        }
    }
}
