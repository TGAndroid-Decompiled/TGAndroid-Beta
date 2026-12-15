package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class xf9 extends kz4 {
    public View a;
    public final u06 b;

    public xf9(u06 u06Var) {
        this.b = u06Var;
    }

    @Override
    public final boolean a() {
        if (((eg9) this.b.b).X0 != null) {
            return true;
        }
        return false;
    }

    public final void b(View view, MotionEvent motionEvent) {
        eg9 eg9Var = (eg9) this.b.b;
        if (view != null) {
            if (eg9Var.U0 != null || eg9Var.V0 != null) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                eg9Var.r1(view, x, y, true);
                int i = eg9Var.N1;
                if (eg9Var.Q1 && i != -1) {
                    try {
                        view.playSoundEffect(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(1);
                    sf9 sf9Var = eg9Var.U0;
                    if (sf9Var != null) {
                        sf9Var.c(i, view);
                    } else {
                        tf9 tf9Var = eg9Var.V0;
                        if (tf9Var != null) {
                            tf9Var.g(x - view.getX(), y - view.getY(), i, view);
                        }
                    }
                }
                wf9 wf9Var = new wf9(this, view, i, x, y);
                eg9Var.R1 = wf9Var;
                bm.g3(wf9Var, ViewConfiguration.getPressedStateDuration());
                bx4 bx4Var = eg9Var.d1;
                if (bx4Var != null) {
                    bm.r(bx4Var);
                    eg9Var.d1 = null;
                    eg9Var.M1 = null;
                    eg9Var.O1 = false;
                    eg9Var.u1(view, motionEvent);
                }
            }
        }
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        tf9 tf9Var;
        eg9 eg9Var = (eg9) this.b.b;
        View view = this.a;
        if (view != null && (tf9Var = eg9Var.V0) != null && tf9Var.z(view)) {
            eg9Var.V0.l(this.a, motionEvent.getX(), motionEvent.getY());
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
        eg9 eg9Var = (eg9) this.b.b;
        View view = eg9Var.M1;
        if (view != null && (i = eg9Var.N1) != -1) {
            uf9 uf9Var = eg9Var.W0;
            if (uf9Var == null) {
                vf9 vf9Var = eg9Var.X0;
                if (vf9Var != null && vf9Var.mo5g(motionEvent.getX() - eg9Var.M1.getX(), motionEvent.getY() - eg9Var.M1.getY(), i, view)) {
                    try {
                        view.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(2);
                    eg9Var.Y0 = true;
                }
            } else if (uf9Var.c(i, view)) {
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
        tf9 tf9Var;
        View view = this.a;
        if (view != null && (tf9Var = ((eg9) this.b.b).V0) != null && tf9Var.z(view)) {
            b(this.a, motionEvent);
            this.a = null;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        eg9 eg9Var = (eg9) this.b.b;
        View view = eg9Var.M1;
        if (view != null) {
            tf9 tf9Var = eg9Var.V0;
            if (tf9Var != null && tf9Var.z(view)) {
                this.a = eg9Var.M1;
                return false;
            }
            b(eg9Var.M1, motionEvent);
        }
        return false;
    }
}
