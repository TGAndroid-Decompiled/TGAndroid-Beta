package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;
public final class w72 implements o7, kw5, mw5, we, jj0 {
    public final h82 a;

    public w72(h82 h82Var) {
        this.a = h82Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, vc5 vc5Var) {
        MotionEvent motionEvent2;
        h82 h82Var = this.a;
        if (h82Var.e0 != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-h82Var.e0) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = vc5Var.a(motionEvent).booleanValue();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return booleanValue;
    }

    @Override
    public final void b() {
        h82 h82Var = this.a;
        h82Var.z0 = false;
        h82Var.y0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        vp9 W;
        int M;
        h82 h82Var = this.a;
        ew ewVar = h82Var.j0;
        h82Var.r0();
        if (i == 1 && !h82Var.f0 && ewVar.getChildCount() > 0 && (childAt = ewVar.getChildAt(0)) != null) {
            View I = ewVar.I(childAt);
            if (I == null) {
                W = null;
            } else {
                W = ewVar.W(I);
            }
            if (W != null && W.b() == 0) {
                if (h82Var.J0 == 0) {
                    M = 0;
                } else {
                    M = cn.M(66.0f);
                }
                int top = childAt.getTop();
                if (top < (-M)) {
                    s65 d = h82Var.b0.d();
                    h82Var.d0 = ((sye) a.j()).newCameraUpdateLatLngZoom((lw5) d.b, d.a);
                    ewVar.C0(0, top + M, null);
                }
            }
        }
    }

    @Override
    public final void h(int i) {
        sc5 sc5Var = this.a.b0;
        if (sc5Var != null) {
            if (i == 2) {
                sc5Var.j(0);
            } else if (i == 3) {
                sc5Var.j(1);
            } else if (i == 4) {
                sc5Var.j(2);
            }
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        this.a.p0();
    }
}
