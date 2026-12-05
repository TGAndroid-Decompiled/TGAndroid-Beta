package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;
public final class x9a implements GestureDetector.OnGestureListener {
    public final taa a;

    public x9a(taa taaVar) {
        this.a = taaVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        taa taaVar = this.a;
        taaVar.d.abortAnimation();
        ValueAnimator valueAnimator = taaVar.N;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            taaVar.N.cancel();
            taaVar.N = null;
        }
        taaVar.M = false;
        taaVar.P.x = false;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        taa taaVar = this.a;
        taaVar.d.fling((int) taaVar.e, 0, (int) (-f), 0, (int) taaVar.f, (int) taaVar.h, 0, 0);
        taaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        taa taaVar = this.a;
        float f3 = taaVar.e + f;
        taaVar.e = f3;
        float f4 = taaVar.f;
        if (f3 < f4) {
            taaVar.e = f4;
            f3 = f4;
        }
        float f5 = taaVar.h;
        if (f3 > f5) {
            taaVar.e = f5;
        }
        taaVar.invalidate();
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        taa taaVar = this.a;
        ArrayList arrayList = taaVar.H;
        for (int i = 0; i < arrayList.size(); i++) {
            y9a y9aVar = (y9a) arrayList.get(i);
            if (((y9a) arrayList.get(i)).a.Q0.contains(motionEvent.getX(), motionEvent.getY())) {
                int i2 = taaVar.L;
                int i3 = y9aVar.b;
                if (i2 != i3) {
                    taaVar.c(i3, true, false);
                } else {
                    taaVar.O.k(false);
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
