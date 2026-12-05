package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.ui.PhotoViewer;
public final class xh8 implements Runnable {
    public final byte a;
    public final PhotoViewer b;

    public xh8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void run() {
        float f;
        PhotoViewer photoViewer;
        PhotoViewer photoViewer2;
        xi8 xi8Var;
        Bitmap bitmap;
        switch (this.a) {
            case 0:
                PhotoViewer photoViewer3 = this.b;
                if (photoViewer3.l3 && photoViewer3.P3 && !a.x) {
                    s7 s7Var = this.b.p0;
                    if (s7Var == null || !s7Var.y()) {
                        s7 s7Var2 = this.b.q0;
                        if (s7Var2 == null || !s7Var2.y()) {
                            si8 si8Var = this.b.U1;
                            if (si8Var == null || si8Var.getScrollY() == 0) {
                                fj1 fj1Var = this.b.Y0;
                                if (fj1Var == null || fj1Var.getVisibility() != 0) {
                                    PhotoViewer photoViewer4 = PhotoViewer.l9;
                                    PhotoViewer photoViewer5 = this.b;
                                    if (photoViewer4 != photoViewer5) {
                                        photoViewer5.t2(false, true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                PhotoViewer photoViewer6 = this.b;
                if (photoViewer6.G2 != null || ((xi8Var = photoViewer6.g0) != null && xi8Var.y)) {
                    if (photoViewer6.s1) {
                        if (!photoViewer6.Y7.r) {
                            float m0 = ((float) photoViewer6.m0()) / ((float) this.b.z0());
                            PhotoViewer photoViewer7 = this.b;
                            if (!photoViewer7.H8 && (photoViewer7.t4 != 0 || photoViewer7.X7.getVisibility() == 0)) {
                                int i = (m0 > this.b.Y7.getRightProgress() ? 1 : (m0 == this.b.Y7.getRightProgress() ? 0 : -1));
                                vh8 vh8Var = this.b.Y7;
                                if (i >= 0) {
                                    vh8Var.setProgress(vh8Var.getLeftProgress());
                                    this.b.G2.o0((int) (photoViewer2.Y7.getLeftProgress() * ((float) this.b.z0())));
                                    PhotoViewer photoViewer8 = this.b;
                                    photoViewer8.H2 = false;
                                    photoViewer8.n();
                                    PhotoViewer photoViewer9 = this.b;
                                    if (!photoViewer9.r && photoViewer9.d2 != 1 && photoViewer9.t4 == 0 && photoViewer9.n6 <= 0) {
                                        photoViewer9.p1();
                                    } else {
                                        photoViewer9.r1();
                                    }
                                    this.b.f0.invalidate();
                                } else {
                                    vh8Var.setProgress(m0);
                                }
                            } else {
                                PhotoViewer photoViewer10 = this.b;
                                if (photoViewer10.d2 != 1) {
                                    photoViewer10.Y7.setProgress(m0);
                                }
                            }
                            this.b.Q2();
                        }
                    } else {
                        float m02 = ((float) photoViewer6.m0()) / ((float) this.b.z0());
                        if (this.b.g5) {
                            f = 1.0f;
                        } else {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (Math.abs(elapsedRealtime - this.b.S3) >= 500) {
                                PhotoViewer photoViewer11 = this.b;
                                xi8 xi8Var2 = photoViewer11.g0;
                                if (xi8Var2 != null && xi8Var2.y) {
                                    f = xi8Var2.getBufferedPosition();
                                } else if (photoViewer11.Q3) {
                                    ze4 H = ze4.H(photoViewer11.U);
                                    PhotoViewer photoViewer12 = this.b;
                                    float f2 = photoViewer12.a3;
                                    if (f2 == 0.0f) {
                                        f2 = m02;
                                    }
                                    f = H.u(photoViewer12.b5[0], f2);
                                } else {
                                    f = 1.0f;
                                }
                                this.b.S3 = elapsedRealtime;
                            } else {
                                f = -1.0f;
                            }
                        }
                        PhotoViewer photoViewer13 = this.b;
                        if (!photoViewer13.H8 && photoViewer13.X7.getVisibility() == 0) {
                            int i2 = (m02 > this.b.Y7.getRightProgress() ? 1 : (m02 == this.b.Y7.getRightProgress() ? 0 : -1));
                            PhotoViewer photoViewer14 = this.b;
                            if (i2 >= 0) {
                                photoViewer14.H2 = false;
                                photoViewer14.p1();
                                this.b.q3.h(false, 0.0f);
                                this.b.C1((int) (photoViewer.Y7.getLeftProgress() * ((float) this.b.z0())));
                                this.b.f0.invalidate();
                            } else {
                                float leftProgress = m02 - photoViewer14.Y7.getLeftProgress();
                                if (leftProgress < 0.0f) {
                                    leftProgress = 0.0f;
                                }
                                m02 = leftProgress / (this.b.Y7.getRightProgress() - this.b.Y7.getLeftProgress());
                                if (m02 > 1.0f) {
                                    m02 = 1.0f;
                                }
                                this.b.q3.h(false, m02);
                            }
                        } else {
                            PhotoViewer photoViewer15 = this.b;
                            if (photoViewer15.a3 == 0.0f) {
                                cd2 cd2Var = photoViewer15.a4;
                                if (cd2Var.rewindCount == 0 || (!cd2Var.rewindByBackSeek && !photoViewer15.c4.rewindByBackSeek)) {
                                    photoViewer15.q3.h(false, m02);
                                }
                            }
                            if (f != -1.0f) {
                                this.b.q3.f(f);
                                this.b.W8 = f;
                            }
                        }
                        this.b.r3.invalidate();
                        if (this.b.b3 != null && m02 >= 0.0f) {
                            long elapsedRealtime2 = SystemClock.elapsedRealtime();
                            PhotoViewer photoViewer16 = this.b;
                            if (elapsedRealtime2 - photoViewer16.d3 >= 1000) {
                                String str = photoViewer16.b3;
                                photoViewer16.d3 = SystemClock.elapsedRealtime();
                                e97 e97Var = this.b.S4;
                                if (e97Var != null) {
                                    e97Var.l3 = Float.valueOf(m02);
                                }
                                Utilities.e.b(new ks6(str, m02, (byte) 1));
                            }
                        }
                        this.b.Q2();
                    }
                }
                jj8 jj8Var = this.b.F2;
                if (jj8Var != null) {
                    int i3 = jj8.r;
                    jj8Var.a();
                }
                PhotoViewer photoViewer17 = this.b;
                if (photoViewer17.P3) {
                    pl.f3(photoViewer17.h4, 17L);
                    return;
                }
                return;
            default:
                PhotoViewer photoViewer18 = this.b;
                zk8 a = ee3.b().a();
                if (a != null && a != photoViewer18.V8) {
                    a.b();
                    pl.f3(this, 250L);
                    return;
                }
                photoViewer18.L3 = false;
                Bitmap bitmap2 = photoViewer18.C3;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                    photoViewer18.C3 = null;
                }
                photoViewer18.F3 = true;
                try {
                } catch (Throwable th) {
                    Bitmap bitmap3 = photoViewer18.C3;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                        photoViewer18.C3 = null;
                    }
                    ef4.g(th, true);
                }
                if (photoViewer18.E2) {
                    Drawable drawable = photoViewer18.x3.getDrawable();
                    if (drawable instanceof BitmapDrawable) {
                        Bitmap bitmap4 = ((BitmapDrawable) drawable).getBitmap();
                        photoViewer18.C3 = bitmap4;
                        if (bitmap4 != null) {
                            ImageView imageView = photoViewer18.x3;
                            if (imageView != null) {
                                imageView.setVisibility(0);
                                photoViewer18.x3.setImageBitmap(photoViewer18.C3);
                            }
                            bitmap = photoViewer18.C3;
                        }
                    }
                    bitmap = null;
                } else {
                    int width = photoViewer18.C2.getWidth();
                    int height = photoViewer18.C2.getHeight();
                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                    Bitmap a2 = md1.a(width, height);
                    photoViewer18.C3 = a2;
                    photoViewer18.C2.getBitmap(a2);
                    if (photoViewer18.C3 != null) {
                        ImageView imageView2 = photoViewer18.x3;
                        if (imageView2 != null) {
                            imageView2.setVisibility(0);
                            photoViewer18.x3.setImageBitmap(photoViewer18.C3);
                        }
                        bitmap = photoViewer18.C3;
                    }
                    bitmap = null;
                }
                photoViewer18.J3 = true;
                photoViewer18.W();
                photoViewer18.w3 = photoViewer18.V8.i(photoViewer18.E, bitmap, !photoViewer18.K3);
                photoViewer18.K3 = true;
                if (photoViewer18.E2) {
                    ni8 ni8Var = photoViewer18.z2;
                    if (ni8Var != null) {
                        ni8Var.removeView(photoViewer18.C2);
                        photoViewer18.z2.removeView(photoViewer18.D2);
                    }
                    photoViewer18.G2.y0(null);
                    photoViewer18.G2.z0(null);
                    photoViewer18.G2.g0();
                    photoViewer18.G2.z0(photoViewer18.w3);
                    photoViewer18.r(true);
                    photoViewer18.w3.setVisibility(0);
                    return;
                }
                photoViewer18.C3 = null;
                photoViewer18.G2.z0(null);
                ni8 ni8Var2 = photoViewer18.z2;
                if (ni8Var2 != null) {
                    ni8Var2.removeView(photoViewer18.C2);
                    photoViewer18.z2.removeView(photoViewer18.D2);
                }
                photoViewer18.G2.z0(photoViewer18.w3);
                photoViewer18.F3 = false;
                photoViewer18.r(true);
                return;
        }
    }
}
