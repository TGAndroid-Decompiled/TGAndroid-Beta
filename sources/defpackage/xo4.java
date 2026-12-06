package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
public final class xo4 extends View {
    public final RectF a;
    public final sk4 b;
    public long c;
    public final ap4 d;

    public xo4(ap4 ap4Var, Activity activity) {
        super(activity);
        this.d = ap4Var;
        this.a = new RectF();
        this.b = new sk4(this, (byte) 5);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ap4 ap4Var = this.d;
        dl8 dl8Var = ap4Var.b;
        long duration = dl8Var.getDuration();
        if (duration > 0 && svb.k2 != null) {
            float a = t1f.a(((float) dl8Var.k()) / ((float) duration), 0.0f, 1.0f);
            float O = ul.O(1.5f);
            RectF rectF = this.a;
            rectF.set(O, O, getWidth() - O, getHeight() - O);
            canvas.drawArc(rectF, -90.0f, a * 360.0f, false, svb.k2);
        }
        sk4 sk4Var = this.b;
        removeCallbacks(sk4Var);
        if (ap4Var.N) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.c > 500) {
            this.c = elapsedRealtime;
            ap4Var.u();
        }
        if (dl8Var.g()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(sk4Var, 250L);
        }
    }
}
