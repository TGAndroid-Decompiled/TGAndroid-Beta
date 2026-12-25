package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class z10 extends u85 {
    public final RectF B0;
    public final RectF C0;
    Path D0;
    public final c20 E0;

    public z10(c20 c20Var, Context context, int i, z6c z6cVar) {
        super(i, z6cVar, context);
        this.E0 = c20Var;
        this.B0 = new RectF();
        this.C0 = new RectF();
        this.D0 = new Path();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        c20 c20Var = this.E0;
        x10 x10Var = c20Var.U1;
        boolean drawChild = super.drawChild(canvas, view, j);
        FrameLayout frameLayout = this.d;
        if (view == frameLayout) {
            FrameLayout frameLayout2 = x10Var.b;
            w10 w10Var = c20Var.S1;
            RectF rectF = this.B0;
            if (r4d.c(frameLayout2, w10Var, rectF)) {
                RectF rectF2 = this.C0;
                if (!r4d.c(frameLayout, this, rectF2)) {
                    return true;
                }
                float centerX = rectF2.centerX() - cn.M(40.0f);
                float centerY = rectF2.centerY() - cn.M(40.0f);
                if (!rectF.isEmpty()) {
                    canvas.save();
                    canvas.clipPath(this.D0);
                    canvas.scale(0.6f, 0.6f, rectF2.centerX(), rectF2.centerY());
                    float centerX2 = rectF2.centerX() - (x10Var.getWidth() / 2.0f);
                    hd9.m(x10Var.getHeight(), 2.0f, rectF2.centerY(), centerX2, canvas);
                    x10Var.b(x10Var.getWidth() / 2.0f, cn.M(104.0f), x10Var.getWidth(), x10Var.getHeight(), canvas);
                    x10Var.c(x10Var.getWidth() / 2.0f, cn.M(104.0f), x10Var.getWidth(), x10Var.getHeight(), canvas);
                    canvas.restore();
                    canvas.save();
                    canvas.translate(centerX, centerY);
                    canvas.scale(cn.M(80.0f) / rectF.width(), cn.M(80.0f) / rectF.height());
                    x10Var.b.draw(canvas);
                    canvas.restore();
                }
            } else {
                return true;
            }
        }
        return drawChild;
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.D0.rewind();
        RectF rectF = this.B0;
        rectF.set(0.0f, 0.0f, i, i2);
        rectF.inset(cn.M(3.33f), cn.M(4.0f));
        this.D0.addRoundRect(rectF, cn.M(11.0f), cn.M(11.0f), Path.Direction.CW);
    }
}
