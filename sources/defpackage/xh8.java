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
public final class xh8 implements q7, dl8 {
    public final PhotoViewer a;

    public xh8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void E0(Canvas canvas, int i, int i2) {
        this.a.b4.draw(canvas, i, i2);
    }

    @Override
    public final boolean H0() {
        return true;
    }

    @Override
    public final boolean I() {
        if (a() && this.a.g0.c()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean J(boolean z, float f, f6a f6aVar) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.c4.startRewind(photoViewer.g0, z, f, photoViewer.u1, f6aVar);
            return true;
        }
        inc incVar = photoViewer.G2;
        if (incVar == null) {
            return false;
        }
        photoViewer.c4.startRewind(incVar, z, f, photoViewer.u1, f6aVar);
        return true;
    }

    @Override
    public final boolean K() {
        return this.a.c4.rewinding;
    }

    @Override
    public final boolean K0() {
        if (a() && !this.a.g0.y) {
            return false;
        }
        return true;
    }

    @Override
    public final void N(Rect rect) {
        sj8 sj8Var;
        PhotoViewer photoViewer = this.a;
        RectF rectF = photoViewer.Z8;
        if (photoViewer.a9 && (sj8Var = photoViewer.f0) != null && sj8Var.isAttachedToWindow()) {
            int[] iArr = new int[2];
            photoViewer.f0.getLocationOnScreen(iArr);
            rect.set(Math.round(rectF.left + iArr[0]), Math.round(rectF.top + iArr[1]), Math.round(rectF.right + iArr[0]), Math.round(rectF.bottom + iArr[1]));
            return;
        }
        rect.setEmpty();
    }

    @Override
    public final View O(LaunchActivity launchActivity) {
        return null;
    }

