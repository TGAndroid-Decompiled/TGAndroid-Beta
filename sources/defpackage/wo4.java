package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
public final class wo4 extends View {
    public final RectF a;
    public final qk4 b;
    public long c;
    public final zo4 d;

    public wo4(zo4 zo4Var, Activity activity) {
        super(activity);
        this.d = zo4Var;
        this.a = new RectF();
        this.b = new qk4(this, (byte) 5);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        zo4 zo4Var = this.d;
        wk8 wk8Var = zo4Var.b;
        long duration = wk8Var.getDuration();
        if (duration > 0 && lvb.k2 != null) {
            float a = p1f.a(((float) wk8Var.k()) / ((float) duration), 0.0f, 1.0f);
            float O = pl.O(1.5f);
            RectF rectF = this.a;
            rectF.set(O, O, getWidth() - O, getHeight() - O);
            canvas.drawArc(rectF, -90.0f, a * 360.0f, false, lvb.k2);
        }
        qk4 qk4Var = this.b;
        removeCallbacks(qk4Var);
        if (zo4Var.N) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.c > 500) {
            this.c = elapsedRealtime;
            zo4Var.u();
        }
        if (wk8Var.g()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(qk4Var, 250L);
        }
    }
}
