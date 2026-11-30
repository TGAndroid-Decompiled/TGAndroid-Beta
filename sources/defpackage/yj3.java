package defpackage;

import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.RemoteException;
import android.text.Editable;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.TextView;
import java.io.EOFException;
import java.io.File;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class yj3 implements lj2, fu7, l2a, uo4, r9, bm5, z60, d94, i09, j08, u30, dh4, q12, xb9 {
    public final byte a;
    public Object b;

    public yj3(byte b) {
        this.a = b;
        switch (b) {
            case 16:
                this.b = new LinkedHashMap(0, 0.75f, true);
                return;
            case 22:
                File file = new File(System.getProperty("java.io.tmpdir"));
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.b = new ArrayList();
                return;
            case 29:
                this.b = new HashMap();
                return;
            default:
                this.b = sq5.p();
                return;
        }
    }

    public static float[] D(ArrayList arrayList) {
        float f;
        int i;
        int i2;
        float f2;
        double d;
        double d2;
        double[] dArr;
        ArrayList arrayList2;
        float f3;
        float f4;
        int i3;
        float f5;
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            f = 255.0f;
            if (i5 >= size) {
                break;
            }
            PointF pointF = (PointF) arrayList.get(i5);
            pointF.x *= 255.0f;
            pointF.y *= 255.0f;
            i5++;
        }
        int size2 = arrayList.size();
        int i6 = 1;
        double d3 = 1.0d;
        if (size2 > 0 && size2 != 1) {
            char c = 2;
            double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, size2, 3);
            double[] dArr3 = new double[size2];
            double[] dArr4 = dArr2[0];
            dArr4[1] = 1.0d;
            double d4 = 0.0d;
            dArr4[0] = 0.0d;
            dArr4[2] = 0.0d;
            int i7 = 1;
            while (true) {
                i3 = size2 - 1;
                if (i7 >= i3) {
                    break;
                }
                PointF pointF2 = (PointF) arrayList.get(i7 - 1);
                PointF pointF3 = (PointF) arrayList.get(i7);
                int i8 = i7 + 1;
                double d5 = d3;
                PointF pointF4 = (PointF) arrayList.get(i8);
                double[] dArr5 = dArr2[i7];
                char c2 = c;
                float f6 = pointF3.x;
                double d6 = d4;
                int i9 = i4;
                int i10 = i6;
                double d7 = f6 - pointF2.x;
                dArr5[i9] = d7 / 6.0d;
                float f7 = pointF4.x;
                float f8 = f;
                dArr5[i10] = (f7 - f5) / 3.0d;
                double d8 = f7 - f6;
                dArr5[c2] = d8 / 6.0d;
                float f9 = pointF4.y;
                float f10 = pointF3.y;
                dArr3[i7] = ((f9 - f10) / d8) - ((f10 - pointF2.y) / d7);
                i7 = i8;
                c = c2;
                d3 = d5;
                d4 = d6;
                i4 = i9;
                i6 = i10;
                f = f8;
            }
            i = i4;
            i2 = i6;
            f2 = f;
            d = d3;
            char c3 = c;
            double d9 = d4;
            d2 = 6.0d;
            dArr3[i] = d9;
            dArr3[i3] = d9;
            double[] dArr6 = dArr2[i3];
            dArr6[i2] = d;
            dArr6[i] = d9;
            dArr6[c3] = d9;
            for (int i11 = i2; i11 < size2; i11++) {
                double[] dArr7 = dArr2[i11];
                double d10 = dArr7[i];
                int i12 = i11 - 1;
                double[] dArr8 = dArr2[i12];
                double d11 = d10 / dArr8[i2];
                dArr7[i2] = dArr7[i2] - (dArr8[c3] * d11);
                dArr7[i] = d9;
                dArr3[i11] = dArr3[i11] - (d11 * dArr3[i12]);
            }
            for (int i13 = size2 - 2; i13 >= 0; i13--) {
                double[] dArr9 = dArr2[i13];
                double d12 = dArr9[c3];
                int i14 = i13 + 1;
                double[] dArr10 = dArr2[i14];
                double d13 = d12 / dArr10[i2];
                dArr9[i2] = dArr9[i2] - (dArr10[i] * d13);
                dArr9[c3] = d9;
                dArr3[i13] = dArr3[i13] - (d13 * dArr3[i14]);
            }
            dArr = new double[size2];
            for (int i15 = i; i15 < size2; i15++) {
                dArr[i15] = dArr3[i15] / dArr2[i15][i2];
            }
        } else {
            i = 0;
            i2 = 1;
            f2 = 255.0f;
            d = 1.0d;
            d2 = 6.0d;
            dArr = null;
        }
        int length = dArr.length;
        if (length < i2) {
            arrayList2 = null;
            f3 = 0.0f;
        } else {
            arrayList2 = new ArrayList(length + 1);
            int i16 = i;
            while (i16 < length - 1) {
                PointF pointF5 = (PointF) arrayList.get(i16);
                int i17 = i16 + 1;
                PointF pointF6 = (PointF) arrayList.get(i17);
                int i18 = (int) pointF5.x;
                while (true) {
                    float f11 = pointF6.x;
                    if (i18 < ((int) f11)) {
                        float f12 = i18;
                        PointF pointF7 = pointF5;
                        double d14 = f11 - pointF5.x;
                        double d15 = (f12 - f4) / d14;
                        double d16 = d - d15;
                        int i19 = length;
                        double[] dArr11 = dArr;
                        float f13 = (float) (((((((d15 * d15) * d15) - d15) * dArr11[i17]) + ((((d16 * d16) * d16) - d16) * dArr11[i16])) * ((d14 * d14) / d2)) + (pointF6.y * d15) + (pointF7.y * d16));
                        if (f13 > f2) {
                            f13 = f2;
                        } else if (f13 < 0.0f) {
                            f13 = 0.0f;
                        }
                        arrayList2.add(new PointF(f12, f13));
                        i18++;
                        dArr = dArr11;
                        pointF5 = pointF7;
                        length = i19;
                    }
                }
                i16 = i17;
            }
            f3 = 0.0f;
            arrayList2.add((PointF) b00.g(1, arrayList));
        }
        int i20 = i;
        float f14 = ((PointF) arrayList2.get(i20)).x;
        if (f14 > f3) {
            for (int i21 = (int) f14; i21 >= 0; i21--) {
                arrayList2.add(i20, new PointF(i21, f3));
            }
        }
        float f15 = ((PointF) b00.g(1, arrayList2)).x;
        if (f15 < f2) {
            for (int i22 = ((int) f15) + 1; i22 <= 255; i22++) {
                arrayList2.add(new PointF(i22, f2));
            }
        }
        float[] fArr = new float[arrayList2.size()];
        int size3 = arrayList2.size();
        while (i20 < size3) {
            PointF pointF8 = (PointF) arrayList2.get(i20);
            float sqrt = (float) Math.sqrt(Math.pow(pointF8.x - pointF8.y, 2.0d));
            if (pointF8.x > pointF8.y) {
                sqrt = -sqrt;
            }
            fArr[i20] = sqrt;
            i20++;
        }
        return fArr;
    }

    @Override
    public final void A(int i, int i2) {
        ze5 ze5Var = (ze5) this.b;
        ze5Var.X = i;
        hl.W3(ze5Var.b);
    }

    @Override
    public final void A0(long j, int i, long j2) {
        uh2 uh2Var = ((ro6) this.b).b1;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new l30(uh2Var, i, j, j2, (byte) 0));
        }
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        ((h96) this.b).h(f);
    }

    @Override
    public final void C() {
        h74 h74Var = ((ro6) this.b).Y;
        if (h74Var != null) {
            h74Var.a.j0 = true;
        }
    }

    @Override
    public final void E(float f) {
        switch (this.a) {
            case 17:
                of8 of8Var = (of8) this.b;
                fa8.e(of8Var.a).k("-1", f);
                of8Var.e.setBrushSize(f);
                return;
            default:
                ueb uebVar = (ueb) this.b;
                fa8.e(uebVar.v1).k(String.valueOf(w01.a.indexOf(uebVar.E0.getCurrentBrush())), f);
                fkb fkbVar = uebVar.q1;
                fkbVar.c = f;
                uebVar.D0(fkbVar, null, false);
                return;
        }
    }

    public final boolean F(android.view.MotionEvent r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yj3.F(android.view.MotionEvent):boolean");
    }

    public final byte H() {
        int read = ((j51) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        s12 s12Var;
        g48 g48Var = (g48) this.b;
        if (g48Var.getParentActivity() != null && (s12Var = g48Var.S0) != null) {
            if (i != 8) {
                if (i == 7) {
                    s12Var.a(true);
                } else {
                    s12Var.I(i);
                    g48Var.H1(i);
                    return;
                }
            }
            HashMap<Object, Object> selectedPhotos = g48Var.S0.d2.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = g48Var.S0.d2.getSelectedPhotosOrder();
            if (!selectedPhotos.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                    uq6 uq6Var = (uq6) selectedPhotos.get(selectedPhotosOrder.get(i4));
                    ?? obj = new Object();
                    String str = uq6Var.h;
                    if (str != null) {
                        obj.c = str;
                    } else {
                        obj.c = uq6Var.I;
                    }
                    arrayList.add(obj);
                    uq6Var.e();
                }
                g48Var.I1(arrayList);
            }
        }
    }

    @Override
    public final void I(float f, float f2) {
        ((ActionBarLayout) gk3.j1(((zj3) this.b).u0)).p();
    }

    @Override
    public final boolean J() {
        return false;
    }

    public final int K() {
        return ((H() & 255) << 24) | ((H() & 255) << 16) | ((H() & 255) << 8) | (H() & 255);
    }

    @Override
    public final void L(sh5 sh5Var) {
        uh2 uh2Var = ((ro6) this.b).b1;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new m30(uh2Var, sh5Var, (byte) 1));
        }
    }

    public final int M() {
        return ((H() & Byte.MAX_VALUE) << 21) | ((H() & Byte.MAX_VALUE) << 14) | ((H() & Byte.MAX_VALUE) << 7) | (H() & Byte.MAX_VALUE);
    }

    public final void N(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((j51) this.b).skip(j - j2);
            if (skip > 0) {
                j2 += skip;
            } else {
                throw new EOFException();
            }
        }
    }

    @Override
    public final boolean O0() {
        return false;
    }

    @Override
    public final boolean T0(float f, float f2) {
        return ((zj3) this.b).u0.isInPreviewMode();
    }

    @Override
    public final boolean W0(View view, float f, float f2) {
        return false;
    }

    @Override
    public final void X(float f, int i) {
        ((h96) this.b).h(f);
    }

    @Override
    public final void Y() {
        ((ro6) this.b).u();
    }

    @Override
    public final boolean Y1() {
        return false;
    }

    @Override
    public final boolean b() {
        return !((ep7) this.b).M;
    }

    @Override
    public final void b1(vq0 vq0Var) {
        vq0Var.run();
    }

    public final void c(Runnable runnable) {
        Runnable runnable2 = (Runnable) ((HashMap) this.b).remove(runnable);
        if (runnable2 != null) {
            hl.r(runnable2);
        }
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
    public final void d(int i) {
        ok6 ok6Var;
        ro6 ro6Var = (ro6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (ok6Var = ro6Var.d1) != null) {
            ok6Var.d(i);
        }
        uh2 uh2Var = ro6Var.b1;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new zd(uh2Var, i, (byte) 4));
        }
    }

    @Override
    public final void d1(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        ej4 ej4Var = (ej4) this.b;
        Handler handler = ej4Var.B0;
        l04 l04Var = ej4Var.C0;
        handler.removeCallbacks(l04Var);
        TextView textView = ej4Var.H0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(l04Var, 2000L);
    }

    @Override
    public final void dismiss() {
        ((ze5) this.b).x.d(true);
    }

    @Override
    public final void e() {
        ((ep7) this.b).u();
    }

    @Override
    public final boolean e0() {
        return true;
    }

    @Override
    public final boolean f(gh4 gh4Var) {
        return false;
    }

    @Override
    public final void g0(Exception exc) {
        xjd.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        uh2 uh2Var = ((ro6) this.b).b1;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new j30(uh2Var, exc, (byte) 1));
        }
    }

    @Override
    public final float get() {
        switch (this.a) {
            case 17:
                of8 of8Var = (of8) this.b;
                w01 currentBrush = of8Var.e.getCurrentBrush();
                int i = of8Var.a;
                if (currentBrush == null) {
                    return fa8.e(i).i;
                }
                return fa8.e(i).f("-1", currentBrush.c());
            default:
                ueb uebVar = (ueb) this.b;
                w01 currentBrush2 = uebVar.E0.getCurrentBrush();
                int i2 = uebVar.v1;
                if (currentBrush2 == null) {
                    return fa8.e(i2).i;
                }
                return fa8.e(i2).f(String.valueOf(w01.a.indexOf(currentBrush2)), currentBrush2.c());
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        lm4 lm4Var = (lm4) this.b;
        float f = lm4Var.b;
        return String.valueOf(Math.round((lm4Var.a.getProgress() * (lm4Var.c - f)) + f));
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final void h(boolean z) {
        uh2 uh2Var = ((ro6) this.b).b1;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new vec((byte) 3, uh2Var, z));
        }
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final int i0() {
        return 0;
    }

    @Override
    public final void j0() {
        ((ro6) this.b).l1 = true;
    }

    @Override
    public final void k(Object obj) {
        q9 q9Var = (q9) obj;
        mr4 mr4Var = (mr4) this.b;
        ir4 ir4Var = (ir4) mr4Var.F.pollFirst();
        if (ir4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = ir4Var.a;
        int i = ir4Var.b;
        jq4 p = mr4Var.c.p(str);
        if (p == null) {
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
            return;
        }
        p.x(i, q9Var.a, q9Var.b);
    }

    @Override
    public final void k0(View view, boolean z) {
        if (z == ((qc8) this.b).Y && (view instanceof ib8)) {
            ib8 ib8Var = (ib8) view;
            ib8Var.y.c(ib8Var);
        }
    }

    @Override
    public final void m0() {
        hl.u1(((g48) this.b).fragmentView.findFocus());
    }

    @Override
    public final void n(long j) {
        ro6 ro6Var = (ro6) this.b;
        ro6Var.o1 = true;
        uh2 uh2Var = ro6Var.b1;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new jt(uh2Var, j, (byte) 2));
        }
    }

    @Override
    public final void o(boolean z, float f) {
        lm4 lm4Var = (lm4) this.b;
        float f2 = lm4Var.b;
        float A = se4.A(lm4Var.c, f2, f, f2);
        lm4Var.d = A;
        if (z) {
            rn rnVar = lm4Var.e;
            rnVar.getClass();
            rnVar.b(null, A);
        }
        lm4Var.invalidate();
    }

    @Override
    public final int p(int i) {
        return 0;
    }

    @Override
    public final void q(eh4 eh4Var, boolean z) {
        kr1 kr1Var = ((ep7) this.b).w;
        if (kr1Var != null) {
            kr1Var.F(eh4Var.a);
        }
    }

    @Override
    public final boolean q0(int i) {
        Object obj;
        qc8 qc8Var = (qc8) this.b;
        kq6 kq6Var = qc8Var.K;
        if (kq6Var != null) {
            obj = Integer.valueOf(((uq6) kq6Var.e.get(i)).C);
        } else {
            obj = ((yq6) qc8Var.f.get(i)).B;
        }
        return qc8Var.b.containsKey(obj);
    }

    @Override
    public final void s(boolean z) {
        qc8 qc8Var = (qc8) this.b;
        qc8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            qc8.Z(qc8Var).getView().requestDisallowInterceptTouchEvent(true);
        }
        qc8Var.L.h1(true);
    }

    @Override
    public final void s0() {
        h74 h74Var = ((ro6) this.b).Y;
        if (h74Var != null) {
            h74Var.a();
        }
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
            case 12:
                wgb wgbVar = wgb.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((ia) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            case 20:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override
    public final void u(sh5 sh5Var) {
        uh2 uh2Var = ((ro6) this.b).b1;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new m30(uh2Var, sh5Var, (byte) 0));
        }
    }

    public final void v() {
        switch (this.a) {
            case 22:
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (obj != null) {
                        fhc.d();
                        return;
                    }
                    try {
                        throw null;
                        break;
                    } catch (Exception e) {
                        an7.d.log(Level.WARNING, "could not delete file ", (Throwable) e);
                    }
                }
                arrayList.clear();
                return;
            default:
                HashMap hashMap = (HashMap) this.b;
                for (Map.Entry entry : hashMap.entrySet()) {
                    hl.r((Runnable) entry.getValue());
                }
                hashMap.clear();
                return;
        }
    }

    @Override
    public final boolean w(int i) {
        if (((qc8) this.b).M.d(i) == 0) {
            return true;
        }
        return false;
    }

    public final android.view.ViewGroup y(android.app.Activity r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yj3.y(android.app.Activity, int):android.view.ViewGroup");
    }

    @Override
    public final void z() {
        ((ro6) this.b).n1 = true;
    }

    @Override
    public final void E0(TLRPC.User user) {
    }

    @Override
    public final void G() {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void f0() {
    }

    @Override
    public final void j(int i) {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void v0(Object obj) {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void x0() {
    }

    @Override
    public final void l(float f, float f2) {
    }

    @Override
    public final void m(int i, int i2) {
    }

    public yj3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public yj3(byte b, boolean z) {
        this.a = b;
    }

    public yj3(TextView textView) {
        this.a = (byte) 1;
        this.b = new lz3(textView);
    }

    public yj3(Context context, Uri uri) {
        this.a = (byte) 5;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    @Override
    public final void D1(View view, float f, float f2) {
    }

    @Override
    public final void g(View view, float f, float f2) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }

    public yj3(Context context, lw4 lw4Var) {
        this.a = (byte) 7;
        this.b = new kw4(context, lw4Var);
    }

    @Override
    public final Object mo8get() {
        return new id6((Context) ((h44) this.b).b);
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
