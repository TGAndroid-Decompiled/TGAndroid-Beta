package defpackage;

import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.a;
public final class x52 implements o7, lp5, np5, ud, xh0 {
    public final i62 a;

    public x52(i62 i62Var) {
        this.a = i62Var;
    }

    @Override
    public final boolean a(MotionEvent motionEvent, d65 d65Var) {
        MotionEvent motionEvent2;
        i62 i62Var = this.a;
        if (i62Var.b0 != 0.0f) {
            motionEvent = MotionEvent.obtain(motionEvent);
            motionEvent.offsetLocation(0.0f, (-i62Var.b0) / 2.0f);
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = null;
        }
        boolean booleanValue = d65Var.a(motionEvent).booleanValue();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return booleanValue;
    }

    @Override
    public final void b() {
        i62 i62Var = this.a;
        i62Var.w0 = false;
        i62Var.x0();
    }

    @Override
    public final void c(int i) {
        View childAt;
        zf9 U;
        int M;
        i62 i62Var = this.a;
        bv bvVar = i62Var.g0;
        i62Var.r0();
        if (i == 1 && !i62Var.c0 && bvVar.getChildCount() > 0 && (childAt = bvVar.getChildAt(0)) != null) {
            View G = bvVar.G(childAt);
            if (G == null) {
                U = null;
            } else {
                U = bvVar.U(G);
            }
            if (U != null && U.b() == 0) {
                if (i62Var.G0 == 0) {
                    M = 0;
                } else {
                    M = am.M(66.0f);
                }
                int top = childAt.getTop();
                if (top < (-M)) {
                    p05 d = i62Var.V.d();
                    i62Var.a0 = ((wcf) a.j()).newCameraUpdateLatLngZoom((mp5) d.b, d.a);
                    bvVar.A0(0, top + M, null);
                }
            }
        }
    }

    @Override
    public final void j(int i) {
        a65 a65Var = this.a.V;
        if (a65Var != null) {
            if (i == 2) {
                a65Var.j(0);
            } else if (i == 3) {
                a65Var.j(1);
            } else if (i == 4) {
                a65Var.j(2);
            }
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        this.a.p0();
    }
}
