package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class x10 extends r85 {
    public final RectF B0;
    public final RectF C0;
    Path D0;
    public final a20 E0;

    public x10(a20 a20Var, Context context, int i, krd krdVar) {
        super(i, krdVar, context);
        this.E0 = a20Var;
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
        a20 a20Var = this.E0;
        v10 v10Var = a20Var.U1;
        boolean drawChild = super.drawChild(canvas, view, j);
        FrameLayout frameLayout = this.d;
        if (view == frameLayout) {
            FrameLayout frameLayout2 = v10Var.b;
            u10 u10Var = a20Var.S1;
            RectF rectF = this.B0;
            if (ipe.c(frameLayout2, u10Var, rectF)) {
                RectF rectF2 = this.C0;
                if (!ipe.c(frameLayout, this, rectF2)) {
                    return true;
                }
                float centerX = rectF2.centerX() - an.M(40.0f);
                float centerY = rectF2.centerY() - an.M(40.0f);
                if (!rectF.isEmpty()) {
                    canvas.save();
                    canvas.clipPath(this.D0);
                    canvas.scale(0.6f, 0.6f, rectF2.centerX(), rectF2.centerY());
                    float centerX2 = rectF2.centerX() - (v10Var.getWidth() / 2.0f);
                    de9.m(v10Var.getHeight(), 2.0f, rectF2.centerY(), centerX2, canvas);
                    v10Var.b(v10Var.getWidth() / 2.0f, an.M(104.0f), v10Var.getWidth(), v10Var.getHeight(), canvas);
                    v10Var.c(v10Var.getWidth() / 2.0f, an.M(104.0f), v10Var.getWidth(), v10Var.getHeight(), canvas);
                    canvas.restore();
                    canvas.save();
                    canvas.translate(centerX, centerY);
                    canvas.scale(an.M(80.0f) / rectF.width(), an.M(80.0f) / rectF.height());
                    v10Var.b.draw(canvas);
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
        rectF.inset(an.M(3.33f), an.M(4.0f));
        this.D0.addRoundRect(rectF, an.M(11.0f), an.M(11.0f), Path.Direction.CW);
    }
}
