package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class xu4 implements rqc, ao5, ho5, c80, wa4, t39, s38, x40, kd1, qb1, gla, q7, yf8, pnc, c4d, gnc, npa, xr5 {
    public final byte a;
    public Object b;

    public xu4(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.b = ys5.p();
                return;
            case 10:
                this.b = new LinkedHashMap(0, 0.75f, true);
                return;
            case 24:
                this.b = new Paint();
                return;
            default:
                this.b = new wu4(5, 1.0f, false, (byte) 0);
                return;
        }
    }

    @Override
    public final boolean A() {
        ((dd8) this.b).C0();
        return true;
    }

    @Override
    public final void B(Canvas canvas, q3d q3dVar) {
        Paint paint = (Paint) this.b;
        paint.setColor(q3dVar.j);
        paint.setAlpha(q3dVar.a);
        canvas.drawRect(q3dVar.b, paint);
    }

    @Override
    public final void D0() {
        b94 b94Var = ((br6) this.b).Y;
        if (b94Var != null) {
            b94Var.a();
        }
    }

    @Override
    public final void E() {
        ((br6) this.b).n1 = true;
    }

    @Override
    public final FrameLayout F() {
        return (oib) this.b;
    }

    @Override
    public final long G() {
        ufb ufbVar = ((oib) this.b).L1;
        if (ufbVar == null) {
            return 0L;
        }
        return ufbVar.a0 * ((float) ufbVar.h0);
    }

    @Override
    public final void H() {
        b94 b94Var = ((br6) this.b).Y;
        if (b94Var != null) {
            b94Var.a.j0 = true;
        }
    }

    public final void I(int i) {
        boolean z;
        TLRPC.TL_exportedNoPaidMessagesToken c;
        y69 y69Var = ((u69) this.b).e;
        if (y69Var != null && y69Var.d != i) {
            boolean z2 = true;
            byte b = i;
            b = i;
            if (y69Var.c.d && i == 2) {
                b = 1;
            }
            y69Var.d = b;
            SharedPreferences.Editor edit = y69Var.f().edit();
            if (y69Var.d == 2) {
                z = true;
            } else {
                z = false;
            }
            edit.putBoolean("qrNoPaidPermanent", z).apply();
            byte b2 = y69Var.d;
            if (b2 == 0) {
                if (y69Var.n != 0) {
                    ConnectionsManager.getInstance(y69Var.a).cancelRequest(y69Var.n, true);
                    y69Var.n = 0;
                    return;
                }
                return;
            }
            if (b2 == 2 && (c = y69Var.c()) != null) {
                y69Var.f = c;
                y69Var.b.setFreeLink(y69Var.d(c));
            }
            if (y69Var.d != 1) {
                z2 = false;
            }
            y69Var.n(false, z2);
        }
    }

    @Override
    public final void J(float f, int i) {
        ((pb6) this.b).h(f);
    }

    @Override
    public final void J0(long j, int i, long j2) {
        fj2 fj2Var = ((br6) this.b).b1;
        Handler handler = (Handler) fj2Var.b;
        if (handler != null) {
            handler.post(new o40(fj2Var, i, j, j2, (byte) 0));
        }
    }

    @Override
    public final boolean L(String str, jb1 jb1Var) {
        return false;
    }

    @Override
    public final long M() {
        ufb ufbVar = ((oib) this.b).L1;
        if (ufbVar == null) {
            return 0L;
        }
        return ufbVar.Z * ((float) ufbVar.h0);
    }

    @Override
    public final void N(qd1 qd1Var) {
        ((oib) this.b).U(qd1Var);
    }

    @Override
    public final void O(float f) {
        yi8 yi8Var = (yi8) this.b;
        pd8.e(yi8Var.a).k("-1", f);
        yi8Var.e.setBrushSize(f);
    }

    @Override
    public final void P(long j) {
        x84 x84Var;
        zib zibVar = ((oib) this.b).G1;
        if (zibVar != null) {
            inc incVar = zibVar.e;
            if (incVar != null && ((x84Var = incVar.d) == null || !x84Var.c0())) {
                return;
            }
            zibVar.m(j);
        }
    }

    @Override
    public final void Q() {
        int i;
        int i2;
        zf8 zf8Var = (zf8) this.b;
        c8 c8Var = zf8Var.R;
        if (zf8Var.Z) {
            i = 2131745019;
        } else {
            i = 2131745018;
        }
        c8Var.setText(fg6.M0(i, null));
        c8 c8Var2 = zf8Var.R;
        if (zf8Var.Z) {
            i2 = 2131232227;
        } else {
            i2 = 2131232216;
        }
        c8Var2.setIcon(i2);
    }

    @Override
    public final void R(zj5 zj5Var) {
        fj2 fj2Var = ((br6) this.b).b1;
        Handler handler = (Handler) fj2Var.b;
        if (handler != null) {
            handler.post(new p40(fj2Var, zj5Var, (byte) 1));
        }
    }

    @Override
    public final void S(n64 n64Var) {
        ((oib) this.b).v0(n64Var);
    }

    public final byte T() {
        int read = ((m61) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    public final int V() {
        return ((T() & 255) << 24) | ((T() & 255) << 16) | ((T() & 255) << 8) | (T() & 255);
    }

    public final int W() {
        return ((T() & Byte.MAX_VALUE) << 21) | ((T() & Byte.MAX_VALUE) << 14) | ((T() & Byte.MAX_VALUE) << 7) | (T() & Byte.MAX_VALUE);
    }

    public final void X(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((m61) this.b).skip(j - j2);
            if (skip > 0) {
                j2 += skip;
            } else {
                throw new EOFException();
            }
        }
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final void c(int i, boolean z) {
        w15 w15Var = (w15) this.b;
        if (w15Var.h2 == i) {
            return;
        }
        w15Var.h2 = i;
        w15Var.Z1.g();
        w15Var.P1.O(true);
    }

    @Override
    public final String c0() {
        return null;
    }

    @Override
    public final void d(int i) {
        wm6 wm6Var;
        br6 br6Var = (br6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (wm6Var = br6Var.d1) != null) {
            wm6Var.d(i);
        }
        fj2 fj2Var = br6Var.b1;
        Handler handler = (Handler) fj2Var.b;
        if (handler != null) {
            handler.post(new ne(fj2Var, i, (byte) 4));
        }
    }

    @Override
    public final void dismiss() {
        ((gh5) this.b).x.d(true);
    }

    @Override
    public final void e() {
        hg8 hg8Var = (hg8) this.b;
        hg8Var.a.c0();
        hg8Var.b.c0();
    }

    @Override
    public final void f(float f) {
        fj8 fj8Var;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        if (photoViewer.G2 == null && ((fj8Var = photoViewer.g0) == null || !fj8Var.y)) {
            return;
        }
        if (!photoViewer.H8 && photoViewer.X7.getVisibility() == 0) {
            f = ((photoViewer.Y7.getRightProgress() - photoViewer.Y7.getLeftProgress()) * f) + photoViewer.Y7.getLeftProgress();
        }
        long z0 = photoViewer.z0();
        if (z0 == -9223372036854775807L) {
            photoViewer.a3 = f;
        } else {
            photoViewer.C1((int) (f * ((float) z0)));
        }
        photoViewer.l2(false);
        photoViewer.u3 = false;
    }

    @Override
    public final void f0() {
        ((br6) this.b).u();
    }

    @Override
    public final void g(float f) {
        ri8 ri8Var;
        ri8 ri8Var2;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        fj8 fj8Var = photoViewer.g0;
        if (fj8Var != null && fj8Var.y && (ri8Var2 = photoViewer.s3) != null) {
            int i = photoViewer.q3.h - qnc.S;
            ri8Var2.O = fj8Var;
            if (ri8Var2.a0 != 0) {
                ri8Var2.a0 = 0L;
                ri8Var2.g0 = null;
                ri8Var2.f0 = null;
                ri8Var2.e0 = null;
                ri8Var2.b(-1);
            }
            if (i != 0) {
                ri8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (ri8Var2.n != i2) {
                    ri8Var2.n = i2;
                }
            }
            String h0 = ul.h0((int) ((fj8Var.getVideoDuration() * f) / 1000), false, false);
            ri8Var2.E = h0;
            ri8Var2.F = (int) Math.ceil(ri8Var2.G.measureText(h0));
            ri8Var2.invalidate();
            if (ri8Var2.f != null) {
                Utilities.e.a(ri8Var2.f);
            }
            double videoDuration = (f * fj8Var.getVideoDuration()) / 1000.0d;
            ri8Var2.P = videoDuration;
            String b = fj8Var.b((int) videoDuration);
            if (b != null) {
                ri8Var2.R.e0(b, null, null, null, 0L);
            }
        } else if (photoViewer.G2 != null && (ri8Var = photoViewer.s3) != null) {
            ri8Var.e(photoViewer.S4, f, photoViewer.q3.h - qnc.S);
        }
        ((PhotoViewer) this.b).l2(true);
        ((PhotoViewer) this.b).R2();
    }

    @Override
    public final float get() {
        yi8 yi8Var = (yi8) this.b;
        z11 currentBrush = yi8Var.e.getCurrentBrush();
        int i = yi8Var.a;
        if (currentBrush == null) {
            return pd8.e(i).i;
        }
        return pd8.e(i).f("-1", currentBrush.c());
    }

    @Override
    public final void h(boolean z) {
        fj2 fj2Var = ((br6) this.b).b1;
        Handler handler = (Handler) fj2Var.b;
        if (handler != null) {
            handler.post(new tic((byte) 3, fj2Var, z));
        }
    }

    @Override
    public final void i(boolean z) {
        zib zibVar = ((oib) this.b).G1;
        if (zibVar != null) {
            zibVar.x(-8713, z);
        }
    }

    @Override
    public final FrameLayout k() {
        return ((oib) this.b).m1;
    }

    @Override
    public final nvb l() {
        return ((oib) this.b).g1;
    }

    @Override
    public final void m(long j) {
        br6 br6Var = (br6) this.b;
        br6Var.o1 = true;
        fj2 fj2Var = br6Var.b1;
        Handler handler = (Handler) fj2Var.b;
        if (handler != null) {
            handler.post(new bu(fj2Var, j, (byte) 2));
        }
    }

    @Override
    public final void n0(Exception exc) {
        vnd.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        fj2 fj2Var = ((br6) this.b).b1;
        Handler handler = (Handler) fj2Var.b;
        if (handler != null) {
            handler.post(new m40(fj2Var, exc, (byte) 1));
        }
    }

    @Override
    public final qd1 o() {
        oib oibVar = (oib) this.b;
        oibVar.P1 = true;
        return oibVar.Y();
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        jt8 jt8Var = (jt8) this.b;
        it8 it8Var = jt8Var.M;
        ul.r(it8Var);
        inc incVar = jt8Var.E;
        if (incVar != null && incVar.c0()) {
            ul.e3(it8Var);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((jt8) this.b).h();
    }

    @Override
    public final void p(int i, int i2) {
        gh5 gh5Var = (gh5) this.b;
        gh5Var.X = i;
        ul.X3(gh5Var.b);
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        ((pb6) this.b).h(f);
    }

    @Override
    public final void r(String str) {
        ((hg8) this.b).m0(str);
    }

    @Override
    public final void r0() {
        ((br6) this.b).l1 = true;
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
        c09 c09Var = ((f09) this.b).h.H0;
        if (c09Var != null) {
            c09Var.d();
        }
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                qkb qkbVar = qkb.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((ka) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            case 14:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override
    public final qd1 u() {
        l38 l38Var = ((oib) this.b).r0;
        for (int i = 0; i < l38Var.getChildCount(); i++) {
            if (l38Var.getChildAt(i) instanceof qd1) {
                return (qd1) l38Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final boolean v(int i) {
        return false;
    }

    @Override
    public final void w(zj5 zj5Var) {
        fj2 fj2Var = ((br6) this.b).b1;
        Handler handler = (Handler) fj2Var.b;
        if (handler != null) {
            handler.post(new p40(fj2Var, zj5Var, (byte) 0));
        }
    }

    @Override
    public final void w0(ym7 ym7Var) {
        r78 r78Var = (r78) this.b;
        if (!TextUtils.isEmpty(ym7Var.b)) {
            r78Var.Z[0].setText(ym7Var.b);
        }
        if (!TextUtils.isEmpty(ym7Var.d)) {
            r78Var.Z[1].setText(ym7Var.d);
        }
        if (!TextUtils.isEmpty(ym7Var.c)) {
            r78Var.Z[2].setText(ym7Var.c);
        }
        int i = ym7Var.n;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    r78Var.x = "female";
                    r78Var.Z[4].setText(fg6.M0(2131747244, null));
                }
            } else {
                r78Var.x = "male";
                r78Var.Z[4].setText(fg6.M0(2131747183, null));
            }
        }
        if (!TextUtils.isEmpty(ym7Var.m)) {
            String str = ym7Var.m;
            r78Var.s = str;
            String str2 = (String) r78Var.Z0.get(str);
            if (str2 != null) {
                r78Var.Z[5].setText(str2);
            }
        }
        if (!TextUtils.isEmpty(ym7Var.l)) {
            String str3 = ym7Var.l;
            r78Var.w = str3;
            String str4 = (String) r78Var.Z0.get(str3);
            if (str4 != null) {
                r78Var.Z[6].setText(str4);
            }
        }
        int i2 = ym7Var.k;
        if (i2 > 0 && ym7Var.j > 0 && ym7Var.i > 0) {
            r78Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(ym7Var.j), Integer.valueOf(ym7Var.i)));
        }
    }

    @Override
    public final long z() {
        zib zibVar = ((oib) this.b).G1;
        if (zibVar != null) {
            return zibVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void C(String str) {
    }

    @Override
    public final void K(ArrayList arrayList) {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void onRenderedFirstFrame(ik ikVar) {
    }

    @Override
    public final void onSeekFinished(ik ikVar) {
    }

    @Override
    public final void onSeekStarted(ik ikVar) {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final Object mo0get() {
        return new qf6((Context) ((u9) this.b).a);
    }

    @Override
    public final void D(int i, Drawable drawable) {
    }

    @Override
    public final void onError(inc incVar, Exception exc) {
    }

    public xu4(n59 n59Var) {
        this.a = (byte) 29;
        this.b = (jsd) n59Var.b;
    }

    public xu4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public xu4(byte b, boolean z) {
        this.a = b;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
