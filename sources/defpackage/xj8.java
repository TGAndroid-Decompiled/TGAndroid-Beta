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
public final class xj8 implements q7, dn8 {
    public final PhotoViewer a;

    public xj8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void B() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.l3 && photoViewer.P3) {
            bm.r(photoViewer.y2);
        }
    }

    @Override
    public final boolean C2() {
        if (a() && !this.a.g0.y) {
            return false;
        }
        return true;
    }

    @Override
    public final View E0() {
        if (a()) {
            return this.a.g0.getWebView();
        }
        return null;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final boolean J0() {
        z zVar;
        PhotoViewer photoViewer = PhotoViewer.l9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer == photoViewer2 && photoViewer2.e && !photoViewer2.J3 && !photoViewer2.Y8 && (zVar = photoViewer2.h0) != null && zVar.getParent() != null) {
            PhotoViewer photoViewer3 = this.a;
            if (!photoViewer3.B3 && photoViewer3.m4 == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void K0(hn8 hn8Var) {
        PhotoViewer photoViewer = this.a;
        photoViewer.Y8 = true;
        if (photoViewer.E2) {
            tpc tpcVar = photoViewer.G2;
            if (tpcVar != null) {
                tpcVar.y0(null);
                photoViewer.G2.z0(null);
                photoViewer.G2.z0(hn8Var);
            }
        } else if (photoViewer.C2 != null) {
            tpc tpcVar2 = photoViewer.G2;
            if (tpcVar2 != null) {
                tpcVar2.z0(null);
            }
            bm.E2(photoViewer.C2);
            tpc tpcVar3 = photoViewer.G2;
            if (tpcVar3 != null) {
                tpcVar3.z0(hn8Var);
            }
        }
        try {
            z zVar = photoViewer.h0;
            if (zVar != null && zVar.getParent() != null) {
                ((WindowManager) photoViewer.E.getSystemService("window")).removeViewImmediate(photoViewer.h0);
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final int L0() {
        return 0;
    }

    @Override
    public final void O1() {
        View view;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.J3) {
            return;
        }
        if (PhotoViewer.l9 != null) {
            PhotoViewer.l9.A(false, true);
        }
        fl8 fl8Var = photoViewer.g0;
        if (fl8Var != null && fl8Var.f != null) {
            if (a.x) {
                try {
                    fl8Var.getContext().startService(new Intent(a.b, BringAppForegroundService.class));
                } catch (Throwable th) {
                    bg4.g(th, true);
                }
            }
            fl8Var.h.setVisibility(0);
            ViewGroup viewGroup = (ViewGroup) fl8Var.f.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(fl8Var.f);
            }
            fl8Var.addView(fl8Var.f, 0, h3f.e(-1, -1, 51));
            gn8 gn8Var = fl8Var.b.W8;
            if (gn8Var != null) {
                gn8Var.a(new jn0((byte) 19));
            }
        }
        PhotoViewer.l9 = PhotoViewer.m9;
        PhotoViewer.m9 = null;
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
            bm.E2(view);
            view.setVisibility(4);
            photoViewer.z2.addView(view);
        }
        if (a.x) {
            try {
                photoViewer.E.startService(new Intent(a.b, BringAppForegroundService.class));
            } catch (Throwable th2) {
                bg4.g(th2, true);
            }
        }
        if (photoViewer.g0 == null) {
            if (view != null) {
                photoViewer.B3 = true;
                af9 u0 = photoViewer.u0(false);
                float f = u0.c / photoViewer.x3.getLayoutParams().width;
                photoViewer.x3.setScaleX(f);
                photoViewer.x3.setScaleY(f);
                photoViewer.x3.setTranslationX(u0.a);
                photoViewer.x3.setTranslationY(u0.b);
                view.setScaleX(f);
                view.setScaleY(f);
                view.setTranslationX(u0.a - photoViewer.z2.getX());
                view.setTranslationY(u0.b - photoViewer.z2.getY());
                sl8 sl8Var = photoViewer.F2;
                if (sl8Var != null) {
                    sl8Var.setScaleX(f);
                    photoViewer.F2.setScaleY(f);
                    photoViewer.F2.setTranslationX(view.getTranslationX());
                    photoViewer.F2.setTranslationY(view.getTranslationY());
                }
                photoViewer.X = 0.0f;
                lk8 lk8Var = new lk8(photoViewer, f, (byte) 1);
                view.setOutlineProvider(lk8Var);
                view.setClipToOutline(true);
                photoViewer.x3.setOutlineProvider(lk8Var);
                photoViewer.x3.setClipToOutline(true);
                sl8 sl8Var2 = photoViewer.F2;
                if (sl8Var2 != null) {
                    sl8Var2.setOutlineProvider(lk8Var);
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
            yl8 yl8Var = photoViewer.c5;
            if (yl8Var != null && !yl8Var.s) {
                yl8Var.a.v0(false, false);
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
        if (photoViewer.E2) {
            q94 q94Var = photoViewer.G2.d;
            if (q94Var != null) {
                q94Var.s1(null);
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
    public final void P0() {
        this.a.c4.cancelRewind();
    }

    @Override
    public final int R1() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getEmbedHeight();
        }
        uk8 uk8Var = photoViewer.z2;
        if (uk8Var != null && uk8Var.getAspectRatio() > 0.0f) {
            return 1000;
        }
        return photoViewer.W;
    }

    @Override
    public final boolean S() {
        if (a() && this.a.g0.c()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean T(boolean z, float f, a8a a8aVar) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.c4.startRewind(photoViewer.g0, z, f, photoViewer.u1, a8aVar);
            return true;
        }
        tpc tpcVar = photoViewer.G2;
        if (tpcVar == null) {
            return false;
        }
        photoViewer.c4.startRewind(tpcVar, z, f, photoViewer.u1, a8aVar);
        return true;
    }

    @Override
    public final boolean U() {
        return this.a.c4.rewinding;
    }

    @Override
    public final int U0() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getEmbedWidth();
        }
        uk8 uk8Var = photoViewer.z2;
        if (uk8Var != null && uk8Var.getAspectRatio() > 0.0f) {
            return Math.round(photoViewer.z2.getAspectRatio() * 1000.0f);
        }
        return photoViewer.V;
    }

    @Override
    public final void W0(float f) {
        this.a.c4.setX(f);
    }

    @Override
    public final float Z1() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getBufferedPosition();
        }
        tpc tpcVar = photoViewer.G2;
        if (tpcVar != null && tpcVar.U() > 0) {
            return Math.max(photoViewer.X8, ((float) photoViewer.G2.N()) / ((float) photoViewer.G2.U()));
        }
        return photoViewer.X8;
    }

    public final boolean a() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.s4 && photoViewer.g0 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean d1() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.s2 && k() && !photoViewer.s4) {
            return true;
        }
        return false;
    }

    @Override
    public final void f() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.g0.e();
            return;
        }
        tpc tpcVar = photoViewer.G2;
        if (tpcVar != null) {
            tpcVar.f0();
        }
    }

    @Override
    public final void g(long j) {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.g0.i(j);
            return;
        }
        tpc tpcVar = photoViewer.G2;
        if (tpcVar != null) {
            tpcVar.o0(j);
        }
    }

    @Override
    public final boolean g1() {
        return false;
    }

    @Override
    public final long getDuration() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getVideoDuration();
        }
        tpc tpcVar = photoViewer.G2;
        if (tpcVar != null) {
            return tpcVar.U();
        }
        return 0L;
    }

    @Override
    public final boolean k() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.H;
        }
        tpc tpcVar = photoViewer.G2;
        if (tpcVar != null && tpcVar.c0()) {
            return true;
        }
        return false;
    }

    @Override
    public final void l() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            photoViewer.g0.f();
            return;
        }
        tpc tpcVar = photoViewer.G2;
        if (tpcVar != null) {
            tpcVar.g0();
        }
    }

    @Override
    public final void m() {
        PhotoViewer photoViewer = this.a;
        if (photoViewer.l3 && photoViewer.P3) {
            photoViewer.A1();
        }
    }

    @Override
    public final xo8 m1() {
        tpc tpcVar;
        if (!a() && (tpcVar = this.a.G2) != null) {
            return tpcVar.d;
        }
        return null;
    }

    @Override
    public final long n() {
        boolean a = a();
        PhotoViewer photoViewer = this.a;
        if (a) {
            return photoViewer.g0.getCurrentPosition();
        }
        tpc tpcVar = photoViewer.G2;
        if (tpcVar != null) {
            return tpcVar.S();
        }
        return 0L;
    }

    @Override
    public final void p0(Rect rect) {
        tl8 tl8Var;
        PhotoViewer photoViewer = this.a;
        RectF rectF = photoViewer.a9;
        if (photoViewer.b9 && (tl8Var = photoViewer.f0) != null && tl8Var.isAttachedToWindow()) {
            int[] iArr = new int[2];
            photoViewer.f0.getLocationOnScreen(iArr);
            rect.set(Math.round(rectF.left + iArr[0]), Math.round(rectF.top + iArr[1]), Math.round(rectF.right + iArr[0]), Math.round(rectF.bottom + iArr[1]));
            return;
        }
        rect.setEmpty();
    }

    @Override
    public final void p2(Canvas canvas, int i, int i2) {
        this.a.b4.draw(canvas, i, i2);
    }

    @Override
    public final View r0(LaunchActivity launchActivity) {
        return null;
    }

    @Override
    public final boolean r1() {
        return false;
    }

    @Override
    public final int v() {
        return 0;
    }

    @Override
    public final void v1() {
        this.a.W8 = null;
        PhotoViewer photoViewer = PhotoViewer.m9;
        PhotoViewer photoViewer2 = this.a;
        if (photoViewer == photoViewer2) {
            photoViewer2.M();
            MediaController.y().D0();
            return;
        }
        PhotoViewer photoViewer3 = PhotoViewer.l9;
        PhotoViewer photoViewer4 = this.a;
        if (photoViewer3 == photoViewer4) {
            if (photoViewer4.Y8) {
                photoViewer4.Y8 = false;
                try {
                    z zVar = photoViewer4.h0;
                    if (zVar != null && zVar.getParent() == null) {
                        PhotoViewer photoViewer5 = this.a;
                        ((WindowManager) this.a.E.getSystemService("window")).addView(photoViewer5.h0, photoViewer5.e0);
                    }
                } catch (Exception e) {
                    bg4.g(e, true);
                }
            }
            this.a.A(false, false);
        }
    }

    @Override
    public final boolean v2() {
        return true;
    }

    @Override
    public final void y(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        PhotoViewer photoViewer = this.a;
        photoViewer.Y8 = false;
        try {
            z zVar = photoViewer.h0;
            if (zVar != null && zVar.getParent() == null) {
                ((WindowManager) photoViewer.E.getSystemService("window")).addView(photoViewer.h0, photoViewer.e0);
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
        boolean z = photoViewer.E2;
        tpc tpcVar = photoViewer.G2;
        if (z) {
            if (tpcVar != null) {
                tpcVar.z0(null);
                photoViewer.G2.y0(photoViewer.D2);
            }
            surfaceTexture.release();
            return;
        }
        if (tpcVar != null) {
            tpcVar.z0(null);
        }
        surfaceTexture.release();
        TextureView textureView = photoViewer.C2;
        if (textureView != null && photoViewer.z2 != null) {
            bm.E2(textureView);
            photoViewer.z2.addView(photoViewer.C2, 0, h3f.e(-1, -1, 17));
            tpc tpcVar2 = photoViewer.G2;
            if (tpcVar2 != null) {
                tpcVar2.z0(photoViewer.C2);
                if (bitmap != null && !photoViewer.G2.c0() && photoViewer.x3 != null && photoViewer.z2 != null) {
                    Bitmap bitmap2 = photoViewer.C3;
                    if (bitmap2 != null && bitmap2 != bitmap) {
                        bitmap2.recycle();
                    }
                    photoViewer.C3 = bitmap;
                    photoViewer.Z8 = true;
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
    public final void A0(View view) {
    }

    @Override
    public final void D2(int i) {
    }

    @Override
    public final void K1(View view) {
    }

    @Override
    public final void o(View view) {
    }

    @Override
    public final void s0(View view) {
    }

    @Override
    public final void m2(int i, ArrayList arrayList) {
    }
}
