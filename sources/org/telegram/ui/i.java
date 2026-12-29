package org.telegram.ui;

import android.app.Activity;
import android.view.MotionEvent;
public final class i extends ajf {
    public final yw A0;

    public i(yw ywVar, Activity activity) {
        super(activity);
        this.A0 = ywVar;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        l lVar = this.A0.H;
        if (motionEvent.getActionMasked() == 0) {
            lVar.j0.requestDisallowInterceptTouchEvent(true);
        } else if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            lVar.j0.requestDisallowInterceptTouchEvent(false);
        }
        lVar.h();
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        l lVar = this.A0.H;
        if (motionEvent.getActionMasked() == 0) {
            lVar.j0.requestDisallowInterceptTouchEvent(true);
        }
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
            return onTouchEvent;
        }
        lVar.j0.requestDisallowInterceptTouchEvent(false);
        return onTouchEvent;
    }
}
