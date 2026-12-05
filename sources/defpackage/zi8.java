package defpackage;

import android.media.MediaExtractor;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.camera.Size;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.PhotoViewer;
public final class zi8 implements Runnable {
    public final String a;
    public final long b;
    public final int c;
    public final PhotoViewer d;

    public zi8(PhotoViewer photoViewer, String str, long j, int i) {
        this.d = photoViewer;
        this.a = str;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        if (this.d.D8 == this) {
            int C = MediaController.C(this.a);
            int[] iArr = new int[11];
            AnimatedFileNative.d(this.a, iArr, this.b);
            boolean z3 = false;
            if (iArr[10] != 0) {
                z = true;
            } else {
                z = false;
            }
            PhotoViewer photoViewer = this.d;
            if (iArr[0] != 0 && (!z || iArr[9] != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            photoViewer.q8 = z2;
            PhotoViewer photoViewer2 = this.d;
            if (C == -1) {
                C = iArr[3];
            }
            photoViewer2.m8 = C;
            photoViewer2.n8 = C;
            if (this.d.q8) {
                PhotoViewer photoViewer3 = this.d;
                int i = iArr[1];
                photoViewer3.i8 = i;
                photoViewer3.k8 = i;
                PhotoViewer photoViewer4 = this.d;
                int i2 = iArr[2];
                photoViewer4.j8 = i2;
                photoViewer4.l8 = i2;
                PhotoViewer photoViewer5 = this.d;
                int max = Math.max(photoViewer5.i8, this.d.j8);
                if (max > 1280) {
                    photoViewer5.f8 = 4;
                } else if (max > 854) {
                    photoViewer5.f8 = 3;
                } else if (max > 640) {
                    photoViewer5.f8 = 2;
                } else {
                    photoViewer5.f8 = 1;
                }
                PhotoViewer photoViewer6 = this.d;
                int i3 = this.c;
                if (i3 == -1) {
                    i3 = photoViewer6.E1();
                }
                photoViewer6.e8 = i3;
                PhotoViewer photoViewer7 = this.d;
                if (photoViewer7.m8 != 0 && photoViewer7.d2 != 1) {
                    Size i4 = photoViewer7.i();
                    if (i4.getWidth() == photoViewer7.i8 && i4.getHeight() == photoViewer7.j8) {
                        MediaController.s(i4.getWidth(), i4.getHeight(), photoViewer7.n8, false);
                    } else {
                        MediaController.s(i4.getWidth(), i4.getHeight(), MediaController.T(photoViewer7.j8, photoViewer7.i8, photoViewer7.n8, i4.getHeight(), i4.getWidth()), false);
                    }
                }
                PhotoViewer photoViewer8 = this.d;
                String str = this.a;
                MediaExtractor mediaExtractor = new MediaExtractor();
                try {
                    try {
                        mediaExtractor.setDataSource(str);
                        int t = MediaController.t(mediaExtractor, false);
                        if (t >= 0) {
                            if (mediaExtractor.getTrackFormat(t).getString("mime").equals("video/avc")) {
                                z3 = true;
                            }
                        }
                    } catch (Exception e) {
                        ef4.g(e, true);
                    }
                    mediaExtractor.release();
                    photoViewer8.r8 = z3;
                } catch (Throwable th) {
                    mediaExtractor.release();
                    throw th;
                }
            }
            if (this.d.D8 != this) {
                return;
            }
            pl.e3(new bc8(this, this, iArr, (byte) 7));
        }
    }
}
