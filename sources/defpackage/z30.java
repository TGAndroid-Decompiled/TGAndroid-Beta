package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class z30 extends FrameLayout {
    public final cg0[] a;
    public boolean b;
    public AnimatorSet c;
    public long d;
    public final j40 e;

    public z30(j40 j40Var, Activity activity) {
        super(activity);
        this.e = j40Var;
        this.a = new cg0[2];
        for (int i = 0; i < 2; i++) {
            this.a[i] = new cg0(activity);
            this.a[i].getImageReceiver().k1 = new oi(this, i, (byte) 1);
            this.a[i].setRoundRadius(nm.M(4.0f));
            if (i == 1) {
                this.a[i].setVisibility(8);
            }
            addView(this.a[i], nqh.c(-1.0f, -1));
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        j40 j40Var = this.e;
        if (action == 0) {
            if (this.a[this.b ? 1 : 0].getImageReceiver().A()) {
                j40Var.M0(true, true);
                this.d = SystemClock.elapsedRealtime();
                return true;
            }
        } else if (action != 2 && SystemClock.elapsedRealtime() - this.d >= 400) {
            j40Var.M0(false, true);
        }
        return true;
    }
}
