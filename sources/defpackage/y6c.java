package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class y6c extends osa {
    public final wn3 V;
    public final b7c W;

    public y6c(b7c b7cVar, Context context) {
        super(context);
        this.W = b7cVar;
        this.V = new wn3((byte) 8);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int L = hm.L(8.0f) + this.W.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - L, getHeight(), 255, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        ssa.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = hm.P;
        rectF.set((getWidth() - L) - hm.L(24.0f), 0.0f, getWidth() - L, getHeight());
        this.V.r(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
