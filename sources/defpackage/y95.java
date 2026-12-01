package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class y95 extends TextView {
    public final RectF a;
    public final jc5 b;

    public y95(jc5 jc5Var, Context context) {
        super(context);
        this.b = jc5Var;
        this.a = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.a;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, gl.M(12.0f), gl.M(12.0f), this.b.V2);
        super.onDraw(canvas);
    }
}
