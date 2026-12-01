package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class x7a implements GestureDetector.OnGestureListener {
    public final s8a a;

    public x7a(s8a s8aVar) {
        this.a = s8aVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        s8a s8aVar = this.a;
        s8aVar.d.abortAnimation();
        ValueAnimator valueAnimator = s8aVar.N;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            s8aVar.N.cancel();
            s8aVar.N = null;
        }
        s8aVar.M = false;
        s8aVar.P.x = false;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        s8a s8aVar = this.a;
        s8aVar.d.fling((int) s8aVar.e, 0, (int) (-f), 0, (int) s8aVar.f, (int) s8aVar.h, 0, 0);
        s8aVar.invalidate();
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        s8a s8aVar = this.a;
        float f3 = s8aVar.e + f;
        s8aVar.e = f3;
        float f4 = s8aVar.f;
        if (f3 < f4) {
            s8aVar.e = f4;
            f3 = f4;
        }
        float f5 = s8aVar.h;
        if (f3 > f5) {
            s8aVar.e = f5;
        }
        s8aVar.invalidate();
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        s8a s8aVar = this.a;
        ArrayList arrayList = s8aVar.H;
        for (int i = 0; i < arrayList.size(); i++) {
            y7a y7aVar = (y7a) arrayList.get(i);
            if (((y7a) arrayList.get(i)).a.Q0.contains(motionEvent.getX(), motionEvent.getY())) {
                int i2 = s8aVar.L;
                int i3 = y7aVar.b;
                if (i2 != i3) {
                    s8aVar.c(i3, true, false);
                } else {
                    s8aVar.O.k(false);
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
