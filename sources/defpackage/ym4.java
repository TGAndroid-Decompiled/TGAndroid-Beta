package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
public final class ym4 extends View {
    public final RectF a;
    public final qi4 b;
    public long c;
    public final an4 d;

    public ym4(an4 an4Var, Activity activity) {
        super(activity);
        this.d = an4Var;
        this.a = new RectF();
        this.b = new qi4(this, (byte) 5);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        an4 an4Var = this.d;
        ug8 ug8Var = an4Var.b;
        long duration = ug8Var.getDuration();
        if (duration > 0 && brb.k2 != null) {
            float a = owe.a(((float) ug8Var.k()) / ((float) duration), 0.0f, 1.0f);
            float N = hm.N(1.5f);
            RectF rectF = this.a;
            rectF.set(N, N, getWidth() - N, getHeight() - N);
            canvas.drawArc(rectF, -90.0f, a * 360.0f, false, brb.k2);
        }
        qi4 qi4Var = this.b;
        removeCallbacks(qi4Var);
        if (an4Var.N) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.c > 500) {
            this.c = elapsedRealtime;
            an4Var.u();
        }
        if (ug8Var.i()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(qi4Var, 250L);
        }
    }
}
