package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
public final class xmc extends h7b {
    public final re3 b0;
    public final anc c0;

    public xmc(anc ancVar, Context context) {
        super(context);
        this.c0 = ancVar;
        this.b0 = new re3((byte) 12);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M = cm.M(8.0f) + this.c0.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), 255, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        l7b.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = cm.P;
        rectF.set((getWidth() - M) - cm.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.b0.n(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
