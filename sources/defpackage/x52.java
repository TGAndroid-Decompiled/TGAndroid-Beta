package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;
public final class x52 implements o7, gq5, iq5, vd, xh0 {
    public final i62 a;

    public x52(i62 i62Var) {
        this.a = i62Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, t65 t65Var) {
        MotionEvent motionEvent2;
        i62 i62Var = this.a;
        if (i62Var.b0 != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-i62Var.b0) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = t65Var.a(motionEvent).booleanValue();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return booleanValue;
    }

    @Override
    public final void b() {
        i62 i62Var = this.a;
        i62Var.w0 = false;
        i62Var.y0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        bh9 V;
        int M;
        i62 i62Var = this.a;
        cv cvVar = i62Var.g0;
        i62Var.s0();
        if (i == 1 && !i62Var.c0 && cvVar.getChildCount() > 0 && (childAt = cvVar.getChildAt(0)) != null) {
            View H = cvVar.H(childAt);
            if (H == null) {
                V = null;
            } else {
                V = cvVar.V(H);
            }
            if (V != null && V.b() == 0) {
                if (i62Var.G0 == 0) {
                    M = 0;
                } else {
                    M = bm.M(66.0f);
                }
                int top = childAt.getTop();
                if (top < (-M)) {
                    f15 d = i62Var.V.d();
                    i62Var.a0 = ((oef) a.j()).newCameraUpdateLatLngZoom((hq5) d.b, d.a);
                    cvVar.B0(0, top + M, null);
                }
            }
        }
    }

    @Override
    public final void l(int i) {
        q65 q65Var = this.a.V;
        if (q65Var != null) {
            if (i == 2) {
                q65Var.j(0);
            } else if (i == 3) {
                q65Var.j(1);
            } else if (i == 4) {
                q65Var.j(2);
            }
        }
    }

    @Override
    public final void o(de deVar, int i) {
        this.a.q0();
    }
}
