package org.telegram.ui;

import android.app.Activity;
import android.view.MotionEvent;
import android.webkit.WebView;
public final class g extends WebView {
    public final h a;

    public g(h hVar, Activity activity) {
        super(activity);
        this.a = hVar;
        setFocusable(false);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        h hVar = this.a;
        hVar.s = true;
        pkc pkcVar = hVar.w;
        if (pkcVar != null) {
            if (pkcVar.allow_scrolling) {
                requestDisallowInterceptTouchEvent(true);
            } else {
                hVar.y.j0.requestDisallowInterceptTouchEvent(true);
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