    @Override
    public final void Q() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.l3 && photoViewer.P3) {
            ul.r(photoViewer.y2);
        }
    }

    @Override
    public final View T() {
        if (a()) {
            return this.a.g0.getWebView();
        }
        return null;
    }

    @Override
    public final boolean U() {
        z zVar;
        PhotoViewer photoViewer = PhotoViewer.k9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer == photoViewer2 && photoViewer2.e && !photoViewer2.J3 && !photoViewer2.X8 && (zVar = photoViewer2.h0) != null && zVar.getParent() != null) {
            PhotoViewer photoViewer3 = this.a;
            if (!photoViewer3.B3 && photoViewer3.m4 == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void V(hl8 hl8Var) {
        PhotoViewer photoViewer = this.a;
        photoViewer.X8 = true;
        if (photoViewer.E2) {
            inc incVar = photoViewer.G2;
            if (incVar != null) {
                incVar.y0(null);
                photoViewer.G2.z0(null);
                photoViewer.G2.z0(hl8Var);
            }
        } else if (photoViewer.C2 != null) {
            inc incVar2 = photoViewer.G2;
            if (incVar2 != null) {
                incVar2.z0(null);
            }
            ul.D2(photoViewer.C2);
            inc incVar3 = photoViewer.G2;
            if (incVar3 != null) {
                incVar3.z0(hl8Var);
            }
        }
        try {
            z zVar = photoViewer.h0;
            if (zVar != null && zVar.getParent() != null) {
                ((WindowManager) photoViewer.E.getSystemService("window")).removeViewImmediate(photoViewer.h0);
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final int W() {
        return 0;
    }

    @Override
    public final void Y() {
        this.a.c4.cancelRewind();
    }

    @Override
    public final int Z() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getEmbedWidth();
        }
        vi8 vi8Var = photoViewer.z2;
        if (vi8Var != null && vi8Var.getAspectRatio() > 0.0f) {
            return Math.round(photoViewer.z2.getAspectRatio() * 1000.0f);
        }
        return photoViewer.V;
    }

    public final boolean a() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.s4 && photoViewer.g0 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void a0(float f) {
        this.a.c4.setX(f);
    }

    @Override
    public final void b() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.g0.e();
            return;
        }
        inc incVar = photoViewer.G2;
        if (incVar != null) {
            incVar.f0();
        }
    }

    @Override
    public final boolean d0() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.s2 && g() && !photoViewer.s4) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e0() {
        return false;
    }

    @Override
    public final void f(long j) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.g0.i(j);
            return;
        }
        inc incVar = photoViewer.G2;
        if (incVar != null) {
            incVar.o0(j);
        }
    }

    @Override
    public final boolean g() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.H;
        }
        inc incVar = photoViewer.G2;
        if (incVar != null && incVar.c0()) {
            return true;
        }
        return false;
    }

    @Override
    public final long getDuration() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getVideoDuration();
        }
        inc incVar = photoViewer.G2;
        if (incVar != null) {
            return incVar.U();
        }
        return 0L;
    }

    @Override
    public final void i() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.g0.f();
            return;
        }
        inc incVar = photoViewer.G2;
        if (incVar != null) {
            incVar.g0();
        }
    }

    @Override
    public final xm8 i0() {
        inc incVar;
        if (!a() && (incVar = this.a.G2) != null) {
            return incVar.d;
        }
        return null;
    }

    @Override
    public final long k() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getCurrentPosition();
        }
        inc incVar = photoViewer.G2;
        if (incVar != null) {
            return incVar.S();
        }
        return 0L;
    }

    @Override
    public final boolean k0() {
        return false;
    }

    @Override
    public final void m0() {
        this.a.V8 = null;
        PhotoViewer photoViewer = PhotoViewer.l9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer == photoViewer2) {
            photoViewer2.M();
            MediaController.z().J0();
            return;
        }
        PhotoViewer photoViewer3 = PhotoViewer.k9;
        PhotoViewer photoViewer4 = this.a;
        if (photoViewer3 == photoViewer4) {
            if (photoViewer4.X8) {
                photoViewer4.X8 = false;
                try {
                    z zVar = photoViewer4.h0;
                    if (zVar != null && zVar.getParent() == null) {
                        PhotoViewer photoViewer5 = this.a;
                        ((WindowManager) this.a.E.getSystemService("window")).addView(photoViewer5.h0, photoViewer5.e0);
                    }
                } catch (Exception e) {
                    if4.g(e, true);
                }
            }
            this.a.B(false, false);
        }
    }

    @Override
    public final void n() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.l3 && photoViewer.P3) {
            photoViewer.A1();
        }
    }

    @Override
    public final int q() {
        return 0;
    }

    @Override
    public final void t(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        PhotoViewer photoViewer = this.a;
        photoViewer.X8 = false;
        try {
            z zVar = photoViewer.h0;
            if (zVar != null && zVar.getParent() == null) {
                ((WindowManager) photoViewer.E.getSystemService("window")).addView(photoViewer.h0, photoViewer.e0);
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
        boolean z = photoViewer.E2;
        inc incVar = photoViewer.G2;
        if (z) {
            if (incVar != null) {
                incVar.z0(null);
                photoViewer.G2.y0(photoViewer.D2);
            }
            surfaceTexture.release();
            return;
        }
        if (incVar != null) {
            incVar.z0(null);
        }
        surfaceTexture.release();
        TextureView textureView = photoViewer.C2;
        if (textureView != null && photoViewer.z2 != null) {
            ul.D2(textureView);
            photoViewer.z2.addView(photoViewer.C2, 0, n0f.e(-1, -1, 17));
            inc incVar2 = photoViewer.G2;
            if (incVar2 != null) {
                incVar2.z0(photoViewer.C2);
                if (bitmap != null && !photoViewer.G2.c0() && photoViewer.x3 != null && photoViewer.z2 != null) {
                    Bitmap bitmap2 = photoViewer.C3;
                    if (bitmap2 != null && bitmap2 != bitmap) {
                        bitmap2.recycle();
                    }
                    photoViewer.C3 = bitmap;
                    photoViewer.Y8 = true;
                    photoViewer.x3.setScaleX(1.0f);
                    photoViewer.x3.setScaleY(1.0f);
                    photoViewer.x3.setTranslationX(photoViewer.z2.getX());
                    photoViewer.x3.setTranslationY(photoViewer.z2.getY());
                    photoViewer.x3.setImageBitmap(bitmap);
                    photoViewer.x3.setVisibility(0);
                }
            }
        }
    }

    @Override
    public final void v0() {
        View view;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.J3) {
            return;
        }
        if (PhotoViewer.k9 != null) {
            PhotoViewer.k9.B(false, true);
        }
        fj8 fj8Var = photoViewer.g0;
        if (fj8Var != null && fj8Var.f != null) {
            if (a.x) {
                try {
                    fj8Var.getContext().startService(new Intent(a.b, BringAppForegroundService.class));
                } catch (Throwable th) {
                    if4.g(th, true);
                }
            }
            fj8Var.h.setVisibility(0);
            ViewGroup viewGroup = (ViewGroup) fj8Var.f.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(fj8Var.f);
            }
            fj8Var.addView(fj8Var.f, 0, n0f.e(-1, -1, 51));
            gl8 gl8Var = fj8Var.b.V8;
            if (gl8Var != null) {
                gl8Var.a(new en0((byte) 20));
            }
        }
        PhotoViewer.k9 = PhotoViewer.l9;
        PhotoViewer.l9 = null;
        if (photoViewer.g0 == null) {
            photoViewer.L3 = true;
            Bitmap bitmap = photoViewer.C3;
            if (bitmap != null) {
                bitmap.recycle();
                photoViewer.C3 = null;
            }
            photoViewer.F3 = true;
        }
        photoViewer.J3 = false;
        if (photoViewer.E2) {
            view = photoViewer.D2;
        } else {
            view = photoViewer.C2;
        }
        if (photoViewer.g0 == null && view != null) {
            ul.D2(view);
            view.setVisibility(4);
            photoViewer.z2.addView(view);
        }
        if (a.x) {
            try {
                photoViewer.E.startService(new Intent(a.b, BringAppForegroundService.class));
            } catch (Throwable th2) {
                if4.g(th2, true);
            }
        }
        if (photoViewer.g0 == null) {
            if (view != null) {
                photoViewer.B3 = true;
                zc9 u0 = photoViewer.u0(false);
                float f = u0.c / photoViewer.x3.getLayoutParams().width;
                photoViewer.x3.setScaleX(f);
                photoViewer.x3.setScaleY(f);
                photoViewer.x3.setTranslationX(u0.a);
                photoViewer.x3.setTranslationY(u0.b);
                view.setScaleX(f);
                view.setScaleY(f);
                view.setTranslationX(u0.a - photoViewer.z2.getX());
                view.setTranslationY(u0.b - photoViewer.z2.getY());
                rj8 rj8Var = photoViewer.F2;
                if (rj8Var != null) {
                    rj8Var.setScaleX(f);
                    photoViewer.F2.setScaleY(f);
                    photoViewer.F2.setTranslationX(view.getTranslationX());
                    photoViewer.F2.setTranslationY(view.getTranslationY());
                }
                photoViewer.X = 0.0f;
                mi8 mi8Var = new mi8(photoViewer, f, (byte) 1);
                view.setOutlineProvider(mi8Var);
                view.setClipToOutline(true);
                photoViewer.x3.setOutlineProvider(mi8Var);
                photoViewer.x3.setClipToOutline(true);
                rj8 rj8Var2 = photoViewer.F2;
                if (rj8Var2 != null) {
                    rj8Var2.setOutlineProvider(mi8Var);
                    photoViewer.F2.setClipToOutline(true);
                }
            }
        } else {
            photoViewer.l6 = 0.0f;
        }
        try {
            photoViewer.e = true;
            photoViewer.f = true;
            ((WindowManager) photoViewer.E.getSystemService("window")).addView(photoViewer.h0, photoViewer.e0);
            Activity activity = photoViewer.E;
            if (activity instanceof LaunchActivity) {
                ((LaunchActivity) activity).a1.add(photoViewer.t1);
            }
            xj8 xj8Var = photoViewer.c5;
            if (xj8Var != null && !xj8Var.s) {
                xj8Var.a.v0(false, false);
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
        if (photoViewer.E2) {
            x84 x84Var = photoViewer.G2.d;
            if (x84Var != null) {
                x84Var.s1(null);
            }
            photoViewer.G2.y0(photoViewer.D2);
            photoViewer.D2.setVisibility(4);
            photoViewer.G3 = (byte) 2;
            photoViewer.F3 = false;
            photoViewer.f0.invalidate();
        }
        photoViewer.v3 = 4;
    }

    @Override
    public final int x0() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getEmbedHeight();
        }
        vi8 vi8Var = photoViewer.z2;
        if (vi8Var != null && vi8Var.getAspectRatio() > 0.0f) {
            return 1000;
        }
        return photoViewer.W;
    }

    @Override
    public final float y0() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getBufferedPosition();
        }
        inc incVar = photoViewer.G2;
        if (incVar != null && incVar.U() > 0) {
            return Math.max(photoViewer.W8, ((float) photoViewer.G2.N()) / ((float) photoViewer.G2.U()));
        }
        return photoViewer.W8;
    }

    @Override
    public final void L0(int i) {
    }

    @Override
    public final void P(View view) {
    }

    @Override
    public final void S(View view) {
    }

    @Override
    public final void l(View view) {
    }

    @Override
    public final void t0(View view) {
    }

    @Override
    public final void A0(int i, ArrayList arrayList) {
    }
}
