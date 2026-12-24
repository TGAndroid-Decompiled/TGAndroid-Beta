package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.widget.FrameLayout;
public final class wd extends FrameLayout {
    public int a;
    public float b;

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.b > 0.0f && Color.alpha(this.a) > 0) {
            canvas.drawColor(p0c.p1(this.b, this.a));
        }
        super.dispatchDraw(canvas);
    }
}
