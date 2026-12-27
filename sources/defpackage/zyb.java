package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class zyb extends oo9 {
    public boolean i3;
    public boolean j3;
    public final czb k3;

    public zyb(czb czbVar, Context context) {
        super(context, null);
        this.k3 = czbVar;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        f13 previewDelegate;
        h13 e = h13.e();
        czb czbVar = this.k3;
        zyb zybVar = czbVar.e;
        previewDelegate = czbVar.getPreviewDelegate();
        boolean h = e.h(motionEvent, zybVar, previewDelegate, this.r2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }

    @Override
    public final void q0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.i3 == canScrollHorizontally && this.j3 == canScrollHorizontally2) {
            return;
        }
        asb asbVar = this.k3.d;
        if (asbVar != null) {
            asbVar.invalidate();
        }
        this.i3 = canScrollHorizontally;
        this.j3 = canScrollHorizontally2;
    }
}
