package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
public final class wlb extends mz4 {
    public final ylb a;

    public wlb(ylb ylbVar) {
        this.a = ylbVar;
    }

    @Override
    public final boolean a() {
        elb elbVar;
        zlb zlbVar = this.a.f0;
        if (zlbVar.g0 == 0 && (elbVar = zlbVar.C0) != null && !zlbVar.T1 && elbVar.isInited() && !zlbVar.Q1 && !zlbVar.P0.y0) {
            d3a d3aVar = zlbVar.E0;
            if ((d3aVar == null || (!d3aVar.y.i && !d3aVar.M)) && !zlbVar.I() && zlbVar.q2 == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        zlb zlbVar = this.a.f0;
        elb elbVar = zlbVar.C0;
        if (elbVar != null && !zlbVar.T1 && !zlbVar.Q1 && elbVar.isInited() && zlbVar.g0 == 0 && zlbVar.P1 != -1) {
            zlbVar.C0.switchCamera();
            zlbVar.P0.d(180.0f);
            oj7.e1().edit().putBoolean("stories_camera", zlbVar.C0.isFrontface()).apply();
            if (zlbVar.q0()) {
                zlbVar.s.c(null);
                return true;
            }
            zlbVar.s.d();
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        elb elbVar = this.a.f0.C0;
        if (elbVar != null) {
            elbVar.O = null;
            elbVar.L = -1L;
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        ylb ylbVar = this.a;
        ylbVar.d0 = 0.0f;
        ylbVar.e0 = 0.0f;
        return false;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        d3a d3aVar;
        elb elbVar;
        ued uedVar;
        nlb nlbVar;
        boolean z;
        boolean z2;
        ylb ylbVar = this.a;
        zlb zlbVar = ylbVar.f0;
        ValueAnimator valueAnimator = zlbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((d3aVar = zlbVar.E0) != null && (d3aVar.y.i || d3aVar.M)) || zlbVar.P0.y0 || (((elbVar = zlbVar.C0) != null && elbVar.s) || ylbVar.b0 || (((uedVar = zlbVar.W0) != null && (uedVar.G || uedVar.H)) || zlbVar.H())))) {
            return false;
        }
        boolean z3 = true;
        ylbVar.W = true;
        if (zlbVar.X) {
            if (Math.abs(zlbVar.r.a) >= bm.M(1.0f)) {
                if ((f2 > 0.0f && Math.abs(f2) > 2000.0f && Math.abs(f2) > Math.abs(f)) || zlbVar.L > 0.4f) {
                    zlbVar.p(true);
                } else {
                    zlbVar.c();
                }
            } else if (zlbVar.N0 != null && !zlbVar.M0 && zlbVar.P1 != -1) {
                if (Math.abs(f2) > 200.0f && (!zlbVar.N0.d.canScrollVertically(-1) || !zlbVar.L0)) {
                    if (!zlbVar.R1 && f2 < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zlbVar.d(z2);
                } else {
                    if (!zlbVar.R1 && zlbVar.N0.getTranslationY() < zlbVar.N0.getPadding()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zlbVar.d(z);
                }
            }
            zlbVar.M0 = false;
            zlbVar.X = false;
            zlbVar.Y = false;
            if (z3 && (nlbVar = zlbVar.B0) != null) {
                nlbVar.a();
            }
            return z3;
        }
        z3 = false;
        zlbVar.M0 = false;
        zlbVar.X = false;
        zlbVar.Y = false;
        if (z3) {
            nlbVar.a();
        }
        return z3;
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r6, android.view.MotionEvent r7, float r8, float r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wlb.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        elb elbVar = this.a.f0.C0;
        if (elbVar != null) {
            av3 av3Var = elbVar.O;
            if (av3Var != null) {
                av3Var.run();
                elbVar.O = null;
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        zlb zlbVar = this.a.f0;
        zlbVar.X = false;
        zlbVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!zlbVar.I() || motionEvent.getY() >= zlbVar.N0.h()) {
            return false;
        }
        zlbVar.d(false);
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
