package org.telegram.ui;

import android.app.Activity;
import android.view.MotionEvent;
public final class k extends poe {
    public final mx A0;

    public k(mx mxVar, Activity activity) {
        super(activity);
        this.A0 = mxVar;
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
