package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
public final class wo4 extends ry4 {
    public float a;
    public float b;
    public final int c;
    public final ap4 d;

    public wo4(ap4 ap4Var, int i) {
        this.d = ap4Var;
        this.c = i;
    }

    @Override
    public final boolean a() {
        ap4 ap4Var = this.d;
        if (!ap4Var.d && !ap4Var.N && !ap4Var.K && ap4Var.c()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        boolean z;
        int i;
        ap4 ap4Var = this.d;
        omc omcVar = ap4Var.I;
        dl8 dl8Var = ap4Var.b;
        if (ap4Var.b() && ap4Var.c()) {
            if (motionEvent.getX() >= ap4Var.A * 0.5f) {
                z = true;
            } else {
                z = false;
            }
            long duration = dl8Var.getDuration();
            long k = dl8Var.k();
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
                omcVar.c(true);
                omcVar.b(!z);
                long j2 = omcVar.o + 10000;
                omcVar.o = j2;
                omcVar.p = fg6.G((int) (j2 / 1000), "Seconds", new Object[0]);
                dl8Var.f(j);
                omcVar.e(0L);
                ap4Var.L = ((float) j) / ((float) duration);
                yo4 yo4Var = ap4Var.q;
                if (yo4Var != null) {
                    yo4Var.invalidate();
                }
                so4 so4Var = ap4Var.o;
                if (so4Var != null) {
                    so4Var.invalidate();
                }
                if (!ap4Var.x) {
                    ap4Var.x = true;
                    ap4Var.q(true);
                    if (!ap4Var.z) {
                        ap4Var.z = true;
                        ul.f3(ap4Var.V, 2500L);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        ap4 ap4Var = this.d;
        if (ap4Var.x) {
            for (int i = 1; i < ap4Var.k.getChildCount(); i++) {
                View childAt = ap4Var.k.getChildAt(i);
                if (childAt.dispatchTouchEvent(motionEvent)) {
                    ap4Var.w = childAt;
                    return true;
                }
            }
        }
        this.a = ap4Var.E;
        this.b = ap4Var.F;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        float f4;
        boolean z;
        boolean z2;
        ap4 ap4Var = this.d;
        if (ap4Var.d && ap4Var.u && ap4Var.h() > 0.0f && Math.abs(f) > ul.M(800.0f)) {
            if (f < 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if ((ap4Var.A / 2.0f) + ap4Var.E < ul.q.x / 2.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z == z2) {
                ap4Var.o();
                return true;
            }
        }
        if (!ap4Var.u || ap4Var.v) {
            return false;
        }
        jxa jxaVar = ap4Var.G;
        jxaVar.a = f;
        jxaVar.b = ap4Var.E;
        jxaVar.c = true;
        jxaVar.m.i = ap4.p((f / 7.0f) + f3, ap4Var.A);
        ap4Var.G.h();
        jxa jxaVar2 = ap4Var.H;
        jxaVar2.a = f2;
        jxaVar2.b = ap4Var.F;
        jxaVar2.c = true;
        jxaVar2.m.i = ap4.e((f2 / 10.0f) + f4, ap4Var.B);
        ap4Var.H.h();
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ap4 ap4Var = this.d;
        WindowManager.LayoutParams layoutParams = ap4Var.f;
        if (!ap4Var.u && ap4Var.y == null && !ap4Var.v) {
            float abs = Math.abs(f);
            float f3 = this.c;
            if (abs >= f3 || Math.abs(f2) >= f3) {
                ap4Var.u = true;
                ap4Var.G.d();
                ap4Var.H.d();
                ap4Var.R = false;
                ap4Var.b.Y();
                ul.r(ap4Var.T);
            }
        }
        if (ap4Var.u && motionEvent != null) {
            float rawX = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            float rawY = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            ap4Var.F = rawY;
            jxa jxaVar = ap4Var.G;
            if (jxaVar.f) {
                jxaVar.m.i = rawX;
            } else {
                ap4Var.E = rawX;
                layoutParams.x = (int) rawX;
            }
            layoutParams.y = (int) rawY;
            ap4Var.v();
            if (ap4Var.d) {
                ap4Var.j.setAlpha(1.0f - (t1f.a(ap4Var.h() / (ap4Var.A / 2.0f), 0.0f, 1.0f) * 0.5f));
            }
        }
        return true;
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        ap4 ap4Var = this.d;
        to4 to4Var = ap4Var.V;
        if (ap4Var.d) {
            ap4Var.r();
            return true;
        }
        if (ap4Var.y == null) {
            if (ap4Var.z) {
                ul.r(to4Var);
                ap4Var.z = false;
            }
            boolean z = !ap4Var.x;
            ap4Var.x = z;
            ap4Var.q(z);
            if (ap4Var.x) {
                ul.f3(to4Var, 2500L);
                ap4Var.z = true;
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
