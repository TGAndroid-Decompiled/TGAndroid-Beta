package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class zu8 extends GestureDetector.SimpleOnGestureListener {
    public boolean a;
    public boolean b;
    public final gsc c;

    public zu8(gsc gscVar) {
        this.c = gscVar;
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
        if (Math.abs(x) > ul.b1(true, 0.4f) && Math.abs(x) / 3.0f > y && this.a && !this.b) {
            this.a = false;
            au auVar = new au(this, x, (byte) 3);
            gsc gscVar = this.c;
            ValueAnimator valueAnimator = gscVar.V;
            if (valueAnimator != null) {
                this.b = true;
                ul.f3(auVar, (valueAnimator.getDuration() - gscVar.V.getCurrentPlayTime()) + 50);
            } else {
                auVar.run();
            }
        }
        return super.onScroll(motionEvent, motionEvent2, f, f2);
    }
}
