package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class x6a implements GestureDetector.OnGestureListener {
    public final s7a a;

    public x6a(s7a s7aVar) {
        this.a = s7aVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        s7a s7aVar = this.a;
        s7aVar.d.abortAnimation();
        ValueAnimator valueAnimator = s7aVar.N;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            s7aVar.N.cancel();
            s7aVar.N = null;
        }
        s7aVar.M = false;
        s7aVar.P.x = false;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        s7a s7aVar = this.a;
        s7aVar.d.fling((int) s7aVar.e, 0, (int) (-f), 0, (int) s7aVar.f, (int) s7aVar.h, 0, 0);
        s7aVar.invalidate();
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        s7a s7aVar = this.a;
        float f3 = s7aVar.e + f;
        s7aVar.e = f3;
        float f4 = s7aVar.f;
        if (f3 < f4) {
            s7aVar.e = f4;
            f3 = f4;
        }
        float f5 = s7aVar.h;
        if (f3 > f5) {
            s7aVar.e = f5;
        }
        s7aVar.invalidate();
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        s7a s7aVar = this.a;
        ArrayList arrayList = s7aVar.H;
        for (int i = 0; i < arrayList.size(); i++) {
            y6a y6aVar = (y6a) arrayList.get(i);
            if (((y6a) arrayList.get(i)).a.Q0.contains(motionEvent.getX(), motionEvent.getY())) {
                int i2 = s7aVar.L;
                int i3 = y6aVar.b;
                if (i2 != i3) {
                    s7aVar.c(i3, true, false);
                } else {
                    s7aVar.O.k(false);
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
