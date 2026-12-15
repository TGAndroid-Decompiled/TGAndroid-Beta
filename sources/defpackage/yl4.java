package defpackage;

import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;
public final class yl4 implements jz7, s7a, pr4, u9, dtc, bq5, iq5, i80, qb4, z59, u58, d50, sd1, yb1, jna, q7, zh8, dqc, s6d, tpc {
    public final byte a;
    public Object b;

    public yl4(byte b) {
        this.a = b;
        switch (b) {
            case 14:
                this.b = new LinkedHashMap(0, 0.75f, true);
                return;
            case 28:
                this.b = new Paint();
                return;
            default:
                this.b = zu5.p();
                return;
        }
    }

    @Override
    public final void A2(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        bm4 bm4Var = (bm4) this.b;
        Handler handler = bm4Var.B0;
        ex3 ex3Var = bm4Var.C0;
        handler.removeCallbacks(ex3Var);
        TextView textView = bm4Var.H0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(ex3Var, 2000L);
    }

    @Override
    public final void B() {
        int i;
        int i2;
        ai8 ai8Var = (ai8) this.b;
        c8 c8Var = ai8Var.R;
        if (ai8Var.Z) {
            i = 2131744980;
        } else {
            i = 2131744979;
        }
        c8Var.setText(ii6.M0(i, null));
        c8 c8Var2 = ai8Var.R;
        if (ai8Var.Z) {
            i2 = 2131232229;
        } else {
            i2 = 2131232218;
        }
        c8Var2.setIcon(i2);
    }

    @Override
    public final void C(am5 am5Var) {
        vj2 vj2Var = ((dt6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new v40(vj2Var, am5Var, (byte) 0));
        }
    }

