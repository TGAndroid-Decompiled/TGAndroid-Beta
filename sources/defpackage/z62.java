package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;
public final class z62 implements o7, dv5, fv5, wd, ji0 {
    public final k72 a;

    public z62(k72 k72Var) {
        this.a = k72Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, mb5 mb5Var) {
        MotionEvent motionEvent2;
        k72 k72Var = this.a;
        if (k72Var.e0 != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-k72Var.e0) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = mb5Var.a(motionEvent).booleanValue();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return booleanValue;
    }

    @Override
    public final void b() {
        k72 k72Var = this.a;
        k72Var.z0 = false;
        k72Var.x0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        co9 W;
        int M;
        k72 k72Var = this.a;
        ev evVar = k72Var.j0;
        k72Var.r0();
        if (i == 1 && !k72Var.f0 && evVar.getChildCount() > 0 && (childAt = evVar.getChildAt(0)) != null) {
            View I = evVar.I(childAt);
            if (I == null) {
                W = null;
            } else {
                W = evVar.W(I);
            }
            if (W != null && W.b() == 0) {
                if (k72Var.J0 == 0) {
                    M = 0;
                } else {
                    M = cm.M(66.0f);
                }
                int top = childAt.getTop();
                if (top < (-M)) {
                    l55 d = k72Var.b0.d();
                    k72Var.d0 = ((ewe) a.j()).newCameraUpdateLatLngZoom((ev5) d.b, d.a);
                    evVar.C0(0, top + M, null);
                }
            }
        }
    }

    @Override
    public final void g(int i) {
        jb5 jb5Var = this.a.b0;
        if (jb5Var != null) {
            if (i == 2) {
                jb5Var.j(0);
            } else if (i == 3) {
                jb5Var.j(1);
            } else if (i == 4) {
                jb5Var.j(2);
            }
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        this.a.p0();
    }
}
