package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import java.util.ArrayList;
import org.telegram.messenger.BringAppForegroundService;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.z;
public final class zr8 implements q7, ev8 {
    public final PhotoViewer a;

    public zr8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final boolean A() {
        return this.a.f4.rewinding;
    }

    @Override
    public final void E(Rect rect) {
        ut8 ut8Var;
        PhotoViewer photoViewer = this.a;
        RectF rectF = photoViewer.d9;
        if (photoViewer.e9 && (ut8Var = photoViewer.i0) != null && ut8Var.isAttachedToWindow()) {
            int[] iArr = new int[2];
            photoViewer.i0.getLocationOnScreen(iArr);
            rect.set(Math.round(rectF.left + iArr[0]), Math.round(rectF.top + iArr[1]), Math.round(rectF.right + iArr[0]), Math.round(rectF.bottom + iArr[1]));
            return;
        }
        rect.setEmpty();
    }

    @Override
    public final boolean E0() {
        return true;
    }

    @Override
    public final View F(LaunchActivity launchActivity) {
        return null;
    }

    @Override
    public final boolean F0() {
        if (a() && !this.a.j0.y) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final View J() {
        if (a()) {
            return this.a.j0.getWebView();
        }
        return null;
    }

    @Override
    public final boolean L() {
        z zVar;
        PhotoViewer photoViewer = PhotoViewer.o9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer == photoViewer2 && photoViewer2.e && !photoViewer2.M3 && !photoViewer2.b9 && (zVar = photoViewer2.k0) != null && zVar.getParent() != null) {
            PhotoViewer photoViewer3 = this.a;
            if (!photoViewer3.E3 && photoViewer3.p4 == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void M(iv8 iv8Var) {
        PhotoViewer photoViewer = this.a;
        photoViewer.b9 = true;
        if (photoViewer.H2) {
            rle rleVar = photoViewer.J2;
            if (rleVar != null) {
                rleVar.y0(null);
                photoViewer.J2.z0(null);
                photoViewer.J2.z0(iv8Var);
            }
        } else if (photoViewer.F2 != null) {
            rle rleVar2 = photoViewer.J2;
            if (rleVar2 != null) {
                rleVar2.z0(null);
            }
            an.F2(photoViewer.F2);
            rle rleVar3 = photoViewer.J2;
            if (rleVar3 != null) {
                rleVar3.z0(iv8Var);
            }
        }
        try {
            z zVar = photoViewer.k0;
            if (zVar != null && zVar.getParent() != null) {
                ((WindowManager) photoViewer.H.getSystemService("window")).removeViewImmediate(photoViewer.k0);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final void P() {
        this.a.f4.cancelRewind();
    }

    @Override
    public final int R() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getEmbedWidth();
        }
        xs8 xs8Var = photoViewer.C2;
        if (xs8Var != null && xs8Var.getAspectRatio() > 0.0f) {
            return Math.round(photoViewer.C2.getAspectRatio() * 1000.0f);
        }
        return photoViewer.Y;
    }

    @Override
    public final void S(float f) {
        this.a.f4.setX(f);
    }

    @Override
    public final boolean U() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.v2 && g() && !photoViewer.v4) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean V() {
        return false;
    }

    @Override
    public final zw8 X() {
        rle rleVar;
        if (!a() && (rleVar = this.a.J2) != null) {
            return rleVar.d;
        }
        return null;
    }

    public final boolean a() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.v4 && photoViewer.j0 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final void b() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.j0.e();
            return;
        }
        rle rleVar = photoViewer.J2;
        if (rleVar != null) {
            rleVar.f0();
        }
    }

    @Override
    public final void c(long j) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.j0.i(j);
            return;
        }
        rle rleVar = photoViewer.J2;
        if (rleVar != null) {
            rleVar.o0(j);
        }
    }

    @Override
    public final void d() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.o3 && photoViewer.S3) {
            photoViewer.B1();
        }
    }

    @Override
    public final void e0() {
        this.a.Z8 = null;
        PhotoViewer photoViewer = PhotoViewer.p9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer == photoViewer2) {
            photoViewer2.L();
            MediaController.x().D0();
            return;
        }
        PhotoViewer photoViewer3 = PhotoViewer.o9;
        PhotoViewer photoViewer4 = this.a;
        if (photoViewer3 == photoViewer4) {
            if (photoViewer4.b9) {
                photoViewer4.b9 = false;
                try {
                    z zVar = photoViewer4.k0;
                    if (zVar != null && zVar.getParent() == null) {
                        PhotoViewer photoViewer5 = this.a;
                        ((WindowManager) this.a.H.getSystemService("window")).addView(photoViewer5.k0, photoViewer5.h0);
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
            this.a.B(false, false);
        }
    }

    @Override
    public final void f() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.o3 && photoViewer.S3) {
            an.r(photoViewer.B2);
        }
    }

    @Override
    public final boolean g() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.K;
        }
        rle rleVar = photoViewer.J2;
        if (rleVar != null && rleVar.c0()) {
            return true;
        }
        return false;
    }

    @Override
    public final long getDuration() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getVideoDuration();
        }
        rle rleVar = photoViewer.J2;
        if (rleVar != null) {
            return rleVar.U();
        }
        return 0L;
    }

    @Override
    public final void i() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.j0.f();
            return;
        }
        rle rleVar = photoViewer.J2;
        if (rleVar != null) {
            rleVar.g0();
        }
    }

    @Override
    public final long j() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getCurrentPosition();
        }
        rle rleVar = photoViewer.J2;
        if (rleVar != null) {
            return rleVar.S();
        }
        return 0L;
    }

    @Override
    public final int p() {
        return 0;
    }

    @Override
    public final void p0() {
        View view;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.M3) {
            return;
        }
        if (PhotoViewer.o9 != null) {
            PhotoViewer.o9.B(false, true);
        }
        ht8 ht8Var = photoViewer.j0;
        if (ht8Var != null && ht8Var.f != null) {
            if (a.x) {
                try {
                    ht8Var.getContext().startService(new Intent(a.b, BringAppForegroundService.class));
                } catch (Throwable th) {
                    mk4.g(th, true);
                }
            }
            ht8Var.h.setVisibility(0);
            ViewGroup viewGroup = (ViewGroup) ht8Var.f.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(ht8Var.f);
            }
            ht8Var.addView(ht8Var.f, 0, tzg.e(-1, -1, 51));
            hv8 hv8Var = ht8Var.b.Z8;
            if (hv8Var != null) {
                hv8Var.a(new wo0((byte) 19));
            }
        }
        PhotoViewer.o9 = PhotoViewer.p9;
        PhotoViewer.p9 = null;
        if (photoViewer.j0 == null) {
            photoViewer.O3 = true;
            Bitmap bitmap = photoViewer.F3;
            if (bitmap != null) {
                bitmap.recycle();
                photoViewer.F3 = null;
            }
            photoViewer.I3 = true;
        }
        photoViewer.M3 = false;
        if (photoViewer.H2) {
            view = photoViewer.G2;
        } else {
            view = photoViewer.F2;
        }
        if (photoViewer.j0 == null && view != null) {
            an.F2(view);
            view.setVisibility(4);
            photoViewer.C2.addView(view);
        }
        if (a.x) {
            try {
                photoViewer.H.startService(new Intent(a.b, BringAppForegroundService.class));
            } catch (Throwable th2) {
                mk4.g(th2, true);
            }
        }
        if (photoViewer.j0 == null) {
            if (view != null) {
                photoViewer.E3 = true;
                mn9 v0 = photoViewer.v0(false);
                float f = v0.c / photoViewer.A3.getLayoutParams().width;
                photoViewer.A3.setScaleX(f);
                photoViewer.A3.setScaleY(f);
                photoViewer.A3.setTranslationX(v0.a);
                photoViewer.A3.setTranslationY(v0.b);
                view.setScaleX(f);
                view.setScaleY(f);
                view.setTranslationX(v0.a - photoViewer.C2.getX());
                view.setTranslationY(v0.b - photoViewer.C2.getY());
                tt8 tt8Var = photoViewer.I2;
                if (tt8Var != null) {
                    tt8Var.setScaleX(f);
                    photoViewer.I2.setScaleY(f);
                    photoViewer.I2.setTranslationX(view.getTranslationX());
                    photoViewer.I2.setTranslationY(view.getTranslationY());
                }
                photoViewer.a0 = 0.0f;
                ns8 ns8Var = new ns8(photoViewer, f, (byte) 1);
                view.setOutlineProvider(ns8Var);
                view.setClipToOutline(true);
                photoViewer.A3.setOutlineProvider(ns8Var);
                photoViewer.A3.setClipToOutline(true);
                tt8 tt8Var2 = photoViewer.I2;
                if (tt8Var2 != null) {
                    tt8Var2.setOutlineProvider(ns8Var);
                    photoViewer.I2.setClipToOutline(true);
                }
            }
        } else {
            photoViewer.o6 = 0.0f;
        }
        try {
            photoViewer.e = true;
            photoViewer.f = true;
            ((WindowManager) photoViewer.H.getSystemService("window")).addView(photoViewer.k0, photoViewer.h0);
            Activity activity = photoViewer.H;
            if (activity instanceof LaunchActivity) {
                ((LaunchActivity) activity).d1.add(photoViewer.w1);
            }
            zt8 zt8Var = photoViewer.f5;
            if (zt8Var != null && !zt8Var.s) {
                zt8Var.a.u0(false, false);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
        if (photoViewer.H2) {
            td4 td4Var = photoViewer.J2.d;
            if (td4Var != null) {
                td4Var.v1(null);
            }
            photoViewer.J2.y0(photoViewer.G2);
            photoViewer.G2.setVisibility(4);
            photoViewer.J3 = (byte) 2;
            photoViewer.I3 = false;
            photoViewer.i0.invalidate();
        }
        photoViewer.y3 = 4;
    }

    @Override
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        PhotoViewer photoViewer = this.a;
        photoViewer.b9 = false;
        try {
            z zVar = photoViewer.k0;
            if (zVar != null && zVar.getParent() == null) {
                ((WindowManager) photoViewer.H.getSystemService("window")).addView(photoViewer.k0, photoViewer.h0);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
        boolean z = photoViewer.H2;
        rle rleVar = photoViewer.J2;
        if (z) {
            if (rleVar != null) {
                rleVar.z0(null);
                photoViewer.J2.y0(photoViewer.G2);
            }
            surfaceTexture.release();
            return;
        }
        if (rleVar != null) {
            rleVar.z0(null);
        }
        surfaceTexture.release();
        TextureView textureView = photoViewer.F2;
        if (textureView != null && photoViewer.C2 != null) {
            an.F2(textureView);
            photoViewer.C2.addView(photoViewer.F2, 0, tzg.e(-1, -1, 17));
            rle rleVar2 = photoViewer.J2;
            if (rleVar2 != null) {
                rleVar2.z0(photoViewer.F2);
                if (bitmap != null && !photoViewer.J2.c0() && photoViewer.A3 != null && photoViewer.C2 != null) {
                    Bitmap bitmap2 = photoViewer.F3;
                    if (bitmap2 != null && bitmap2 != bitmap) {
                        bitmap2.recycle();
                    }
                    photoViewer.F3 = bitmap;
                    photoViewer.c9 = true;
                    photoViewer.A3.setScaleX(1.0f);
                    photoViewer.A3.setScaleY(1.0f);
                    photoViewer.A3.setTranslationX(photoViewer.C2.getX());
                    photoViewer.A3.setTranslationY(photoViewer.C2.getY());
                    photoViewer.A3.setImageBitmap(bitmap);
                    photoViewer.A3.setVisibility(0);
                }
            }
        }
    }

    @Override
    public final int q0() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getEmbedHeight();
        }
        xs8 xs8Var = photoViewer.C2;
        if (xs8Var != null && xs8Var.getAspectRatio() > 0.0f) {
            return 1000;
        }
        return photoViewer.Z;
    }

    @Override
    public final g6a s0() {
        return null;
    }

    @Override
    public final boolean t() {
        return false;
    }

    @Override
    public final float t0() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.j0.getBufferedPosition();
        }
        rle rleVar = photoViewer.J2;
        if (rleVar != null && rleVar.U() > 0) {
            return Math.max(photoViewer.a9, ((float) photoViewer.J2.J()) / ((float) photoViewer.J2.U()));
        }
        return photoViewer.a9;
    }

    @Override
    public final void x0(Canvas canvas, int i, int i2) {
        this.a.e4.draw(canvas, i, i2);
    }

    @Override
    public final boolean y() {
        if (a() && this.a.j0.c()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean y0() {
        return false;
    }

    @Override
    public final boolean z(boolean z, float f, dha dhaVar) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.f4.startRewind(photoViewer.j0, z, f, photoViewer.x1, dhaVar);
            return true;
        }
        rle rleVar = photoViewer.J2;
        if (rleVar == null) {
            return false;
        }
        photoViewer.f4.startRewind(rleVar, z, f, photoViewer.x1, dhaVar);
        return true;
    }

    @Override
    public final void G(View view) {
    }

    @Override
    public final void H0(int i) {
    }

    @Override
    public final void I(View view) {
    }

    @Override
    public final void i0(View view) {
    }

    @Override
    public final void m(View view) {
    }

    @Override
    public final void w0(int i, ArrayList arrayList) {
    }
}
