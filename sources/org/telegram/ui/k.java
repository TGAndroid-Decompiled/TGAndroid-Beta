package org.telegram.ui;

import android.app.Activity;
import android.view.MotionEvent;
public final class k extends z2d {
    public final ow A0;

    public k(ow owVar, Activity activity) {
        super(activity);
        this.A0 = owVar;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        o oVar = this.A0.H;
        if (motionEvent.getActionMasked() == 0) {
            oVar.j0.requestDisallowInterceptTouchEvent(true);
        } else if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            oVar.j0.requestDisallowInterceptTouchEvent(false);
        }
        oVar.h();
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        o oVar = this.A0.H;
        if (motionEvent.getActionMasked() == 0) {
            oVar.j0.requestDisallowInterceptTouchEvent(true);
        }
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
            return onTouchEvent;
        }
        oVar.j0.requestDisallowInterceptTouchEvent(false);
        return onTouchEvent;
    }
}
