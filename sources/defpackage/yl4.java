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
public final class yl4 implements lz7, u7a, pr4, u9, ftc, dq5, kq5, i80, qb4, b69, w58, d50, sd1, yb1, lna, q7, bi8, fqc, u6d, vpc {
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
                this.b = bv5.p();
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
        ci8 ci8Var = (ci8) this.b;
        c8 c8Var = ci8Var.R;
        if (ci8Var.Z) {
            i = 2131744980;
        } else {
            i = 2131744979;
        }
        c8Var.setText(ki6.M0(i, null));
        c8 c8Var2 = ci8Var.R;
        if (ci8Var.Z) {
            i2 = 2131232229;
        } else {
            i2 = 2131232218;
        }
        c8Var2.setIcon(i2);
    }

    @Override
    public final void C(cm5 cm5Var) {
        vj2 vj2Var = ((ft6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new v40(vj2Var, cm5Var, (byte) 0));
        }
    }

    @Override
    public final long D() {
        olb olbVar = ((dlb) this.b).H1;
        if (olbVar != null) {
            return olbVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override
    public final void E(float f, int i) {
        ((ud6) this.b).h(f);
    }

    @Override
    public final void F1() {
        ((ft6) this.b).l1 = true;
    }

    public final byte G() {
        int read = ((u61) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override
    public final void H(Canvas canvas, i6d i6dVar) {
        Paint paint = (Paint) this.b;
        paint.setColor(i6dVar.j);
        paint.setAlpha(i6dVar.a);
        canvas.drawRect(i6dVar.b, paint);
    }

    @Override
    public final FrameLayout J() {
        return (dlb) this.b;
    }

    @Override
    public final long K() {
        iib iibVar = ((dlb) this.b).M1;
        if (iibVar == null) {
            return 0L;
        }
        return iibVar.a0 * ((float) iibVar.h0);
    }

    @Override
    public final void K1(float f) {
        al8 al8Var = (al8) this.b;
        tf8.e(al8Var.a).k("-1", f);
        al8Var.e.setBrushSize(f);
    }

    @Override
    public final void L() {
        ((ft6) this.b).n1 = true;
    }

    public final int M() {
        return ((G() & 255) << 24) | ((G() & 255) << 16) | ((G() & 255) << 8) | (G() & 255);
    }

    public final int N() {
        return ((G() & Byte.MAX_VALUE) << 21) | ((G() & Byte.MAX_VALUE) << 14) | ((G() & Byte.MAX_VALUE) << 7) | (G() & Byte.MAX_VALUE);
    }

    @Override
    public final void O() {
        v94 v94Var = ((ft6) this.b).Y;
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
    public final void P1(uo7 uo7Var) {
        u98 u98Var = (u98) this.b;
        if (!TextUtils.isEmpty(uo7Var.b)) {
            u98Var.Z[0].setText(uo7Var.b);
        }
        if (!TextUtils.isEmpty(uo7Var.d)) {
            u98Var.Z[1].setText(uo7Var.d);
        }
        if (!TextUtils.isEmpty(uo7Var.c)) {
            u98Var.Z[2].setText(uo7Var.c);
        }
        int i = uo7Var.n;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    u98Var.x = "female";
                    u98Var.Z[4].setText(ki6.M0(2131747211, null));
                }
            } else {
                u98Var.x = "male";
                u98Var.Z[4].setText(ki6.M0(2131747150, null));
            }
        }
        if (!TextUtils.isEmpty(uo7Var.m)) {
            String str = uo7Var.m;
            u98Var.s = str;
            String str2 = (String) u98Var.Z0.get(str);
            if (str2 != null) {
                u98Var.Z[5].setText(str2);
            }
        }
        if (!TextUtils.isEmpty(uo7Var.l)) {
            String str3 = uo7Var.l;
            u98Var.w = str3;
            String str4 = (String) u98Var.Z0.get(str3);
            if (str4 != null) {
                u98Var.Z[6].setText(str4);
            }
        }
        int i2 = uo7Var.k;
        if (i2 > 0 && uo7Var.j > 0 && uo7Var.i > 0) {
            u98Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(uo7Var.j), Integer.valueOf(uo7Var.i)));
        }
    }

    @Override
    public final long T() {
        iib iibVar = ((dlb) this.b).M1;
        if (iibVar == null) {
            return 0L;
        }
        return iibVar.Z * ((float) iibVar.h0);
    }

    @Override
    public final void W(yd1 yd1Var) {
        ((dlb) this.b).U(yd1Var);
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final void c(int i, boolean z) {
        s35 s35Var = (s35) this.b;
        if (s35Var.h2 == i) {
            return;
        }
        s35Var.k2 = true;
        s35Var.h2 = i;
        s35Var.Z1.g();
        s35Var.P1.O(true);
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
        ki8 ki8Var = (ki8) this.b;
        ki8Var.a.d0();
        ki8Var.b.d0();
    }

    @Override
    public final void d0(long j) {
        r94 r94Var;
        olb olbVar = ((dlb) this.b).H1;
        if (olbVar != null) {
            xpc xpcVar = olbVar.e;
            if (xpcVar != null && ((r94Var = xpcVar.d) == null || !r94Var.c0())) {
                return;
            }
            olbVar.m(j);
        }
    }

    @Override
    public final void dismiss() {
        ((jj5) this.b).closeOpenMenuOverlay(true);
    }

    @Override
    public final void e(int i) {
        cp6 cp6Var;
        ft6 ft6Var = (ft6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (cp6Var = ft6Var.d1) != null) {
            cp6Var.d(i);
        }
        vj2 vj2Var = ft6Var.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new be(vj2Var, i, (byte) 5));
        }
    }

    @Override
    public final void f(float f) {
        jl8 jl8Var;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        if (photoViewer.G2 == null && ((jl8Var = photoViewer.g0) == null || !jl8Var.y)) {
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
        ((dlb) this.b).v0(h74Var);
    }

    @Override
    public final float get() {
        al8 al8Var = (al8) this.b;
        e21 currentBrush = al8Var.e.getCurrentBrush();
        int i = al8Var.a;
        if (currentBrush == null) {
            return tf8.e(i).i;
        }
        return tf8.e(i).f("-1", currentBrush.c());
    }

    @Override
    public final CharSequence getContentDescription() {
        ip4 ip4Var = (ip4) this.b;
        float f = ip4Var.b;
        return String.valueOf(Math.round((ip4Var.a.getProgress() * (ip4Var.c - f)) + f));
    }

    @Override
    public final void h(float f) {
        tk8 tk8Var;
        tk8 tk8Var2;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        jl8 jl8Var = photoViewer.g0;
        if (jl8Var != null && jl8Var.y && (tk8Var2 = photoViewer.s3) != null) {
            int i = photoViewer.q3.h - gqc.S;
            tk8Var2.O = jl8Var;
            if (tk8Var2.a0 != 0) {
                tk8Var2.a0 = 0L;
                tk8Var2.g0 = null;
                tk8Var2.f0 = null;
                tk8Var2.e0 = null;
                tk8Var2.b(-1);
            }
            if (i != 0) {
                tk8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (tk8Var2.n != i2) {
                    tk8Var2.n = i2;
                }
            }
            String h0 = bm.h0((int) ((jl8Var.getVideoDuration() * f) / 1000), false, false);
            tk8Var2.E = h0;
            tk8Var2.F = (int) Math.ceil(tk8Var2.G.measureText(h0));
            tk8Var2.invalidate();
            if (tk8Var2.f != null) {
                Utilities.e.a(tk8Var2.f);
            }
            double videoDuration = (f * jl8Var.getVideoDuration()) / 1000.0d;
            tk8Var2.P = videoDuration;
            String b = jl8Var.b((int) videoDuration);
            if (b != null) {
                tk8Var2.R.e0(b, null, null, null, 0L);
            }
        } else if (photoViewer.G2 != null && (tk8Var = photoViewer.s3) != null) {
            tk8Var.e(photoViewer.S4, f, photoViewer.q3.h - gqc.S);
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
        ((ft6) this.b).u();
    }

    @Override
    public final void j(boolean z) {
        vj2 vj2Var = ((ft6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new glc((byte) 3, vj2Var, z));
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
        olb olbVar = ((dlb) this.b).H1;
        if (olbVar != null) {
            olbVar.x(-8713, z);
        }
    }

    @Override
    public final void n(String str) {
        ((ki8) this.b).n0(str);
    }

    @Override
    public final void n2() {
        v94 v94Var = ((ft6) this.b).Y;
        if (v94Var != null) {
            v94Var.a();
        }
    }

    @Override
    public final FrameLayout o() {
        return ((dlb) this.b).n1;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        mv8 mv8Var = (mv8) this.b;
        kv8 kv8Var = mv8Var.M;
        bm.r(kv8Var);
        xpc xpcVar = mv8Var.E;
        if (xpcVar != null && xpcVar.c0()) {
            bm.f3(kv8Var);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((mv8) this.b).h();
    }

    @Override
    public final void p(long j) {
        ft6 ft6Var = (ft6) this.b;
        ft6Var.o1 = true;
        vj2 vj2Var = ft6Var.b1;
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
    public final cyb q() {
        return ((dlb) this.b).h1;
    }

    @Override
    public final boolean q0() {
        ((hf8) this.b).C0();
        return true;
    }

    @Override
    public final yd1 r() {
        dlb dlbVar = (dlb) this.b;
        dlbVar.Q1 = true;
        return dlbVar.Y();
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
                fnb fnbVar = fnb.e;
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
        ((ud6) this.b).h(f);
    }

    @Override
    public final void v(int i, int i2) {
        jj5 jj5Var = (jj5) this.b;
        jj5Var.V = i;
        bm.Y3(jj5Var.b);
    }

    @Override
    public final void v0(cm5 cm5Var) {
        vj2 vj2Var = ((ft6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new v40(vj2Var, cm5Var, (byte) 1));
        }
    }

    @Override
    public final yd1 x() {
        p58 p58Var = ((dlb) this.b).s0;
        for (int i = 0; i < p58Var.getChildCount(); i++) {
            if (p58Var.getChildAt(i) instanceof yd1) {
                return (yd1) p58Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final void x1(Exception exc) {
        nqd.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        vj2 vj2Var = ((ft6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new s40(vj2Var, exc, (byte) 1));
        }
    }

    @Override
    public final void x2(long j, int i, long j2) {
        vj2 vj2Var = ((ft6) this.b).b1;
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
        return new vh6((Context) ((ax5) this.b).a);
    }

    @Override
    public final void onError(xpc xpcVar, Exception exc) {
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

    public yl4(Context context, mz4 mz4Var) {
        this.a = (byte) 4;
        this.b = new lz4(context, mz4Var);
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
