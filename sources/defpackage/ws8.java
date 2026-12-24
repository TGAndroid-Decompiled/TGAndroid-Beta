package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class ws8 extends VideoPlayerRewinder {
    public final PhotoViewer a;

    public ws8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override
    public final void onRewindCanceled() {
        su4 su4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.a;
        photoViewer.i1(obtain);
        photoViewer.D1.d(false);
        lv8 lv8Var = photoViewer.Z8;
        if (lv8Var != null && (su4Var = lv8Var.e) != null) {
            su4Var.J.d(false);
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        su4 su4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.D1.c(false);
        boolean z2 = !z;
        photoViewer.D1.b(z2);
        photoViewer.D1.d(true);
        photoViewer.i0.invalidate();
        lv8 lv8Var = photoViewer.Z8;
        if (lv8Var != null && (su4Var = lv8Var.e) != null) {
            t0d t0dVar = su4Var.J;
            t0dVar.c(false);
            t0dVar.b(z2);
            t0dVar.d(true);
            dd ddVar = su4Var.r;
            if (ddVar != null) {
                ddVar.invalidate();
            }
            lu4 lu4Var = su4Var.p;
            if (lu4Var != null) {
                lu4Var.invalidate();
            }
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        su4 su4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.D1.e(Math.abs(j));
        if (z) {
            photoViewer.t3.h(false, f);
            photoViewer.u3.invalidate();
        }
        lv8 lv8Var = photoViewer.Z8;
        if (lv8Var != null && (su4Var = lv8Var.e) != null) {
            su4Var.J.e(0L);
            if (z) {
                su4Var.M = f;
                dd ddVar = su4Var.r;
                if (ddVar != null) {
                    ddVar.invalidate();
                }
                lu4 lu4Var = su4Var.p;
                if (lu4Var != null) {
                    lu4Var.invalidate();
                }
            }
        }
    }
}
