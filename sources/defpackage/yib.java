package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
public final class yib extends ly4 {
    public final ajb a;

    public yib(ajb ajbVar) {
        this.a = ajbVar;
    }

    @Override
    public final boolean a() {
        gib gibVar;
        bjb bjbVar = this.a.y0;
        if (bjbVar.g0 == 0 && (gibVar = bjbVar.C0) != null && !bjbVar.T1 && gibVar.isInited() && !bjbVar.Q1 && !bjbVar.P0.y0) {
            u0a u0aVar = bjbVar.E0;
            if ((u0aVar == null || (!u0aVar.y.i && !u0aVar.M)) && !bjbVar.I() && bjbVar.q2 == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        bjb bjbVar = this.a.y0;
        gib gibVar = bjbVar.C0;
        if (gibVar != null && !bjbVar.T1 && !bjbVar.Q1 && gibVar.isInited() && bjbVar.g0 == 0 && bjbVar.P1 != -1) {
            bjbVar.C0.switchCamera();
            bjbVar.P0.d(180.0f);
            kh7.e1().edit().putBoolean("stories_camera", bjbVar.C0.isFrontface()).apply();
            if (bjbVar.q0()) {
                bjbVar.s.c(null);
                return true;
            }
            bjbVar.s.d();
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        gib gibVar = this.a.y0.C0;
        if (gibVar != null) {
            gibVar.O = null;
            gibVar.L = -1L;
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        ajb ajbVar = this.a;
        ajbVar.w0 = 0.0f;
        ajbVar.x0 = 0.0f;
        return false;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        u0a u0aVar;
        gib gibVar;
        xbd xbdVar;
        pib pibVar;
        boolean z;
        boolean z2;
        ajb ajbVar = this.a;
        bjb bjbVar = ajbVar.y0;
        ValueAnimator valueAnimator = bjbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((u0aVar = bjbVar.E0) != null && (u0aVar.y.i || u0aVar.M)) || bjbVar.P0.y0 || (((gibVar = bjbVar.C0) != null && gibVar.s) || ajbVar.u0 || (((xbdVar = bjbVar.W0) != null && (xbdVar.G || xbdVar.H)) || bjbVar.H())))) {
            return false;
        }
        boolean z3 = true;
        ajbVar.s0 = true;
        if (bjbVar.X) {
            if (Math.abs(bjbVar.r.a) >= pl.M(1.0f)) {
                if ((f2 > 0.0f && Math.abs(f2) > 2000.0f && Math.abs(f2) > Math.abs(f)) || bjbVar.L > 0.4f) {
                    bjbVar.p(true);
                } else {
                    bjbVar.c();
                }
            } else if (bjbVar.N0 != null && !bjbVar.M0 && bjbVar.P1 != -1) {
                if (Math.abs(f2) > 200.0f && (!bjbVar.N0.d.canScrollVertically(-1) || !bjbVar.L0)) {
                    if (!bjbVar.R1 && f2 < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    bjbVar.d(z2);
                } else {
                    if (!bjbVar.R1 && bjbVar.N0.getTranslationY() < bjbVar.N0.getPadding()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bjbVar.d(z);
                }
            }
            bjbVar.M0 = false;
            bjbVar.X = false;
            bjbVar.Y = false;
            if (z3 && (pibVar = bjbVar.B0) != null) {
                pibVar.a();
            }
            return z3;
        }
        z3 = false;
        bjbVar.M0 = false;
        bjbVar.X = false;
        bjbVar.Y = false;
        if (z3) {
            pibVar.a();
        }
        return z3;
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r6, android.view.MotionEvent r7, float r8, float r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yib.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        gib gibVar = this.a.y0.C0;
        if (gibVar != null) {
            du3 du3Var = gibVar.O;
            if (du3Var != null) {
                du3Var.run();
                gibVar.O = null;
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        bjb bjbVar = this.a.y0;
        bjbVar.X = false;
        bjbVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!bjbVar.I() || motionEvent.getY() >= bjbVar.N0.h()) {
            return false;
        }
        bjbVar.d(false);
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
