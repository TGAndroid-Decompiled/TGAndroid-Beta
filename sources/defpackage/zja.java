package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class zja implements GestureDetector.OnGestureListener {
    public final vka a;

    public zja(vka vkaVar) {
        this.a = vkaVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        vka vkaVar = this.a;
        vkaVar.d.abortAnimation();
        ValueAnimator valueAnimator = vkaVar.Q;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            vkaVar.Q.cancel();
            vkaVar.Q = null;
        }
        vkaVar.P = false;
        vkaVar.S.x = false;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        vka vkaVar = this.a;
        vkaVar.d.fling((int) vkaVar.e, 0, (int) (-f), 0, (int) vkaVar.f, (int) vkaVar.h, 0, 0);
        vkaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        vka vkaVar = this.a;
        float f3 = vkaVar.e + f;
        vkaVar.e = f3;
        float f4 = vkaVar.f;
        if (f3 < f4) {
            vkaVar.e = f4;
            f3 = f4;
        }
        float f5 = vkaVar.h;
        if (f3 > f5) {
            vkaVar.e = f5;
        }
        vkaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        vka vkaVar = this.a;
        ArrayList arrayList = vkaVar.K;
        for (int i = 0; i < arrayList.size(); i++) {
            aka akaVar = (aka) arrayList.get(i);
            if (((aka) arrayList.get(i)).a.T0.contains(motionEvent.getX(), motionEvent.getY())) {
                int i2 = vkaVar.O;
                int i3 = akaVar.b;
                if (i2 != i3) {
                    vkaVar.c(i3, true, false);
                } else {
                    vkaVar.R.k(false);
                }
            }
        }
        return false;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
