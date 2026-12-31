package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
public final class zn4 extends wx4 {
    public float a;
    public float b;
    public final int c;
    public final do4 d;

    public zn4(do4 do4Var, int i) {
        this.d = do4Var;
        this.c = i;
    }

    @Override
    public final boolean a() {
        do4 do4Var = this.d;
        if (!do4Var.d && !do4Var.O && !do4Var.L && do4Var.c()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        boolean z;
        int i;
        do4 do4Var = this.d;
        imf imfVar = do4Var.J;
        sj8 sj8Var = do4Var.b;
        if (do4Var.b() && do4Var.c()) {
            if (motionEvent.getX() >= do4Var.B * 0.5f) {
                z = true;
            } else {
                z = false;
            }
            long duration = sj8Var.getDuration();
            long k = sj8Var.k();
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
                imfVar.c(true);
                imfVar.b(!z);
                long j2 = imfVar.o + 10000;
                imfVar.o = j2;
                imfVar.p = rf6.G((int) (j2 / 1000), "Seconds", new Object[0]);
                sj8Var.f(j);
                imfVar.e(0L);
                do4Var.M = ((float) j) / ((float) duration);
                bd bdVar = do4Var.r;
                if (bdVar != null) {
                    bdVar.invalidate();
                }
                vn4 vn4Var = do4Var.p;
                if (vn4Var != null) {
                    vn4Var.invalidate();
                }
                if (!do4Var.y) {
                    do4Var.y = true;
                    do4Var.q(true);
                    if (!do4Var.A) {
                        do4Var.A = true;
                        pm.i3(do4Var.W, 2500L);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        do4 do4Var = this.d;
        if (do4Var.y) {
            for (int i = 1; i < do4Var.l.getChildCount(); i++) {
                View childAt = do4Var.l.getChildAt(i);
                if (childAt.dispatchTouchEvent(motionEvent)) {
                    do4Var.x = childAt;
                    return true;
                }
            }
        }
        this.a = do4Var.F;
        this.b = do4Var.G;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        float f4;
        boolean z;
        boolean z2;
        do4 do4Var = this.d;
        if (do4Var.d && do4Var.v && do4Var.h() > 0.0f && Math.abs(f) > pm.M(800.0f)) {
            if (f < 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if ((do4Var.B / 2.0f) + do4Var.F < pm.q.x / 2.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z == z2) {
                do4Var.o();
                return true;
            }
        }
        if (!do4Var.v || do4Var.w) {
            return false;
        }
        ata ataVar = do4Var.H;
        ataVar.a = f;
        ataVar.b = do4Var.F;
        ataVar.c = true;
        ataVar.m.i = do4.p((f / 7.0f) + f3, do4Var.B);
        do4Var.H.h();
        ata ataVar2 = do4Var.I;
        ataVar2.a = f2;
        ataVar2.b = do4Var.G;
        ataVar2.c = true;
        ataVar2.m.i = do4.e((f2 / 10.0f) + f4, do4Var.C);
        do4Var.I.h();
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        do4 do4Var = this.d;
        WindowManager.LayoutParams layoutParams = do4Var.g;
        if (!do4Var.v && do4Var.z == null && !do4Var.w) {
            float abs = Math.abs(f);
            float f3 = this.c;
            if (abs >= f3 || Math.abs(f2) >= f3) {
                do4Var.v = true;
                do4Var.H.d();
                do4Var.I.d();
                do4Var.S = false;
                do4Var.b.U();
                pm.r(do4Var.U);
            }
        }
        if (do4Var.v && motionEvent != null) {
            float rawX = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            float rawY = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            do4Var.G = rawY;
            ata ataVar = do4Var.H;
            if (ataVar.f) {
                ataVar.m.i = rawX;
            } else {
                do4Var.F = rawX;
                layoutParams.x = (int) rawX;
            }
            layoutParams.y = (int) rawY;
            do4Var.v();
            if (do4Var.d) {
                do4Var.k.setAlpha(1.0f - (o3i.a(do4Var.h() / (do4Var.B / 2.0f), 0.0f, 1.0f) * 0.5f));
            }
        }
        return true;
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        do4 do4Var = this.d;
        wn4 wn4Var = do4Var.W;
        if (do4Var.d) {
            do4Var.r();
            return true;
        }
        if (do4Var.z == null) {
            if (do4Var.A) {
                pm.r(wn4Var);
                do4Var.A = false;
            }
            boolean z = !do4Var.y;
            do4Var.y = z;
            do4Var.q(z);
            if (do4Var.y) {
                pm.i3(wn4Var, 2500L);
                do4Var.A = true;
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
