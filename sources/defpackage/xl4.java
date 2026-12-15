package defpackage;

import android.content.ClipDescription;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.cast.MediaInfo;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;
public final class xl4 implements lz7, pr4, u9, oe6, kha, jz4, nr6, u7a, r4a, yob, yb1, g49, xm8, v63, bi8, dpc, h31 {
    public final byte a;
    public final Object b;

    public xl4(Context context, x37 x37Var) {
        this.a = (byte) 18;
        w37 w37Var = ((n37) x37Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new gv6(context, w37Var);
        } else {
            this.b = new gv6(context, w37Var);
        }
    }

    @Override
    public final void A2(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl4.A2(java.lang.Object):void");
    }

    @Override
    public final void B() {
        xr1 xr1Var = (xr1) this.b;
        View view = xr1Var.a;
        if (view != null) {
            view.setPressed(false);
            xr1Var.a.setSelected(false);
        }
        View view2 = xr1Var.n;
        if (view2 != null && !xr1Var.d) {
            view2.callOnClick();
            xr1Var.d = true;
        }
    }

    public final void C(HashMap hashMap) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (sb.length() > 0) {
                sb.append(',');
            }
            sb.append(entry.getKey());
            sb.append(':');
            sb.append(entry.getValue());
        }
        ((SharedPreferences) this.b).edit().putString("market_search_collections", sb.toString()).apply();
    }

    @Override
    public final void I(String str) {
        String c = v11.c(str);
        if (!TextUtils.isEmpty(c)) {
            oj7.s1(((hs7) this.b).a).a2().a(c, null, new jn0((byte) 18));
        } else {
            bm.f3(new nn6((byte) 6));
        }
    }

    @Override
    public final void O0() {
        ch8 ch8Var = ((dh8) this.b).a;
        if (ch8Var != null) {
            ((nj8) ch8Var).a.f0.invalidate();
        }
    }

    @Override
    public final wo6 S0() {
        return null;
    }

    @Override
    public final boolean T1(int i) {
        return true;
    }

    @Override
    public final void c(lha lhaVar) {
        ho5 ho5Var = (ho5) lhaVar;
        in5 in5Var = (in5) this.b;
        in5Var.H.c(in5Var);
    }

    @Override
    public final String c1() {
        return null;
    }

    @Override
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override
    public final void d() {
        ki8 ki8Var = (ki8) this.b;
        ki8Var.a.d0();
        ki8Var.b.d0();
    }

    @Override
    public final Object e(Object obj, Object obj2) {
        return ((fw4) this.b).apply(obj2);
    }

    @Override
    public final void e2(int i, int i2) {
        ((lg9) this.b).n(i, i2, null);
    }

    @Override
    public final void f() {
        ((xx7) this.b).a();
    }

    @Override
    public final void g(Object obj) {
        t9 t9Var = (t9) obj;
        iu4 iu4Var = (iu4) this.b;
        eu4 eu4Var = (eu4) iu4Var.F.pollLast();
        if (eu4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = eu4Var.a;
        int i = eu4Var.b;
        et4 x = iu4Var.c.x(str);
        if (x == null) {
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
            return;
        }
        x.x(i, t9Var.a, t9Var.b);
    }

    @Override
    public final void g2(boolean z) {
        ch8 ch8Var = ((dh8) this.b).a;
        if (ch8Var != null) {
            ((nj8) ch8Var).b(z);
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        i93 i93Var = (i93) this.b;
        sb.append((Object) i93Var.a.getText());
        sb.append(" ");
        sb.append((Object) i93Var.b.getText());
        return sb.toString();
    }

    @Override
    public final void h(db7 db7Var) {
        ((jmb) ((hf8) this.b).r1).f(true);
    }

    @Override
    public final boolean h0(String str, rb1 rb1Var) {
        return false;
    }

    public final m07 i() {
        m07 m07Var = (m07) this.b;
        if (m07Var.a != null) {
            if (!Double.isNaN(m07Var.d) && m07Var.d < 0.0d) {
                ji6.j("startTime cannot be negative or NaN.");
                return null;
            } else if (!Double.isNaN(m07Var.e)) {
                if (!Double.isNaN(m07Var.f) && m07Var.f >= 0.0d) {
                    return m07Var;
                }
                ji6.j("preloadTime cannot be negative or Nan.");
                return null;
            } else {
                ji6.j("playbackDuration cannot be NaN.");
                return null;
            }
        }
        ji6.j("media cannot be null.");
        return null;
    }

    @Override
    public final void invalidate() {
        ((PhotoViewer) this.b).f0.invalidate();
    }

    @Override
    public final oob j(int i, int i2, byte[] bArr) {
        return ss9.c(this, bArr, i2);
    }

    @Override
    public final void k(boolean r9, float r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl4.k(boolean, float):void");
    }

    @Override
    public final void l(i31 i31Var, s21 s21Var, ct0 ct0Var, p62 p62Var) {
        ((tm8) this.b).g(true, s21Var, ct0Var, p62Var);
    }

    @Override
    public final void l1(int i, int i2) {
        ((lg9) this.b).q(i, i2);
    }

    @Override
    public final void l2(ArrayList arrayList) {
        z77 z77Var = (z77) this.b;
        String str = z77Var.a0;
        if (str != null) {
            z77Var.U(str, z77Var.d0, z77Var.e0, z77Var.c0, z77Var.b0);
        }
    }

    @Override
    public final void m(byte[] bArr, int i, int i2, xob xobVar, ew2 ew2Var) {
        boolean z;
        h73 a;
        boolean z2;
        v68 v68Var = (v68) this.b;
        v68Var.L(i2 + i, bArr);
        v68Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (v68Var.a() > 0) {
            if (v68Var.a() >= 8) {
                z = true;
            } else {
                z = false;
            }
            o7f.e("Incomplete Mp4Webvtt Top Level box header found.", z);
            int m = v68Var.m() - 8;
            if (v68Var.m() == 1987343459) {
                CharSequence charSequence = null;
                g73 g73Var = null;
                while (m > 0) {
                    if (m >= 8) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    o7f.e("Incomplete vtt cue box header found.", z2);
                    int m2 = v68Var.m();
                    int m3 = v68Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = v68Var.a;
                    int i4 = v68Var.b;
                    String str = smc.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    v68Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        wad wadVar = new wad();
                        xad.e(str2, wadVar);
                        g73Var = wadVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = xad.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (g73Var != null) {
                    g73Var.a = charSequence;
                    g73Var.b = null;
                    a = g73Var.a();
                } else {
                    Pattern pattern = xad.a;
                    wad wadVar2 = new wad();
                    wadVar2.c = charSequence;
                    a = wadVar2.a().a();
                }
                arrayList.add(a);
            } else {
                v68Var.O(m);
            }
        }
        ew2Var.accept(new k73(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override
    public final TextureView m0() {
        return null;
    }

    @Override
    public final void n(String str) {
        ((ki8) this.b).n0(str);
    }

    @Override
    public final void o(i31 i31Var, s21 s21Var, t21 t21Var, dx dxVar) {
        ((tm8) this.b).g(false, s21Var, t21Var, dxVar);
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        xr1 xr1Var = (xr1) this.b;
        View view = xr1Var.a;
        if (view != null) {
            view.setPressed(true);
            xr1Var.a.setSelected(true);
            xr1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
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
        xr1 xr1Var = (xr1) this.b;
        gw1 gw1Var = xr1Var.x;
        if (xr1Var.a != null) {
            gw1Var.i9 = oe0.b(gw1Var, xr1Var.w, gw1Var.l6, gw1Var.c(), gw1Var.Ga);
            o8 o8Var = gw1Var.i9;
            if (o8Var != null) {
                xr1Var.b = o8Var;
                o8Var.setOnDismissListener(new z6(xr1Var, (byte) 3));
                gw1Var.A0.H0();
                gw1Var.C0.R = false;
                ImageView imageView = xr1Var.w;
                gw1Var.Lb(imageView);
                if (imageView != gw1Var.y1) {
                    z = true;
                } else {
                    z = false;
                }
                gw1Var.x6(false, z, 0.3f);
                gw1Var.D7(false);
                st1 st1Var = gw1Var.O3;
                if (st1Var != null) {
                    st1Var.d(1, true);
                }
                UndoView undoView = gw1Var.N3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                ws1 ws1Var = gw1Var.a0;
                if (ws1Var != null && ws1Var.getEditField() != null) {
                    gw1Var.a0.getEditField().setAllowDrawCursor(false);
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
        xr1 xr1Var = (xr1) this.b;
        if (!xr1Var.e && (view = xr1Var.a) != null) {
            view.callOnClick();
            xr1Var.e = true;
            return true;
        }
        return false;
    }

    @Override
    public final int p() {
        return 2;
    }

    @Override
    public final int p0() {
        return 0;
    }

    public final void q(long j) {
        HashMap r = r();
        Integer num = (Integer) r.get(Long.valueOf(j));
        Long valueOf = Long.valueOf(j);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        r.put(valueOf, Integer.valueOf(i));
        C(r);
    }

    @Override
    public final void q0(int i, int i2) {
        ((lg9) this.b).p(i, i2);
    }

    @Override
    public final void q1(boolean z) {
        ((dh8) this.b).c.setAspectLock(z);
    }

    public final HashMap r() {
        String[] split;
        HashMap hashMap = new HashMap();
        String string = ((SharedPreferences) this.b).getString("market_search_collections", "");
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split(",")) {
                int indexOf = str.indexOf(58);
                if (indexOf > 0) {
                    try {
                        hashMap.put(Long.valueOf(Long.parseLong(str.substring(0, indexOf))), Integer.valueOf(Integer.parseInt(str.substring(indexOf + 1))));
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
        return hashMap;
    }

    @Override
    public final void r2() {
        ch8 ch8Var = ((dh8) this.b).a;
        if (ch8Var != null) {
            PhotoViewer photoViewer = ((nj8) ch8Var).a;
            if (photoViewer.d2 == 1) {
                photoViewer.H2 = true;
                photoViewer.B2();
            }
        }
    }

    @Override
    public final void s(int i) {
        ((z77) this.b).f();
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

    public final String u(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            k36 k36Var = (k36) this.b;
            q36 q36Var = new q36(stringWriter, k36Var.a, k36Var.b, k36Var.c, k36Var.d);
            q36Var.h(obj);
            q36Var.j();
            q36Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    @Override
    public final wo6 u1() {
        return null;
    }

    public final ClipDescription v() {
        return ((uw5) this.b).getDescription();
    }

    public final void w() {
        ho5[] ho5VarArr;
        ho5[] ho5VarArr2;
        in5 in5Var = (in5) this.b;
        int i = in5Var.I - 1;
        in5Var.I = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (ho5 ho5Var : in5Var.K) {
            ho5Var.b();
            i2 += ho5Var.Z.a;
        }
        dcc[] dccVarArr = new dcc[i2];
        int i3 = 0;
        for (ho5 ho5Var2 : in5Var.K) {
            ho5Var2.b();
            int i4 = ho5Var2.Z.a;
            int i5 = 0;
            while (i5 < i4) {
                ho5Var2.b();
                dccVarArr[i3] = ho5Var2.Z.a(i5);
                i5++;
                i3++;
            }
        }
        in5Var.J = new ecc(dccVarArr);
        in5Var.H.a(in5Var);
    }

    @Override
    public final void w0(db7 db7Var) {
        ((jmb) ((hf8) this.b).r1).f(false);
    }

    public final ArrayList x() {
        String[] split;
        ArrayList arrayList = new ArrayList();
        String string = ((SharedPreferences) this.b).getString("market_search_recent", "");
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split("\n")) {
                if (!TextUtils.isEmpty(str)) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    public final void y(String str) {
        ArrayList x = x();
        boolean z = false;
        for (int size = x.size() - 1; size >= 0; size--) {
            if (((String) x.get(size)).equalsIgnoreCase(str)) {
                x.remove(size);
                z = true;
            }
        }
        if (z) {
            ((SharedPreferences) this.b).edit().putString("market_search_recent", TextUtils.join("\n", x)).apply();
        }
    }

    @Override
    public final void z(int i, int i2) {
        ((lg9) this.b).j(i, i2);
    }

    @Override
    public final void A() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void reset() {
    }

    @Override
    public final void P1(uo7 uo7Var) {
    }

    @Override
    public final void b(fy7 fy7Var) {
    }

    public xl4(byte b) {
        this.a = b;
        switch (b) {
            case 21:
                this.b = new v68();
                return;
            default:
                this.b = new ArrayList();
                return;
        }
    }

    public xl4(MediaInfo mediaInfo) {
        this.a = (byte) 19;
        m07 m07Var = new m07(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = m07Var;
        } else {
            ji6.j("media cannot be null.");
            throw null;
        }
    }

    public xl4(JSONObject jSONObject) {
        this.a = (byte) 19;
        this.b = new m07(jSONObject);
    }

    public xl4(int i) {
        this.a = (byte) 5;
        this.b = oj7.s1(i).a4;
    }

    public xl4(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 4;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    public xl4(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 10;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new tw5(uri, clipDescription, uri2);
        } else {
            this.b = new lp3(uri, clipDescription, uri2, (byte) 12);
        }
    }

    public xl4(Context context, Uri uri) {
        this.a = (byte) 2;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public xl4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
