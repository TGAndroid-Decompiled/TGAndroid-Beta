package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class vz extends g05 {
    public final yz A0;
    public final RectF x0;
    public final RectF y0;
    Path z0;

    public vz(yz yzVar, Context context, int i, atb atbVar) {
        super(i, atbVar, context);
        this.A0 = yzVar;
        this.x0 = new RectF();
        this.y0 = new RectF();
        this.z0 = new Path();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yz yzVar = this.A0;
        tz tzVar = yzVar.R1;
        boolean drawChild = super.drawChild(canvas, view, j);
        FrameLayout frameLayout = this.d;
        if (view == frameLayout) {
            FrameLayout frameLayout2 = tzVar.b;
            sz szVar = yzVar.P1;
            RectF rectF = this.x0;
            if (eoc.c(frameLayout2, szVar, rectF)) {
                RectF rectF2 = this.y0;
                if (!eoc.c(frameLayout, this, rectF2)) {
                    return true;
                }
                float centerX = rectF2.centerX() - gl.M(40.0f);
                float centerY = rectF2.centerY() - gl.M(40.0f);
                if (!rectF.isEmpty()) {
                    canvas.save();
                    canvas.clipPath(this.z0);
                    canvas.scale(0.6f, 0.6f, rectF2.centerX(), rectF2.centerY());
                    float centerX2 = rectF2.centerX() - (tzVar.getWidth() / 2.0f);
                    nm9.m(tzVar.getHeight(), 2.0f, rectF2.centerY(), centerX2, canvas);
                    tzVar.b(tzVar.getWidth() / 2.0f, gl.M(104.0f), tzVar.getWidth(), tzVar.getHeight(), canvas);
                    tzVar.c(tzVar.getWidth() / 2.0f, gl.M(104.0f), tzVar.getWidth(), tzVar.getHeight(), canvas);
                    canvas.restore();
                    canvas.save();
                    canvas.translate(centerX, centerY);
                    canvas.scale(gl.M(80.0f) / rectF.width(), gl.M(80.0f) / rectF.height());
                    tzVar.b.draw(canvas);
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
        this.z0.rewind();
        RectF rectF = this.x0;
        rectF.set(0.0f, 0.0f, i, i2);
        rectF.inset(gl.M(3.33f), gl.M(4.0f));
        this.z0.addRoundRect(rectF, gl.M(11.0f), gl.M(11.0f), Path.Direction.CW);
    }
}
