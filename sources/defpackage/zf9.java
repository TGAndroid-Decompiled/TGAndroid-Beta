package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class zf9 extends mz4 {
    public View a;
    public final w06 b;

    public zf9(w06 w06Var) {
        this.b = w06Var;
    }

    @Override
    public final boolean a() {
        if (((gg9) this.b.b).X0 != null) {
            return true;
        }
        return false;
    }

    public final void b(View view, MotionEvent motionEvent) {
        gg9 gg9Var = (gg9) this.b.b;
        if (view != null) {
            if (gg9Var.U0 != null || gg9Var.V0 != null) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                gg9Var.r1(view, x, y, true);
                int i = gg9Var.N1;
                if (gg9Var.Q1 && i != -1) {
                    try {
                        view.playSoundEffect(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(1);
                    uf9 uf9Var = gg9Var.U0;
                    if (uf9Var != null) {
                        uf9Var.c(i, view);
                    } else {
                        vf9 vf9Var = gg9Var.V0;
                        if (vf9Var != null) {
                            vf9Var.g(x - view.getX(), y - view.getY(), i, view);
                        }
                    }
                }
                yf9 yf9Var = new yf9(this, view, i, x, y);
                gg9Var.R1 = yf9Var;
                bm.g3(yf9Var, ViewConfiguration.getPressedStateDuration());
                dx4 dx4Var = gg9Var.d1;
                if (dx4Var != null) {
                    bm.r(dx4Var);
                    gg9Var.d1 = null;
                    gg9Var.M1 = null;
                    gg9Var.O1 = false;
                    gg9Var.u1(view, motionEvent);
                }
            }
        }
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        vf9 vf9Var;
        gg9 gg9Var = (gg9) this.b.b;
        View view = this.a;
        if (view != null && (vf9Var = gg9Var.V0) != null && vf9Var.z(view)) {
            gg9Var.V0.l(this.a, motionEvent.getX(), motionEvent.getY());
            this.a = null;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        int i;
        gg9 gg9Var = (gg9) this.b.b;
        View view = gg9Var.M1;
        if (view != null && (i = gg9Var.N1) != -1) {
            wf9 wf9Var = gg9Var.W0;
            if (wf9Var == null) {
                xf9 xf9Var = gg9Var.X0;
                if (xf9Var != null && xf9Var.mo0g(motionEvent.getX() - gg9Var.M1.getX(), motionEvent.getY() - gg9Var.M1.getY(), i, view)) {
                    try {
                        view.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(2);
                    gg9Var.Y0 = true;
                }
            } else if (wf9Var.c(i, view)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused2) {
                }
                view.sendAccessibilityEvent(2);
            }
        }
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        vf9 vf9Var;
        View view = this.a;
        if (view != null && (vf9Var = ((gg9) this.b.b).V0) != null && vf9Var.z(view)) {
            b(this.a, motionEvent);
            this.a = null;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        gg9 gg9Var = (gg9) this.b.b;
        View view = gg9Var.M1;
        if (view != null) {
            vf9 vf9Var = gg9Var.V0;
            if (vf9Var != null && vf9Var.z(view)) {
                this.a = gg9Var.M1;
                return false;
            }
            b(gg9Var.M1, motionEvent);
        }
        return false;
    }
}
