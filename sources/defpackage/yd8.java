package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class yd8 extends VideoPlayerRewinder {
    public final PhotoViewer a;

    public yd8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override
    public final void onRewindCanceled() {
        um4 um4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.d9;
        PhotoViewer photoViewer = this.a;
        photoViewer.h1(obtain);
        photoViewer.A1.d(false);
        og8 og8Var = photoViewer.U8;
        if (og8Var != null && (um4Var = og8Var.e) != null) {
            um4Var.I.d(false);
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        um4 um4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.c(false);
        boolean z2 = !z;
        photoViewer.A1.b(z2);
        photoViewer.A1.d(true);
        photoViewer.f0.invalidate();
        og8 og8Var = photoViewer.U8;
        if (og8Var != null && (um4Var = og8Var.e) != null) {
            ihc ihcVar = um4Var.I;
            ihcVar.c(false);
            ihcVar.b(z2);
            ihcVar.d(true);
            sm4 sm4Var = um4Var.q;
            if (sm4Var != null) {
                sm4Var.invalidate();
            }
            mm4 mm4Var = um4Var.o;
            if (mm4Var != null) {
                mm4Var.invalidate();
            }
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        um4 um4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.e(Math.abs(j));
        if (z) {
            photoViewer.q3.h(false, f);
            photoViewer.r3.invalidate();
        }
        og8 og8Var = photoViewer.U8;
        if (og8Var != null && (um4Var = og8Var.e) != null) {
            um4Var.I.e(0L);
            if (z) {
                um4Var.L = f;
                sm4 sm4Var = um4Var.q;
                if (sm4Var != null) {
                    sm4Var.invalidate();
                }
                mm4 mm4Var = um4Var.o;
                if (mm4Var != null) {
                    mm4Var.invalidate();
                }
            }
        }
    }
}
