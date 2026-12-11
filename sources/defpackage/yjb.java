package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
public final class yjb extends ty4 {
    public final akb a;

    public yjb(akb akbVar) {
        this.a = akbVar;
    }

    @Override
    public final boolean a() {
        gjb gjbVar;
        bkb bkbVar = this.a.e0;
        if (bkbVar.g0 == 0 && (gjbVar = bkbVar.C0) != null && !bkbVar.T1 && gjbVar.isInited() && !bkbVar.Q1 && !bkbVar.P0.y0) {
            r1a r1aVar = bkbVar.E0;
            if ((r1aVar == null || (!r1aVar.y.i && !r1aVar.M)) && !bkbVar.I() && bkbVar.q2 == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        bkb bkbVar = this.a.e0;
        gjb gjbVar = bkbVar.C0;
        if (gjbVar != null && !bkbVar.T1 && !bkbVar.Q1 && gjbVar.isInited() && bkbVar.g0 == 0 && bkbVar.P1 != -1) {
            bkbVar.C0.switchCamera();
            bkbVar.P0.d(180.0f);
            li7.e1().edit().putBoolean("stories_camera", bkbVar.C0.isFrontface()).apply();
            if (bkbVar.q0()) {
                bkbVar.s.c(null);
                return true;
            }
            bkbVar.s.d();
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        gjb gjbVar = this.a.e0.C0;
        if (gjbVar != null) {
            gjbVar.O = null;
            gjbVar.L = -1L;
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        akb akbVar = this.a;
        akbVar.c0 = 0.0f;
        akbVar.d0 = 0.0f;
        return false;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        r1a r1aVar;
        gjb gjbVar;
        ocd ocdVar;
        pjb pjbVar;
        boolean z;
        boolean z2;
        akb akbVar = this.a;
        bkb bkbVar = akbVar.e0;
        ValueAnimator valueAnimator = bkbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((r1aVar = bkbVar.E0) != null && (r1aVar.y.i || r1aVar.M)) || bkbVar.P0.y0 || (((gjbVar = bkbVar.C0) != null && gjbVar.s) || akbVar.a0 || (((ocdVar = bkbVar.W0) != null && (ocdVar.G || ocdVar.H)) || bkbVar.H())))) {
            return false;
        }
        boolean z3 = true;
        akbVar.V = true;
        if (bkbVar.X) {
            if (Math.abs(bkbVar.r.a) >= am.M(1.0f)) {
                if ((f2 > 0.0f && Math.abs(f2) > 2000.0f && Math.abs(f2) > Math.abs(f)) || bkbVar.L > 0.4f) {
                    bkbVar.p(true);
                } else {
                    bkbVar.c();
                }
            } else if (bkbVar.N0 != null && !bkbVar.M0 && bkbVar.P1 != -1) {
                if (Math.abs(f2) > 200.0f && (!bkbVar.N0.d.canScrollVertically(-1) || !bkbVar.L0)) {
                    if (!bkbVar.R1 && f2 < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    bkbVar.d(z2);
                } else {
                    if (!bkbVar.R1 && bkbVar.N0.getTranslationY() < bkbVar.N0.getPadding()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bkbVar.d(z);
                }
            }
            bkbVar.M0 = false;
            bkbVar.X = false;
            bkbVar.Y = false;
            if (z3 && (pjbVar = bkbVar.B0) != null) {
                pjbVar.a();
            }
            return z3;
        }
        z3 = false;
        bkbVar.M0 = false;
        bkbVar.X = false;
        bkbVar.Y = false;
        if (z3) {
            pjbVar.a();
        }
        return z3;
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r6, android.view.MotionEvent r7, float r8, float r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yjb.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        gjb gjbVar = this.a.e0.C0;
        if (gjbVar != null) {
            ju3 ju3Var = gjbVar.O;
            if (ju3Var != null) {
                ju3Var.run();
                gjbVar.O = null;
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        bkb bkbVar = this.a.e0;
        bkbVar.X = false;
        bkbVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!bkbVar.I() || motionEvent.getY() >= bkbVar.N0.h()) {
            return false;
        }
        bkbVar.d(false);
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
