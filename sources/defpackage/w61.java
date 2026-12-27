package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
public final class w61 extends FrameLayout {
    public int a;
    public final Rect b;
    public final go c;
    public final a71 d;

    public w61(a71 a71Var, Context context) {
        super(context);
        this.d = a71Var;
        this.a = -1;
        this.b = new Rect();
        this.c = new go(220L, this, d93.h);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float width = getWidth() / 2.0f;
        a71 a71Var = this.d;
        float f = this.c.f(false, a71Var.n.getWidth()) / 2.0f;
        float y = a71Var.n.getY();
        float scaleY = 1.0f - a71Var.n.getScaleY();
        Rect rect = this.b;
        rect.set((int) (width - (a71Var.n.getScaleX() * f)), (int) ((scaleY * a71Var.n.getHeight()) + y), (int) ((a71Var.n.getScaleX() * f) + width), (int) (a71Var.n.getY() + a71Var.n.getHeight()));
        a71Var.r.setBounds(rect);
        a71Var.r.draw(canvas);
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a71 a71Var = this.d;
        a71Var.n.measure(i, i2);
        invalidate();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(this.a, an.M(36.0f) + a71Var.n.getMeasuredHeight()), 1073741824));
        if (this.a < 0) {
            this.a = getMeasuredHeight();
        }
    }
}
