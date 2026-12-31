package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class yb2 extends OldVideoPlayerRewinder {
    public final byte a;
    public final Object b;

    public yb2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onRewindCanceled() {
        do4 do4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                hc2 hc2Var = (hc2) obj;
                hc2Var.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                hc2Var.Bc.d(false);
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.i1(obtain);
                photoViewer.D1.d(false);
                vj8 vj8Var = photoViewer.d9;
                if (vj8Var != null && (do4Var = vj8Var.e) != null) {
                    do4Var.J.d(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        do4 do4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                hc2 hc2Var = (hc2) obj;
                imf imfVar = hc2Var.Bc;
                imfVar.n = new tm6(this, (byte) 20);
                imfVar.c(false);
                hc2Var.Bc.b(!z);
                hc2Var.Bc.d(true);
                hc2Var.invalidate();
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.D1.c(false);
                boolean z2 = !z;
                photoViewer.D1.b(z2);
                photoViewer.D1.d(true);
                photoViewer.i0.invalidate();
                vj8 vj8Var = photoViewer.d9;
                if (vj8Var != null && (do4Var = vj8Var.e) != null) {
                    imf imfVar2 = do4Var.J;
                    imfVar2.c(false);
                    imfVar2.b(z2);
                    imfVar2.d(true);
                    bd bdVar = do4Var.r;
                    if (bdVar != null) {
                        bdVar.invalidate();
                    }
                    vn4 vn4Var = do4Var.p;
                    if (vn4Var != null) {
                        vn4Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        do4 do4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                hc2 hc2Var = (hc2) obj;
                hc2Var.Bc.e(Math.abs(j));
                if (z) {
                    hc2Var.W5.b0 = f;
                    hc2Var.s4();
                    return;
                }
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.D1.e(Math.abs(j));
                if (z) {
                    photoViewer.t3.h(false, f);
                    photoViewer.u3.invalidate();
                }
                vj8 vj8Var = photoViewer.d9;
                if (vj8Var != null && (do4Var = vj8Var.e) != null) {
                    do4Var.J.e(0L);
                    if (z) {
                        do4Var.M = f;
                        bd bdVar = do4Var.r;
                        if (bdVar != null) {
                            bdVar.invalidate();
                        }
                        vn4 vn4Var = do4Var.p;
                        if (vn4Var != null) {
                            vn4Var.invalidate();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
