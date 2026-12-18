package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class z00 extends o75 {
    public final RectF B0;
    public final RectF C0;
    Path D0;
    public final c10 E0;

    public z00(c10 c10Var, Context context, int i, f6c f6cVar) {
        super(i, f6cVar, context);
        this.E0 = c10Var;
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
        c10 c10Var = this.E0;
        x00 x00Var = c10Var.U1;
        boolean drawChild = super.drawChild(canvas, view, j);
        FrameLayout frameLayout = this.d;
        if (view == frameLayout) {
            FrameLayout frameLayout2 = x00Var.b;
            w00 w00Var = c10Var.S1;
            RectF rectF = this.B0;
            if (s3d.c(frameLayout2, w00Var, rectF)) {
                RectF rectF2 = this.C0;
                if (!s3d.c(frameLayout, this, rectF2)) {
                    return true;
                }
                float centerX = rectF2.centerX() - cm.M(40.0f);
                float centerY = rectF2.centerY() - cm.M(40.0f);
                if (!rectF.isEmpty()) {
                    canvas.save();
                    canvas.clipPath(this.D0);
                    canvas.scale(0.6f, 0.6f, rectF2.centerX(), rectF2.centerY());
                    float centerX2 = rectF2.centerX() - (x00Var.getWidth() / 2.0f);
                    le9.n(x00Var.getHeight(), 2.0f, rectF2.centerY(), centerX2, canvas);
                    x00Var.b(x00Var.getWidth() / 2.0f, cm.M(104.0f), x00Var.getWidth(), x00Var.getHeight(), canvas);
                    x00Var.c(x00Var.getWidth() / 2.0f, cm.M(104.0f), x00Var.getWidth(), x00Var.getHeight(), canvas);
                    canvas.restore();
                    canvas.save();
                    canvas.translate(centerX, centerY);
                    canvas.scale(cm.M(80.0f) / rectF.width(), cm.M(80.0f) / rectF.height());
                    x00Var.b.draw(canvas);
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
        rectF.inset(cm.M(3.33f), cm.M(4.0f));
        this.D0.addRoundRect(rectF, cm.M(11.0f), cm.M(11.0f), Path.Direction.CW);
    }
}
