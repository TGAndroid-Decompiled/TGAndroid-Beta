package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class waa implements GestureDetector.OnGestureListener {
    public final rba a;

    public waa(rba rbaVar) {
        this.a = rbaVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        rba rbaVar = this.a;
        rbaVar.d.abortAnimation();
        ValueAnimator valueAnimator = rbaVar.N;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            rbaVar.N.cancel();
            rbaVar.N = null;
        }
        rbaVar.M = false;
        rbaVar.P.x = false;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        rba rbaVar = this.a;
        rbaVar.d.fling((int) rbaVar.e, 0, (int) (-f), 0, (int) rbaVar.f, (int) rbaVar.h, 0, 0);
        rbaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        rba rbaVar = this.a;
        float f3 = rbaVar.e + f;
        rbaVar.e = f3;
        float f4 = rbaVar.f;
        if (f3 < f4) {
            rbaVar.e = f4;
            f3 = f4;
        }
        float f5 = rbaVar.h;
        if (f3 > f5) {
            rbaVar.e = f5;
        }
        rbaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        rba rbaVar = this.a;
        ArrayList arrayList = rbaVar.H;
        for (int i = 0; i < arrayList.size(); i++) {
            xaa xaaVar = (xaa) arrayList.get(i);
            if (((xaa) arrayList.get(i)).a.Q0.contains(motionEvent.getX(), motionEvent.getY())) {
                int i2 = rbaVar.L;
                int i3 = xaaVar.b;
                if (i2 != i3) {
                    rbaVar.c(i3, true, false);
                } else {
                    rbaVar.O.k(false);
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
