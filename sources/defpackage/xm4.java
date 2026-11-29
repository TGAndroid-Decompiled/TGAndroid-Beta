package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
public final class xm4 extends lw4 {
    public float a;
    public float b;
    public final int c;
    public final an4 d;

    public xm4(an4 an4Var, int i) {
        this.d = an4Var;
        this.c = i;
    }

    @Override
    public final boolean a() {
        an4 an4Var = this.d;
        if (!an4Var.d && !an4Var.N && !an4Var.K && an4Var.c()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        boolean z;
        int i;
        an4 an4Var = this.d;
        thc thcVar = an4Var.I;
        ug8 ug8Var = an4Var.b;
        if (an4Var.b() && an4Var.c()) {
            if (motionEvent.getX() >= an4Var.A * 0.5f) {
                z = true;
            } else {
                z = false;
            }
            long duration = ug8Var.getDuration();
            long k = ug8Var.k();
            if (z) {
                i = 10000;
            } else {
                i = -10000;
            }
            long j = i + k;
            if (j > duration) {
                j = duration;
            } else if (j < 0) {
                if (j >= -9000) {
                    j = 0;
                }
                return true;
            }
            if (k != j) {
                thcVar.c(true);
                thcVar.b(!z);
                long j2 = thcVar.o + 10000;
                thcVar.o = j2;
                thcVar.p = nd6.G((int) (j2 / 1000), "Seconds", new Object[0]);
                ug8Var.g(j);
                thcVar.e(0L);
                an4Var.L = ((float) j) / ((float) duration);
                zc zcVar = an4Var.q;
                if (zcVar != null) {
                    zcVar.invalidate();
                }
                tm4 tm4Var = an4Var.o;
                if (tm4Var != null) {
                    tm4Var.invalidate();
                }
                if (!an4Var.x) {
                    an4Var.x = true;
                    an4Var.q(true);
                    if (!an4Var.z) {
                        an4Var.z = true;
                        hm.d3(an4Var.V, 2500L);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        an4 an4Var = this.d;
        if (an4Var.x) {
            for (int i = 1; i < an4Var.k.getChildCount(); i++) {
                View childAt = an4Var.k.getChildAt(i);
                if (childAt.dispatchTouchEvent(motionEvent)) {
                    an4Var.w = childAt;
                    return true;
                }
            }
        }
        this.a = an4Var.E;
        this.b = an4Var.F;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        float f4;
        boolean z;
        boolean z2;
        an4 an4Var = this.d;
        if (an4Var.d && an4Var.u && an4Var.h() > 0.0f && Math.abs(f) > hm.L(800.0f)) {
            if (f < 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if ((an4Var.A / 2.0f) + an4Var.E < hm.q.x / 2.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z == z2) {
                an4Var.o();
                return true;
            }
        }
        if (!an4Var.u || an4Var.v) {
            return false;
        }
        qsa qsaVar = an4Var.G;
        qsaVar.a = f;
        qsaVar.b = an4Var.E;
        qsaVar.c = true;
        qsaVar.m.i = an4.p((f / 7.0f) + f3, an4Var.A);
        an4Var.G.h();
        qsa qsaVar2 = an4Var.H;
        qsaVar2.a = f2;
        qsaVar2.b = an4Var.F;
        qsaVar2.c = true;
        qsaVar2.m.i = an4.e((f2 / 10.0f) + f4, an4Var.B);
        an4Var.H.h();
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        an4 an4Var = this.d;
        WindowManager.LayoutParams layoutParams = an4Var.f;
        if (!an4Var.u && an4Var.y == null && !an4Var.v) {
            float abs = Math.abs(f);
            float f3 = this.c;
            if (abs >= f3 || Math.abs(f2) >= f3) {
                an4Var.u = true;
                an4Var.G.d();
                an4Var.H.d();
                an4Var.R = false;
                an4Var.b.S();
                hm.r(an4Var.T);
            }
        }
        if (an4Var.u && motionEvent != null) {
            float rawX = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            float rawY = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            an4Var.F = rawY;
            qsa qsaVar = an4Var.G;
            if (qsaVar.f) {
                qsaVar.m.i = rawX;
            } else {
                an4Var.E = rawX;
                layoutParams.x = (int) rawX;
            }
            layoutParams.y = (int) rawY;
            an4Var.v();
            if (an4Var.d) {
                an4Var.j.setAlpha(1.0f - (owe.a(an4Var.h() / (an4Var.A / 2.0f), 0.0f, 1.0f) * 0.5f));
            }
        }
        return true;
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        an4 an4Var = this.d;
        um4 um4Var = an4Var.V;
        if (an4Var.d) {
            an4Var.r();
            return true;
        }
        if (an4Var.y == null) {
            if (an4Var.z) {
                hm.r(um4Var);
                an4Var.z = false;
            }
            boolean z = !an4Var.x;
            an4Var.x = z;
            an4Var.q(z);
            if (an4Var.x) {
                hm.d3(um4Var, 2500L);
                an4Var.z = true;
            }
        }
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        if (!a()) {
            onSingleTapConfirmed(motionEvent);
            return true;
        }
        return super.onSingleTapUp(motionEvent);
    }
}
