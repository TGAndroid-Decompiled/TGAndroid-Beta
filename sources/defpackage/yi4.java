package defpackage;

import android.content.ClipDescription;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.cast.MediaInfo;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.StringWriter;
import java.lang.reflect.Array;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;
public final class yi4 implements jx7, m5a, tq4, s9, ec6, bfa, iy4, cp6, i2a, bmb, lb1, q19, nk8, z53, rf8, gmc, x21 {
    public final byte a;
    public Object b;

    public yi4(Context context, y17 y17Var) {
        this.a = (byte) 18;
        x17 x17Var = ((o17) y17Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new gt6(context, x17Var);
        } else {
            this.b = new gt6(context, x17Var);
        }
    }

    public static float[] u(ArrayList arrayList) {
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
            arrayList2.add((PointF) a10.g(1, arrayList));
        }
        int i20 = i;
        float f14 = ((PointF) arrayList2.get(i20)).x;
        if (f14 > f3) {
            for (int i21 = (int) f14; i21 >= 0; i21--) {
                arrayList2.add(i20, new PointF(i21, f3));
            }
        }
        float f15 = ((PointF) a10.g(1, arrayList2)).x;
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
    public final boolean C(String str, eb1 eb1Var) {
        return false;
    }

    @Override
    public final void C0(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        el4 el4Var = (el4) this.b;
        Handler handler = el4Var.B0;
        hw3 hw3Var = el4Var.C0;
        handler.removeCallbacks(hw3Var);
        TextView textView = el4Var.H0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(hw3Var, 2000L);
    }

    @Override
    public final void D(y21 y21Var, i21 i21Var, j21 j21Var, tw twVar) {
        ((jk8) this.b).g(false, i21Var, j21Var, twVar);
    }

    @Override
    public final boolean D1(int i) {
        return true;
    }

    public final boolean E(android.view.MotionEvent r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi4.E(android.view.MotionEvent):boolean");
    }

    @Override
    public final lm6 E0() {
        return null;
    }

    @Override
    public final void I(int i, int i2) {
        ((yd9) this.b).p(i, i2);
    }

    @Override
    public final void J(e97 e97Var) {
        ((ljb) ((wc8) this.b).K1).f(false);
    }

    @Override
    public final void O() {
        re8 re8Var = ((se8) this.b).a;
        if (re8Var != null) {
            ((dh8) re8Var).a.f0.invalidate();
        }
    }

    @Override
    public final String V() {
        return null;
    }

    @Override
    public final void X(int i, int i2) {
        ((yd9) this.b).q(i, i2);
    }

    @Override
    public final void Y1(ArrayList arrayList) {
        a67 a67Var = (a67) this.b;
        String str = a67Var.a0;
        if (str != null) {
            a67Var.U(str, a67Var.d0, a67Var.e0, a67Var.c0, a67Var.b0);
        }
    }

    @Override
    public final void Z(boolean z) {
        ((se8) this.b).c.setAspectLock(z);
    }

    @Override
    public final void c(y21 y21Var, i21 i21Var, ts0 ts0Var, j62 j62Var) {
        ((jk8) this.b).g(true, i21Var, ts0Var, j62Var);
    }

    @Override
    public final lm6 c1() {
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
        ((vv7) this.b).a();
    }

    @Override
    public final Object e(Object obj, Object obj2) {
        return ((fv4) this.b).apply(obj2);
    }

    public final ny6 f() {
        ny6 ny6Var = (ny6) this.b;
        if (ny6Var.a != null) {
            if (!Double.isNaN(ny6Var.d) && ny6Var.d < 0.0d) {
                zf6.i("startTime cannot be negative or NaN.");
                return null;
            } else if (!Double.isNaN(ny6Var.e)) {
                if (!Double.isNaN(ny6Var.f) && ny6Var.f >= 0.0d) {
                    return ny6Var;
                }
                zf6.i("preloadTime cannot be negative or Nan.");
                return null;
            } else {
                zf6.i("playbackDuration cannot be NaN.");
                return null;
            }
        }
        zf6.i("media cannot be null.");
        return null;
    }

    @Override
    public final void g(cfa cfaVar) {
        yl5 yl5Var = (yl5) cfaVar;
        zk5 zk5Var = (zk5) this.b;
        zk5Var.H.g(zk5Var);
    }

