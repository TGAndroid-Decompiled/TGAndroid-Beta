package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class zjb extends tb9 {
    public boolean f3;
    public boolean g3;
    public final ckb h3;

    public zjb(ckb ckbVar, Context context) {
        super(context, null);
        this.h3 = ckbVar;
    }

    @Override
    public final void o0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.f3 == canScrollHorizontally && this.g3 == canScrollHorizontally2) {
            return;
        }
        hdb hdbVar = this.h3.d;
        if (hdbVar != null) {
            hdbVar.invalidate();
        }
        this.f3 = canScrollHorizontally;
        this.g3 = canScrollHorizontally2;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        tx2 previewDelegate;
        vx2 e = vx2.e();
        ckb ckbVar = this.h3;
        zjb zjbVar = ckbVar.e;
        previewDelegate = ckbVar.getPreviewDelegate();
        boolean h = e.h(motionEvent, zjbVar, previewDelegate, this.o2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }
}
