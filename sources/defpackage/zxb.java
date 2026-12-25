package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class zxb extends un9 {
    public boolean i3;
    public boolean j3;
    public final cyb k3;

    public zxb(cyb cybVar, Context context) {
        super(context, null);
        this.k3 = cybVar;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        l13 previewDelegate;
        n13 e = n13.e();
        cyb cybVar = this.k3;
        zxb zxbVar = cybVar.e;
        previewDelegate = cybVar.getPreviewDelegate();
        boolean h = e.h(motionEvent, zxbVar, previewDelegate, this.r2);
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
        irb irbVar = this.k3.d;
        if (irbVar != null) {
            irbVar.invalidate();
        }
        this.i3 = canScrollHorizontally;
        this.j3 = canScrollHorizontally2;
    }
}
