package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class yw8 extends GestureDetector.SimpleOnGestureListener {
    public boolean a;
    public boolean b;
    public final suc c;

    public yw8(suc sucVar) {
        this.c = sucVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        this.a = true;
        return super.onDown(motionEvent);
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float x = motionEvent.getX() - motionEvent2.getX();
        float y = motionEvent.getY() - motionEvent2.getY();
        if (Math.abs(x) > bm.c1(true, 0.4f) && Math.abs(x) / 3.0f > y && this.a && !this.b) {
            this.a = false;
            gu guVar = new gu(this, x, (byte) 3);
            suc sucVar = this.c;
            ValueAnimator valueAnimator = sucVar.V;
            if (valueAnimator != null) {
                this.b = true;
                bm.g3(guVar, (valueAnimator.getDuration() - sucVar.V.getCurrentPlayTime()) + 50);
            } else {
                guVar.run();
            }
        }
        return super.onScroll(motionEvent, motionEvent2, f, f2);
    }
}
