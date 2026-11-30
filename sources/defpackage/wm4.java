package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
public final class wm4 extends View {
    public final RectF a;
    public final qm4 b;
    public long c;
    public final zm4 d;

    public wm4(zm4 zm4Var, Activity activity) {
        super(activity);
        this.d = zm4Var;
        this.a = new RectF();
        this.b = new qm4(this, (byte) 2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        zm4 zm4Var = this.d;
        th8 th8Var = zm4Var.b;
        long duration = th8Var.getDuration();
        if (duration > 0 && xrb.k2 != null) {
            float a = xxe.a(((float) th8Var.k()) / ((float) duration), 0.0f, 1.0f);
            float O = hl.O(1.5f);
            RectF rectF = this.a;
            rectF.set(O, O, getWidth() - O, getHeight() - O);
            canvas.drawArc(rectF, -90.0f, a * 360.0f, false, xrb.k2);
        }
        qm4 qm4Var = this.b;
        removeCallbacks(qm4Var);
        if (zm4Var.N) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.c > 500) {
            this.c = elapsedRealtime;
            zm4Var.u();
        }
        if (th8Var.i()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(qm4Var, 250L);
        }
    }
}
