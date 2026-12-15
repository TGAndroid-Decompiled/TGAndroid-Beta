package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class wf9 extends jz4 {
    public View a;
    public final t06 b;

    public wf9(t06 t06Var) {
        this.b = t06Var;
    }

    @Override
    public final boolean a() {
        if (((dg9) this.b.b).X0 != null) {
            return true;
        }
        return false;
    }

    public final void b(View view, MotionEvent motionEvent) {
        dg9 dg9Var = (dg9) this.b.b;
        if (view != null) {
            if (dg9Var.U0 != null || dg9Var.V0 != null) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                dg9Var.r1(view, x, y, true);
                int i = dg9Var.N1;
                if (dg9Var.Q1 && i != -1) {
                    try {
                        view.playSoundEffect(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(1);
                    rf9 rf9Var = dg9Var.U0;
                    if (rf9Var != null) {
                        rf9Var.c(i, view);
                    } else {
                        sf9 sf9Var = dg9Var.V0;
                        if (sf9Var != null) {
                            sf9Var.g(x - view.getX(), y - view.getY(), i, view);
                        }
                    }
                }
                vf9 vf9Var = new vf9(this, view, i, x, y);
                dg9Var.R1 = vf9Var;
                bm.g3(vf9Var, ViewConfiguration.getPressedStateDuration());
                ax4 ax4Var = dg9Var.d1;
                if (ax4Var != null) {
                    bm.r(ax4Var);
                    dg9Var.d1 = null;
                    dg9Var.M1 = null;
                    dg9Var.O1 = false;
                    dg9Var.u1(view, motionEvent);
                }
            }
        }
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        sf9 sf9Var;
        dg9 dg9Var = (dg9) this.b.b;
        View view = this.a;
        if (view != null && (sf9Var = dg9Var.V0) != null && sf9Var.z(view)) {
            dg9Var.V0.l(this.a, motionEvent.getX(), motionEvent.getY());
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
        dg9 dg9Var = (dg9) this.b.b;
        View view = dg9Var.M1;
        if (view != null && (i = dg9Var.N1) != -1) {
            tf9 tf9Var = dg9Var.W0;
            if (tf9Var == null) {
                uf9 uf9Var = dg9Var.X0;
                if (uf9Var != null && uf9Var.mo4g(motionEvent.getX() - dg9Var.M1.getX(), motionEvent.getY() - dg9Var.M1.getY(), i, view)) {
                    try {
                        view.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(2);
                    dg9Var.Y0 = true;
                }
            } else if (tf9Var.c(i, view)) {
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
        sf9 sf9Var;
        View view = this.a;
        if (view != null && (sf9Var = ((dg9) this.b.b).V0) != null && sf9Var.z(view)) {
            b(this.a, motionEvent);
            this.a = null;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        dg9 dg9Var = (dg9) this.b.b;
        View view = dg9Var.M1;
        if (view != null) {
            sf9 sf9Var = dg9Var.V0;
            if (sf9Var != null && sf9Var.z(view)) {
                this.a = dg9Var.M1;
                return false;
            }
            b(dg9Var.M1, motionEvent);
        }
        return false;
    }
}
