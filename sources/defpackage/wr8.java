package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class wr8 extends VideoPlayerRewinder {
    public final PhotoViewer a;

    public wr8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override
    public final void onRewindCanceled() {
        qu4 qu4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.a;
        photoViewer.i1(obtain);
        photoViewer.D1.d(false);
        lu8 lu8Var = photoViewer.Z8;
        if (lu8Var != null && (qu4Var = lu8Var.e) != null) {
            qu4Var.J.d(false);
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        qu4 qu4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.D1.c(false);
        boolean z2 = !z;
        photoViewer.D1.b(z2);
        photoViewer.D1.d(true);
        photoViewer.i0.invalidate();
        lu8 lu8Var = photoViewer.Z8;
        if (lu8Var != null && (qu4Var = lu8Var.e) != null) {
            hzc hzcVar = qu4Var.J;
            hzcVar.c(false);
            hzcVar.b(z2);
            hzcVar.d(true);
            dd ddVar = qu4Var.r;
            if (ddVar != null) {
                ddVar.invalidate();
            }
            ju4 ju4Var = qu4Var.p;
            if (ju4Var != null) {
                ju4Var.invalidate();
            }
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        qu4 qu4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.D1.e(Math.abs(j));
        if (z) {
            photoViewer.t3.h(false, f);
            photoViewer.u3.invalidate();
        }
        lu8 lu8Var = photoViewer.Z8;
        if (lu8Var != null && (qu4Var = lu8Var.e) != null) {
            qu4Var.J.e(0L);
            if (z) {
                qu4Var.M = f;
                dd ddVar = qu4Var.r;
                if (ddVar != null) {
                    ddVar.invalidate();
                }
                ju4 ju4Var = qu4Var.p;
                if (ju4Var != null) {
                    ju4Var.invalidate();
                }
            }
        }
    }
}