    @Override
    public final long D() {
        mlb mlbVar = ((blb) this.b).H1;
        if (mlbVar != null) {
            return mlbVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override
    public final void E(float f, int i) {
        ((sd6) this.b).h(f);
    }

    @Override
    public final void F1() {
        ((dt6) this.b).l1 = true;
    }

    public final byte G() {
        int read = ((u61) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override
    public final void H(Canvas canvas, g6d g6dVar) {
        Paint paint = (Paint) this.b;
        paint.setColor(g6dVar.j);
        paint.setAlpha(g6dVar.a);
        canvas.drawRect(g6dVar.b, paint);
    }

    @Override
    public final FrameLayout J() {
        return (blb) this.b;
    }

    @Override
    public final long K() {
        gib gibVar = ((blb) this.b).M1;
        if (gibVar == null) {
            return 0L;
        }
        return gibVar.a0 * ((float) gibVar.h0);
    }

    @Override
    public final void K1(float f) {
        yk8 yk8Var = (yk8) this.b;
        rf8.e(yk8Var.a).k("-1", f);
        yk8Var.e.setBrushSize(f);
    }

    @Override
    public final void L() {
        ((dt6) this.b).n1 = true;
    }

    public final int M() {
        return ((G() & 255) << 24) | ((G() & 255) << 16) | ((G() & 255) << 8) | (G() & 255);
    }

    public final int N() {
        return ((G() & Byte.MAX_VALUE) << 21) | ((G() & Byte.MAX_VALUE) << 14) | ((G() & Byte.MAX_VALUE) << 7) | (G() & Byte.MAX_VALUE);
    }

    @Override
    public final void O() {
        v94 v94Var = ((dt6) this.b).Y;
        if (v94Var != null) {
            v94Var.a.j0 = true;
        }
    }

    public final void P(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((u61) this.b).skip(j - j2);
            if (skip > 0) {
                j2 += skip;
            } else {
                throw new EOFException();
            }
        }
    }

    @Override
    public final void P1(so7 so7Var) {
        s98 s98Var = (s98) this.b;
        if (!TextUtils.isEmpty(so7Var.b)) {
            s98Var.Z[0].setText(so7Var.b);
        }
        if (!TextUtils.isEmpty(so7Var.d)) {
            s98Var.Z[1].setText(so7Var.d);
        }
        if (!TextUtils.isEmpty(so7Var.c)) {
            s98Var.Z[2].setText(so7Var.c);
        }
        int i = so7Var.n;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    s98Var.x = "female";
                    s98Var.Z[4].setText(ii6.M0(2131747211, null));
                }
            } else {
                s98Var.x = "male";
                s98Var.Z[4].setText(ii6.M0(2131747150, null));
            }
        }
        if (!TextUtils.isEmpty(so7Var.m)) {
            String str = so7Var.m;
            s98Var.s = str;
            String str2 = (String) s98Var.Z0.get(str);
            if (str2 != null) {
                s98Var.Z[5].setText(str2);
            }
        }
        if (!TextUtils.isEmpty(so7Var.l)) {
            String str3 = so7Var.l;
            s98Var.w = str3;
            String str4 = (String) s98Var.Z0.get(str3);
            if (str4 != null) {
                s98Var.Z[6].setText(str4);
            }
        }
        int i2 = so7Var.k;
        if (i2 > 0 && so7Var.j > 0 && so7Var.i > 0) {
            s98Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(so7Var.j), Integer.valueOf(so7Var.i)));
        }
    }

    @Override
    public final long T() {
        gib gibVar = ((blb) this.b).M1;
        if (gibVar == null) {
            return 0L;
        }
        return gibVar.Z * ((float) gibVar.h0);
    }

    @Override
    public final void W(yd1 yd1Var) {
        ((blb) this.b).U(yd1Var);
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final void c(int i, boolean z) {
        q35 q35Var = (q35) this.b;
        if (q35Var.h2 == i) {
            return;
        }
        q35Var.k2 = true;
        q35Var.h2 = i;
        q35Var.Z1.g();
        q35Var.P1.O(true);
    }

    @Override
    public final String c1() {
        return null;
    }

    @Override
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            if (contentProviderClient instanceof AutoCloseable) {
                contentProviderClient.close();
            } else if (contentProviderClient instanceof ExecutorService) {
                a3.h((ExecutorService) contentProviderClient);
            } else {
                contentProviderClient.release();
            }
        }
    }

    @Override
    public final void d() {
        ii8 ii8Var = (ii8) this.b;
        ii8Var.a.d0();
        ii8Var.b.d0();
    }

    @Override
    public final void d0(long j) {
        r94 r94Var;
        mlb mlbVar = ((blb) this.b).H1;
        if (mlbVar != null) {
            vpc vpcVar = mlbVar.e;
            if (vpcVar != null && ((r94Var = vpcVar.d) == null || !r94Var.c0())) {
                return;
            }
            mlbVar.m(j);
        }
    }

    @Override
    public final void dismiss() {
        ((hj5) this.b).closeOpenMenuOverlay(true);
    }

    @Override
    public final void e(int i) {
        ap6 ap6Var;
        dt6 dt6Var = (dt6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (ap6Var = dt6Var.d1) != null) {
            ap6Var.d(i);
        }
        vj2 vj2Var = dt6Var.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new be(vj2Var, i, (byte) 5));
        }
    }

    @Override
    public final void f(float f) {
        gl8 gl8Var;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        if (photoViewer.G2 == null && ((gl8Var = photoViewer.g0) == null || !gl8Var.y)) {
            return;
        }
        if (!photoViewer.I8 && photoViewer.Y7.getVisibility() == 0) {
            f = ((photoViewer.Z7.getRightProgress() - photoViewer.Z7.getLeftProgress()) * f) + photoViewer.Z7.getLeftProgress();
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
    public final void g(Object obj) {
        t9 t9Var = (t9) obj;
        iu4 iu4Var = (iu4) this.b;
        eu4 eu4Var = (eu4) iu4Var.F.pollFirst();
        if (eu4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = eu4Var.a;
        int i = eu4Var.b;
        et4 x = iu4Var.c.x(str);
        if (x == null) {
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
            return;
        }
        x.x(i, t9Var.a, t9Var.b);
    }

    @Override
    public final void g0(h74 h74Var) {
        ((blb) this.b).v0(h74Var);
    }

    @Override
    public final float get() {
        yk8 yk8Var = (yk8) this.b;
        e21 currentBrush = yk8Var.e.getCurrentBrush();
        int i = yk8Var.a;
        if (currentBrush == null) {
            return rf8.e(i).i;
        }
        return rf8.e(i).f("-1", currentBrush.c());
    }

    @Override
    public final CharSequence getContentDescription() {
        ip4 ip4Var = (ip4) this.b;
        float f = ip4Var.b;
        return String.valueOf(Math.round((ip4Var.a.getProgress() * (ip4Var.c - f)) + f));
    }

    @Override
    public final void h(float f) {
        rk8 rk8Var;
        rk8 rk8Var2;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        gl8 gl8Var = photoViewer.g0;
        if (gl8Var != null && gl8Var.y && (rk8Var2 = photoViewer.s3) != null) {
            int i = photoViewer.q3.h - eqc.S;
            rk8Var2.O = gl8Var;
            if (rk8Var2.a0 != 0) {
                rk8Var2.a0 = 0L;
                rk8Var2.g0 = null;
                rk8Var2.f0 = null;
                rk8Var2.e0 = null;
                rk8Var2.b(-1);
            }
            if (i != 0) {
                rk8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (rk8Var2.n != i2) {
                    rk8Var2.n = i2;
                }
            }
            String h0 = bm.h0((int) ((gl8Var.getVideoDuration() * f) / 1000), false, false);
            rk8Var2.E = h0;
            rk8Var2.F = (int) Math.ceil(rk8Var2.G.measureText(h0));
            rk8Var2.invalidate();
            if (rk8Var2.f != null) {
                Utilities.e.a(rk8Var2.f);
            }
            double videoDuration = (f * gl8Var.getVideoDuration()) / 1000.0d;
            rk8Var2.P = videoDuration;
            String b = gl8Var.b((int) videoDuration);
            if (b != null) {
                rk8Var2.R.e0(b, null, null, null, 0L);
            }
        } else if (photoViewer.G2 != null && (rk8Var = photoViewer.s3) != null) {
            rk8Var.e(photoViewer.S4, f, photoViewer.q3.h - eqc.S);
        }
        ((PhotoViewer) this.b).l2(true);
        ((PhotoViewer) this.b).R2();
    }

    @Override
    public final boolean h0(String str, rb1 rb1Var) {
        return false;
    }

    @Override
    public final void h1() {
        ((dt6) this.b).u();
    }

    @Override
    public final void j(boolean z) {
        vj2 vj2Var = ((dt6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new elc((byte) 3, vj2Var, z));
        }
    }

    @Override
    public final void k(boolean z, float f) {
        ip4 ip4Var = (ip4) this.b;
        float f2 = ip4Var.b;
        float z2 = jo4.z(ip4Var.c, f2, f, f2);
        ip4Var.d = z2;
        if (z) {
            so soVar = ip4Var.e;
            soVar.getClass();
            soVar.c(null, z2);
        }
        ip4Var.invalidate();
    }

    @Override
    public final void l(boolean z) {
        mlb mlbVar = ((blb) this.b).H1;
        if (mlbVar != null) {
            mlbVar.x(-8713, z);
        }
    }

    @Override
    public final void n(String str) {
        ((ii8) this.b).n0(str);
    }

    @Override
    public final void n2() {
        v94 v94Var = ((dt6) this.b).Y;
        if (v94Var != null) {
            v94Var.a();
        }
    }

    @Override
    public final FrameLayout o() {
        return ((blb) this.b).n1;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        kv8 kv8Var = (kv8) this.b;
        iv8 iv8Var = kv8Var.M;
        bm.r(iv8Var);
        vpc vpcVar = kv8Var.E;
        if (vpcVar != null && vpcVar.c0()) {
            bm.f3(iv8Var);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((kv8) this.b).h();
    }

    @Override
    public final void p(long j) {
        dt6 dt6Var = (dt6) this.b;
        dt6Var.o1 = true;
        vj2 vj2Var = dt6Var.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new hu(vj2Var, j, (byte) 2));
        }
    }

    @Override
    public final int p0() {
        return 0;
    }

    @Override
    public final ayb q() {
        return ((blb) this.b).h1;
    }

    @Override
    public final boolean q0() {
        ((ff8) this.b).C0();
        return true;
    }

    @Override
    public final yd1 r() {
        blb blbVar = (blb) this.b;
        blbVar.Q1 = true;
        return blbVar.Y();
    }

    @Override
    public final boolean s(int i) {
        return false;
    }

    @Override
    public final Cursor t(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, null, null);
        } catch (RemoteException e) {
            Log.w("FontsProvider", "Unable to query the content provider", e);
            return null;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 10:
                dnb dnbVar = dnb.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((la) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            case 18:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        ((sd6) this.b).h(f);
    }

    @Override
    public final void v(int i, int i2) {
        hj5 hj5Var = (hj5) this.b;
        hj5Var.V = i;
        bm.Y3(hj5Var.b);
    }

    @Override
    public final void v0(am5 am5Var) {
        vj2 vj2Var = ((dt6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new v40(vj2Var, am5Var, (byte) 1));
        }
    }

    @Override
    public final yd1 x() {
        n58 n58Var = ((blb) this.b).s0;
        for (int i = 0; i < n58Var.getChildCount(); i++) {
            if (n58Var.getChildAt(i) instanceof yd1) {
                return (yd1) n58Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final void x1(Exception exc) {
        lqd.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        vj2 vj2Var = ((dt6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new s40(vj2Var, exc, (byte) 1));
        }
    }

    @Override
    public final void x2(long j, int i, long j2) {
        vj2 vj2Var = ((dt6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new u40(vj2Var, i, j, j2, (byte) 0));
        }
    }

    public final boolean y(android.view.MotionEvent r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yl4.y(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void A() {
    }

    @Override
    public final void F() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void I(String str) {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void onRenderedFirstFrame(ok okVar) {
    }

    @Override
    public final void onSeekFinished(ok okVar) {
    }

    @Override
    public final void onSeekStarted(ok okVar) {
    }

    @Override
    public final void z(ArrayList arrayList) {
    }

    @Override
    public final Object mo22get() {
        return new th6((Context) ((yw5) this.b).a);
    }

    @Override
    public final void onError(vpc vpcVar, Exception exc) {
    }

    public yl4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public yl4(byte b, boolean z) {
        this.a = b;
    }

    public yl4(Context context, Uri uri) {
        this.a = (byte) 2;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public yl4(Context context, kz4 kz4Var) {
        this.a = (byte) 4;
        this.b = new jz4(context, kz4Var);
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