    @Override
    public final CharSequence getContentDescription() {
        switch (this.a) {
            case 2:
                mo4 mo4Var = (mo4) this.b;
                float f = mo4Var.b;
                return String.valueOf(Math.round((mo4Var.a.getProgress() * (mo4Var.c - f)) + f));
            default:
                StringBuilder sb = new StringBuilder();
                m83 m83Var = (m83) this.b;
                sb.append((Object) m83Var.a.getText());
                sb.append(" ");
                sb.append((Object) m83Var.b.getText());
                return sb.toString();
        }
    }

    @Override
    public final void h() {
        qr1 qr1Var = (qr1) this.b;
        View view = qr1Var.a;
        if (view != null) {
            view.setPressed(false);
            qr1Var.a.setSelected(false);
        }
        View view2 = qr1Var.n;
        if (view2 != null && !qr1Var.d) {
            view2.callOnClick();
            qr1Var.d = true;
        }
    }

    public final String i(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            b16 b16Var = (b16) this.b;
            h16 h16Var = new h16(stringWriter, b16Var.a, b16Var.b, b16Var.c, b16Var.d);
            h16Var.h(obj);
            h16Var.j();
            h16Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    @Override
    public final int i0() {
        byte b = this.a;
        return 0;
    }

    @Override
    public final void invalidate() {
        ((PhotoViewer) this.b).f0.invalidate();
    }

    @Override
    public final void j() {
        ag8 ag8Var = (ag8) this.b;
        ag8Var.a.c0();
        ag8Var.b.c0();
    }

    @Override
    public final void k(Object obj) {
        r9 r9Var = (r9) obj;
        lt4 lt4Var = (lt4) this.b;
        ht4 ht4Var = (ht4) lt4Var.F.pollFirst();
        if (ht4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = ht4Var.a;
        int i = ht4Var.b;
        is4 q = lt4Var.c.q(str);
        if (q == null) {
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
            return;
        }
        q.x(i, r9Var.a, r9Var.b);
    }

    @Override
    public final rlb l(int i, int i2, byte[] bArr) {
        return io9.c(this, bArr, i2);
    }

    @Override
    public final void m(byte[] bArr, int i, int i2, amb ambVar, kv2 kv2Var) {
        boolean z;
        l63 a;
        boolean z2;
        l48 l48Var = (l48) this.b;
        l48Var.L(i2 + i, bArr);
        l48Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (l48Var.a() > 0) {
            if (l48Var.a() >= 8) {
                z = true;
            } else {
                z = false;
            }
            q4f.e("Incomplete Mp4Webvtt Top Level box header found.", z);
            int m = l48Var.m() - 8;
            if (l48Var.m() == 1987343459) {
                CharSequence charSequence = null;
                k63 k63Var = null;
                while (m > 0) {
                    if (m >= 8) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    q4f.e("Incomplete vtt cue box header found.", z2);
                    int m2 = l48Var.m();
                    int m3 = l48Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = l48Var.a;
                    int i4 = l48Var.b;
                    String str = wjc.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    l48Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        w7d w7dVar = new w7d();
                        x7d.e(str2, w7dVar);
                        k63Var = w7dVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = x7d.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (k63Var != null) {
                    k63Var.a = charSequence;
                    k63Var.b = null;
                    a = k63Var.a();
                } else {
                    Pattern pattern = x7d.a;
                    w7d w7dVar2 = new w7d();
                    w7dVar2.c = charSequence;
                    a = w7dVar2.a().a();
                }
                arrayList.add(a);
            } else {
                l48Var.O(m);
            }
        }
        kv2Var.accept(new o63(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override
    public final void n(boolean r9, float r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi4.n(boolean, float):void");
    }

    @Override
    public final void o(int i) {
        ((a67) this.b).f();
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        qr1 qr1Var = (qr1) this.b;
        View view = qr1Var.a;
        if (view != null) {
            view.setPressed(true);
            qr1Var.a.setSelected(true);
            qr1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        boolean z;
        qr1 qr1Var = (qr1) this.b;
        bw1 bw1Var = qr1Var.x;
        if (qr1Var.a != null) {
            bw1Var.i9 = de0.b(bw1Var, qr1Var.w, bw1Var.l6, bw1Var.c(), bw1Var.Da);
            n8 n8Var = bw1Var.i9;
            if (n8Var != null) {
                qr1Var.b = n8Var;
                n8Var.setOnDismissListener(new y6(qr1Var, (byte) 3));
                bw1Var.A0.G0();
                bw1Var.C0.R = false;
                ImageView imageView = qr1Var.w;
                bw1Var.Ob(imageView);
                if (imageView != bw1Var.y1) {
                    z = true;
                } else {
                    z = false;
                }
                bw1Var.y6(false, z, 0.3f);
                bw1Var.G7(false);
                mt1 mt1Var = bw1Var.O3;
                if (mt1Var != null) {
                    mt1Var.d(1, true);
                }
                UndoView undoView = bw1Var.N3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                ns1 ns1Var = bw1Var.a0;
                if (ns1Var != null && ns1Var.getEditField() != null) {
                    bw1Var.a0.getEditField().setAllowDrawCursor(false);
                }
            }
        }
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        View view;
        qr1 qr1Var = (qr1) this.b;
        if (!qr1Var.e && (view = qr1Var.a) != null) {
            view.callOnClick();
            qr1Var.e = true;
            return true;
        }
        return false;
    }

    @Override
    public final int p() {
        return 2;
    }

    @Override
    public final void q(e97 e97Var) {
        ((ljb) ((wc8) this.b).K1).f(true);
    }

    @Override
    public final void q0(boolean z) {
        re8 re8Var = ((se8) this.b).a;
        if (re8Var != null) {
            ((dh8) re8Var).b(z);
        }
    }

    public final ClipDescription r() {
        return ((ku5) this.b).getDescription();
    }

    @Override
    public final void s(int i, int i2) {
        ((yd9) this.b).j(i, i2);
    }

    @Override
    public final void t(String str) {
        ((ag8) this.b).m0(str);
    }

    @Override
    public final void v(String str) {
        String c = l11.c(str);
        if (!TextUtils.isEmpty(c)) {
            kh7.s1(((eq7) this.b).a).a2().a(c, null, new zm0((byte) 19));
        } else {
            pl.e3(new cl6((byte) 6));
        }
    }

    @Override
    public final void v0() {
        re8 re8Var = ((se8) this.b).a;
        if (re8Var != null) {
            PhotoViewer photoViewer = ((dh8) re8Var).a;
            if (photoViewer.d2 == 1) {
                photoViewer.H2 = true;
                photoViewer.B2();
            }
        }
    }

    @Override
    public final TextureView w() {
        return null;
    }

    @Override
    public final void w0(int i, int i2) {
        ((yd9) this.b).n(i, i2, null);
    }

    @Override
    public final void x() {
        byte b = this.a;
    }

    @Override
    public final Cursor y(Uri uri, String[] strArr, String[] strArr2) {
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

    public final void z() {
        yl5[] yl5VarArr;
        yl5[] yl5VarArr2;
        zk5 zk5Var = (zk5) this.b;
        int i = zk5Var.I - 1;
        zk5Var.I = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (yl5 yl5Var : zk5Var.K) {
            yl5Var.g();
            i2 += yl5Var.Z.a;
        }
        f9c[] f9cVarArr = new f9c[i2];
        int i3 = 0;
        for (yl5 yl5Var2 : zk5Var.K) {
            yl5Var2.g();
            int i4 = yl5Var2.Z.a;
            int i5 = 0;
            while (i5 < i4) {
                yl5Var2.g();
                f9cVarArr[i3] = yl5Var2.Z.a(i5);
                i5++;
                i3++;
            }
        }
        zk5Var.J = new g9c(f9cVarArr);
        zk5Var.H.a(zk5Var);
    }

    private final void A() {
    }

    private final void B() {
    }

    @Override
    public final void b(dw7 dw7Var) {
    }

    @Override
    public final void m0(sm7 sm7Var) {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void reset() {
    }

    public yi4(MediaInfo mediaInfo) {
        this.a = (byte) 19;
        ny6 ny6Var = new ny6(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = ny6Var;
        } else {
            zf6.i("media cannot be null.");
            throw null;
        }
    }

    public yi4(JSONObject jSONObject) {
        this.a = (byte) 19;
        this.b = new ny6(jSONObject);
    }

    public yi4(byte b) {
        this.a = b;
        switch (b) {
            case 21:
                this.b = new l48();
                return;
            default:
                return;
        }
    }

    public yi4(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 10;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new ju5(uri, clipDescription, uri2);
        } else {
            this.b = new oo3(uri, clipDescription, uri2, (byte) 12);
        }
    }

    public yi4(Context context, Uri uri) {
        this.a = (byte) 3;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public yi4(Context context, ly4 ly4Var) {
        this.a = (byte) 5;
        this.b = new ky4(context, ly4Var);
    }

    public yi4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
