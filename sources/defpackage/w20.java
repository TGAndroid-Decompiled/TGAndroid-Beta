package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class w20 extends FrameLayout {
    public final bf0[] a;
    public boolean b;
    public AnimatorSet c;
    public long d;
    public final g30 e;

    public w20(g30 g30Var, Activity activity) {
        super(activity);
        this.e = g30Var;
        this.a = new bf0[2];
        for (int i = 0; i < 2; i++) {
            this.a[i] = new bf0(activity);
            this.a[i].getImageReceiver().h1 = new eh(this, i, (byte) 1);
            this.a[i].setRoundRadius(pl.M(4.0f));
            if (i == 1) {
                this.a[i].setVisibility(8);
            }
            addView(this.a[i], sye.c(-1.0f, -1));
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        g30 g30Var = this.e;
        if (action == 0) {
            if (this.a[this.b ? 1 : 0].getImageReceiver().B()) {
                g30Var.L0(true, true);
                this.d = SystemClock.elapsedRealtime();
                return true;
            }
        } else if (action != 2 && SystemClock.elapsedRealtime() - this.d >= 400) {
            g30Var.L0(false, true);
        }
        return true;
    }
}
