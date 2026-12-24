package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.profileinstaller.ProfileInstallReceiver;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
public final class zp8 implements q7, fq8, rjd, ao0, bc9, dh9, k2d, cl, b06, me9, qka, le9, z0b, tn6, ddc, cha, fb5, h9, x5d {
    public final byte a;
    public Object b;

    public zp8(byte b) {
        this.a = b;
        switch (b) {
            case 4:
                this.b = new HashMap();
                return;
            case 28:
                return;
            default:
                this.b = new Paint();
                return;
        }
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        ((ly9) this.b).E0(i, i2, z);
    }

    @Override
    public final int B1() {
        int i;
        switch (this.a) {
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                no0 no0Var = profileActivity.X5;
                return l8c.q1(profileActivity.t2(), no0Var.a(no0Var.b));
            default:
                ao0 D = D();
                ao0 E = E();
                if (D != null) {
                    i = D.B1();
                } else {
                    i = 0;
                }
                if (E != null) {
                    return or2.f(((e5b) this.b).a, E.B1(), i);
                }
                return i;
        }
    }

    @Override
    public final void C(eh9 eh9Var) {
        mh9 mh9Var = (mh9) this.b;
        FrameLayout frameLayout = mh9Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(eh9Var);
        }
        if (mh9Var.J == eh9Var) {
            mh9Var.J = null;
        }
        bi9 bi9Var = mh9Var.d;
        if (bi9Var != null) {
            bi9Var.setScanHidden(false);
        }
    }

    public final ao0 D() {
        zf7 zf7Var = ((e5b) this.b).d;
        if (zf7Var != null) {
            return zf7Var.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override
    public final c8 D0(String str) {
        c5b c5bVar = ((a2b) this.b).h;
        return c5bVar.d(0, 0, null, str, true, true, c5bVar.q0);
    }

    public final ao0 E() {
        zf7 zf7Var;
        e5b e5bVar = (e5b) this.b;
        if (e5bVar.a < 1.0f && (zf7Var = e5bVar.d) != null) {
            return zf7Var.getButtonsGlassColorProvider();
        }
        return null;
    }

    @Override
    public final void F(wn6 wn6Var, long j, long j2, int i) {
        switch (this.a) {
            case 21:
                return;
            default:
                df8 df8Var = (df8) wn6Var;
                a36 a36Var = (a36) this.b;
                if (a36Var.a) {
                    rn6 a = a36.a(df8Var, j, j2);
                    lr lrVar = (lr) a36Var.g;
                    lrVar.getClass();
                    lrVar.v(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    return;
                }
                return;
        }
    }

    @Override
    public final int F0() {
        int i;
        switch (this.a) {
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                no0 no0Var = profileActivity.X5;
                return or2.f(profileActivity.t2(), 352321535, no0Var.a(no0Var.d));
            default:
                e5b e5bVar = (e5b) this.b;
                ao0 D = D();
                if (D != null && e5bVar.d.h()) {
                    i = D.F0();
                } else {
                    i = 0;
                }
                ao0 E = E();
                if (E != null) {
                    return or2.f(e5bVar.a, E.F0(), i);
                }
                return i;
        }
    }

    @Override
    public final void H(boolean z, float f) {
        ((zib) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override
    public final float J0() {
        float f;
        float f2 = -1.0f;
        switch (this.a) {
            case 6:
                return -1.0f;
            default:
                e5b e5bVar = (e5b) this.b;
                ao0 D = D();
                ao0 E = E();
                if (D != null) {
                    f2 = D.J0();
                }
                if (E != null) {
                    f = E.J0();
                } else {
                    f = f2;
                }
                if (f >= 0.0f && f2 >= 0.0f) {
                    return cn.V1(f, f2, e5bVar.a);
                }
                if (e5bVar.a < 0.5f) {
                    return f;
                }
                return f2;
        }
    }

    public final void K(Runnable runnable) {
        Runnable runnable2 = (Runnable) ((HashMap) this.b).remove(runnable);
        if (runnable2 != null) {
            cn.r(runnable2);
        }
    }

    @Override
    public final float K0() {
        float f;
        float f2 = -1.0f;
        switch (this.a) {
            case 6:
                return -1.0f;
            default:
                e5b e5bVar = (e5b) this.b;
                ao0 D = D();
                ao0 E = E();
                if (D != null) {
                    f2 = D.K0();
                }
                if (E != null) {
                    f = E.K0();
                } else {
                    f = f2;
                }
                if (f >= 0.0f && f2 >= 0.0f) {
                    return cn.V1(f, f2, e5bVar.a);
                }
                if (e5bVar.a < 0.5f) {
                    return f;
                }
                return f2;
        }
    }

    public final void L() {
        HashMap hashMap = (HashMap) this.b;
        for (Map.Entry entry : hashMap.entrySet()) {
            cn.r((Runnable) entry.getValue());
        }
        hashMap.clear();
    }

    public final void Q(float f) {
        lt8 lt8Var;
        switch (this.a) {
            case 2:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                if (photoViewer.J2 != null || ((lt8Var = photoViewer.j0) != null && lt8Var.y)) {
                    if (!photoViewer.L8 && photoViewer.b8.getVisibility() == 0) {
                        f = ((photoViewer.c8.getRightProgress() - photoViewer.c8.getLeftProgress()) * f) + photoViewer.c8.getLeftProgress();
                    }
                    long A0 = photoViewer.A0();
                    if (A0 == -9223372036854775807L) {
                        photoViewer.d3 = f;
                    } else {
                        photoViewer.D1((int) (f * ((float) A0)));
                    }
                    photoViewer.m2(false);
                    photoViewer.x3 = false;
                    return;
                }
                return;
            default:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                ys8 ys8Var = secretMediaViewer.H;
                if (ys8Var != null) {
                    long U = ys8Var.U();
                    if (U != -9223372036854775807L) {
                        secretMediaViewer.H.p0(f * ((float) U), false);
                    }
                    secretMediaViewer.H.g0();
                    return;
                }
                return;
        }
    }

    @Override
    public final un6 V(wn6 wn6Var, long j, long j2, IOException iOException, int i) {
        int i2;
        long j3;
        switch (this.a) {
            case 21:
                ((kb3) this.b).a.y(iOException);
                return bb7.y;
            default:
                df8 df8Var = (df8) wn6Var;
                un6 un6Var = bb7.y;
                a36 a36Var = (a36) this.b;
                if (a36Var.a) {
                    if (iOException instanceof yu5) {
                        i2 = ((yu5) iOException).c;
                    } else {
                        i2 = Integer.MAX_VALUE;
                    }
                    boolean z = false;
                    if (i2 == 410) {
                        bb7 bb7Var = (bb7) a36Var.j;
                        bb7Var.getClass();
                        bb7Var.l0(null);
                        h1c h1cVar = (h1c) a36Var.i;
                        h1cVar.getClass();
                        h1cVar.h();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) df8Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    j3e.g("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            ylb ylbVar = (ylb) a36Var.h;
                            if (ylbVar != null) {
                                long j4 = ylbVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    if (j3 != -9223372036854775807L) {
                        h1c h1cVar2 = (h1c) a36Var.i;
                        h1cVar2.getClass();
                        h1cVar2.g(new zlb(a36Var, (byte) 1), j3);
                    } else {
                        z = true;
                    }
                    ((h1c) a36Var.d).f(new ad8(this, iOException, z));
                    rn6 a = a36.a(df8Var, j, j2);
                    lr lrVar = (lr) a36Var.g;
                    lrVar.getClass();
                    lrVar.t(a, 8, iOException, z);
                }
                return un6Var;
        }
    }

    @Override
    public final c8 X1(int i, Runnable runnable, String str, boolean z, boolean z2) {
        a2b a2bVar = (a2b) this.b;
        c8 e = a2bVar.h.e(0, i, str);
        if (z) {
            int i2 = l8c.j7;
            e.d(a2bVar.d0(i2), a2bVar.d0(i2));
        }
        e.setOnClickListener(new f13(this, z2, runnable));
        return e;
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        z5d z5dVar = (z5d) this.b;
        View[] viewArr = z5dVar.e;
        if (i == 0) {
            if (viewArr[1] != null) {
                z5dVar.G();
                z5dVar.h.put(z5dVar.f[1], viewArr[1]);
                z5dVar.removeView(viewArr[1]);
                z5dVar.F(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            z5dVar.A(z5dVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (z5dVar.H) {
            z5dVar.F(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            View view2 = viewArr[0];
            z5dVar.F(view2, (-view2.getMeasuredWidth()) * f);
        } else {
            z5dVar.F(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            View view3 = viewArr[0];
            z5dVar.F(view3, view3.getMeasuredWidth() * f);
        }
        z5dVar.x(false);
    }

    @Override
    public final boolean b() {
        z5d z5dVar = (z5d) this.b;
        if (!z5dVar.y && !z5dVar.L) {
            return true;
        }
        return false;
    }

    @Override
    public final void c() {
        oq8 oq8Var = (oq8) this.b;
        oq8Var.a.j0();
        oq8Var.b.j0();
    }

    @Override
    public final void d(int i, boolean z) {
        z5d z5dVar = (z5d) this.b;
        z5dVar.H = z;
        z5dVar.d = i;
        z5dVar.K(1);
        z5dVar.z(i, z);
        View[] viewArr = z5dVar.e;
        int i2 = 0;
        View view = viewArr[0];
        if (view != null) {
            i2 = view.getMeasuredWidth();
        }
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                z5dVar.F(view2, i2);
            } else {
                z5dVar.F(view2, -i2);
            }
        }
    }

    @Override
    public final void e() {
        ((z5d) this.b).q();
    }

    @Override
    public final void f(String str) {
        mh9 mh9Var = (mh9) this.b;
        if (mh9Var.getParentActivity() != null) {
            m31.u(mh9Var.getParentActivity(), str);
        }
    }

    @Override
    public final int f0() {
        return ((w8c) this.b).b;
    }

    @Override
    public final void g(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i != 6 && i != 7 && i != 8) {
            Log.d("ProfileInstaller", str);
        } else {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        }
        ((ProfileInstallReceiver) this.b).setResultCode(i);
    }

    @Override
    public final Object mo24get() {
        switch (this.a) {
            case 15:
                return new lca(lca.d, (Context) ((v9) this.b).a, "com.google.android.datatransport.events");
            default:
                return new wta((s2b) ((le9) this.b).mo24get());
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        w8c w8cVar = (w8c) this.b;
        return String.valueOf(Math.round((w8cVar.a.getProgress() * w8cVar.b) + 0.0f));
    }

    @Override
    public final void h() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override
    public final int i() {
        int i;
        zf7 zf7Var;
        switch (this.a) {
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                no0 no0Var = profileActivity.X5;
                return l8c.q1(profileActivity.t2(), no0Var.a(no0Var.e));
            default:
                e5b e5bVar = (e5b) this.b;
                ao0 D = D();
                if (D != null) {
                    i = D.i();
                } else {
                    i = 0;
                }
                if (e5bVar.a < 1.0f && (zf7Var = e5bVar.d) != null) {
                    return or2.f(e5bVar.a, zf7Var.getButtonsGlassBackgroundColor(), i);
                }
                return i;
        }
    }

    @Override
    public final boolean j(int i) {
        r5d r5dVar = ((z5d) this.b).P;
        if (r5dVar == null) {
            return false;
        }
        return r5dVar.c(i);
    }

    @Override
    public final void k(String str) {
        ((oq8) this.b).t0(str);
    }

    @Override
    public final int k0() {
        int i;
        switch (this.a) {
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                no0 no0Var = profileActivity.X5;
                return or2.f(profileActivity.t2(), 553648127, no0Var.a(no0Var.c));
            default:
                e5b e5bVar = (e5b) this.b;
                ao0 D = D();
                if (D != null && e5bVar.d.h()) {
                    i = D.k0();
                } else {
                    i = 0;
                }
                ao0 E = E();
                if (E != null) {
                    return or2.f(e5bVar.a, E.k0(), i);
                }
                return i;
        }
    }

    @Override
    public final void l(wn6 wn6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 21:
                return;
            default:
                df8 df8Var = (df8) wn6Var;
                a36 a36Var = (a36) this.b;
                if (a36Var.a) {
                    rn6 a = a36.a(df8Var, j, j2);
                    lr lrVar = (lr) a36Var.g;
                    lrVar.getClass();
                    lrVar.p(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    return;
                }
                return;
        }
    }

    @Override
    public final float l1() {
        float f = 0.0f;
        switch (this.a) {
            case 6:
                return 0.0f;
            default:
                ao0 D = D();
                ao0 E = E();
                if (D != null) {
                    f = D.l1();
                }
                if (E != null) {
                    return cn.V1(E.l1(), f, ((e5b) this.b).a);
                }
                return f;
        }
    }

    @Override
    public final int m1() {
        int i = 0;
        switch (this.a) {
            case 6:
                return 0;
            default:
                ao0 D = D();
                ao0 E = E();
                if (D != null) {
                    i = D.m1();
                }
                if (E != null) {
                    return or2.f(((e5b) this.b).a, E.m1(), i);
                }
                return i;
        }
    }

    @Override
    public final void n(boolean z, float f) {
        w8c w8cVar = (w8c) this.b;
        w8cVar.e.L0(Math.round((w8cVar.b * f) + 0.0f), false);
    }

    @Override
    public final long o() {
        return ((dv7) this.b).i0;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        pn9 pn9Var = (pn9) this.b;
        if (z && pn9Var.n.S() >= 0) {
            pn9Var.x = true;
        }
        mw8 mw8Var = pn9Var.f;
        h99 h99Var = pn9Var.y;
        mw8Var.a(z, true);
        cn.r(h99Var);
        if (z) {
            cn.h3(h99Var, 16L);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
        ((b2a) this.b).u0(true);
    }

    @Override
    public final void t() {
        int i;
        int i2;
        gq8 gq8Var = (gq8) this.b;
        c8 c8Var = gq8Var.U;
        if (gq8Var.c0) {
            i = 2131744899;
        } else {
            i = 2131744898;
        }
        c8Var.setText(xo6.M0(i, null));
        c8 c8Var2 = gq8Var.U;
        if (gq8Var.c0) {
            i2 = 2131232234;
        } else {
            i2 = 2131232223;
        }
        c8Var2.setIcon(i2);
    }

    @Override
    public final void u(wn6 wn6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 21:
                kb3 kb3Var = (kb3) this.b;
                synchronized (x5e.b) {
                    z = x5e.c;
                }
                if (!z) {
                    kb3Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
                kb3Var.a();
                return;
            default:
                df8 df8Var = (df8) wn6Var;
                if (((a36) this.b).a) {
                    ylb ylbVar = (ylb) df8Var.f;
                    ylbVar.getClass();
                    a36 a36Var = (a36) this.b;
                    a36Var.h = ylbVar;
                    ((h1c) a36Var.d).f(new abb(this, ylbVar, (byte) 20));
                    a36 a36Var2 = (a36) this.b;
                    Uri uri = (Uri) a36Var2.e;
                    uri.getClass();
                    Uri uri2 = ylbVar.c;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        if (uri3 != null && brf.a(uri3)[0] != -1) {
                            uri = uri2;
                        } else {
                            uri = brf.d(uri.toString(), uri2.toString());
                        }
                    }
                    a36Var2.e = uri;
                    long j3 = ylbVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    h1c h1cVar = (h1c) ((a36) this.b).i;
                    h1cVar.getClass();
                    h1cVar.g(new zlb((a36) this.b, (byte) 0), j3);
                    rn6 a = a36.a(df8Var, j, j2);
                    lr lrVar = (lr) ((a36) this.b).g;
                    lrVar.getClass();
                    lrVar.q(a, 8);
                    return;
                }
                return;
        }
    }

    @Override
    public final void u0(Canvas canvas, fjd fjdVar) {
        Paint paint = (Paint) this.b;
        paint.setColor(fjdVar.j);
        paint.setAlpha(fjdVar.a);
        canvas.drawRect(fjdVar.b, paint);
    }

    @Override
    public final void x(ArrayList arrayList) {
        r5d r5dVar = ((z5d) this.b).P;
        if (r5dVar == null) {
            return;
        }
        r5dVar.a(arrayList);
    }

    @Override
    public final int y0() {
        int i = 0;
        switch (this.a) {
            case 6:
                return 0;
            default:
                ao0 D = D();
                ao0 E = E();
                if (D != null) {
                    i = D.y0();
                }
                if (E != null) {
                    return or2.f(((e5b) this.b).a, E.y0(), i);
                }
                return i;
        }
    }

    @Override
    public final void z(int i, int i2, float f, float f2, Matrix matrix) {
        ((dv7) this.b).e(i, i2, 0.0f, f, f2, matrix);
    }

    @Override
    public final void z0() {
        ((a2b) this.b).h.a(-1);
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void G() {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void A0(long j) {
    }

    @Override
    public final void J(float f) {
    }

    @Override
    public final void O(boolean z) {
    }

    @Override
    public final void S(float f) {
    }

    @Override
    public final void Z(long j) {
    }

    @Override
    public final void a0(boolean z) {
    }

    @Override
    public final void e0(float f) {
    }

    @Override
    public final void i0(float f) {
    }

    @Override
    public final void m(int i) {
    }

    @Override
    public final void onRenderedFirstFrame(pl plVar) {
    }

    @Override
    public final void onSeekFinished(pl plVar) {
    }

    @Override
    public final void onSeekStarted(pl plVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void p(float f) {
    }

    @Override
    public final void q0(float f) {
    }

    @Override
    public final void t0(float f) {
    }

    @Override
    public final void v(float f) {
    }

    public zp8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(int i, Drawable drawable) {
    }

    @Override
    public final void P(float f, int i) {
    }

    @Override
    public final void c0(float f, int i) {
    }

    @Override
    public final void onError(m2d m2dVar, Exception exc) {
    }

    @Override
    public final void p0(float f, int i) {
    }

    @Override
    public final void x0(int i, long j) {
    }

    @Override
    public final void y(long j, boolean z) {
    }

    private final void M(wn6 wn6Var, long j, long j2, boolean z) {
    }

    private final void N(wn6 wn6Var, long j, long j2, int i) {
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
