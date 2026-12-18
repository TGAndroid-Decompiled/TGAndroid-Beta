package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class w22 extends FrameLayout {
    private final Path a;
    public final re3 b;

    public w22(Context context) {
        super(context);
        this.a = new Path();
        this.b = new re3((byte) 12);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M = cm.M(20.0f);
        RectF rectF = cm.P;
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), getAlpha() * getHeight());
        canvas.clipPath(this.a);
        canvas.saveLayerAlpha(rectF, 255, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), cm.M(6.0f) + getPaddingTop());
        re3 re3Var = this.b;
        re3Var.n(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - getPaddingBottom()) - cm.M(6.0f), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        re3Var.n(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }
}
