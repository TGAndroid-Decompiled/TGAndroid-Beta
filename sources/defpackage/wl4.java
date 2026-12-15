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
public final class wl4 implements iz7, or4, u9, le6, hha, gz4, kr6, r7a, o4a, tob, yb1, d49, um8, v63, yh8, zoc, h31 {
    public final byte a;
    public final Object b;

    public wl4(Context context, u37 u37Var) {
        this.a = (byte) 18;
        t37 t37Var = ((k37) u37Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new dv6(context, t37Var);
        } else {
            this.b = new dv6(context, t37Var);
        }
    }

    @Override
    public final void A2(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wl4.A2(java.lang.Object):void");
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
            lj7.s1(((es7) this.b).a).a2().a(c, null, new jn0((byte) 18));
        } else {
            bm.f3(new kn6((byte) 6));
        }
    }

    @Override
    public final void O0() {
        zg8 zg8Var = ((ah8) this.b).a;
        if (zg8Var != null) {
            ((kj8) zg8Var).a.f0.invalidate();
        }
    }

    @Override
    public final to6 S0() {
        return null;
    }

    @Override
    public final boolean T1(int i) {
        return true;
    }

    @Override
    public final void c(iha ihaVar) {
        eo5 eo5Var = (eo5) ihaVar;
        fn5 fn5Var = (fn5) this.b;
        fn5Var.H.c(fn5Var);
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
        hi8 hi8Var = (hi8) this.b;
        hi8Var.a.d0();
        hi8Var.b.d0();
    }

    @Override
    public final Object e(Object obj, Object obj2) {
        return ((cw4) this.b).apply(obj2);
    }

    @Override
    public final void e2(int i, int i2) {
        ((ig9) this.b).n(i, i2, null);
    }

    @Override
    public final void f() {
        ((ux7) this.b).a();
    }

    @Override
    public final void g(Object obj) {
        t9 t9Var = (t9) obj;
        hu4 hu4Var = (hu4) this.b;
        du4 du4Var = (du4) hu4Var.F.pollLast();
        if (du4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = du4Var.a;
        int i = du4Var.b;
        dt4 x = hu4Var.c.x(str);
        if (x == null) {
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
            return;
        }
        x.x(i, t9Var.a, t9Var.b);
    }

    @Override
    public final void g2(boolean z) {
        zg8 zg8Var = ((ah8) this.b).a;
        if (zg8Var != null) {
            ((kj8) zg8Var).b(z);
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
    public final void h(ab7 ab7Var) {
        ((emb) ((ef8) this.b).r1).f(true);
    }

    @Override
    public final boolean h0(String str, rb1 rb1Var) {
        return false;
    }

    public final j07 i() {
        j07 j07Var = (j07) this.b;
        if (j07Var.a != null) {
            if (!Double.isNaN(j07Var.d) && j07Var.d < 0.0d) {
                gi6.j("startTime cannot be negative or NaN.");
                return null;
            } else if (!Double.isNaN(j07Var.e)) {
                if (!Double.isNaN(j07Var.f) && j07Var.f >= 0.0d) {
                    return j07Var;
                }
                gi6.j("preloadTime cannot be negative or Nan.");
                return null;
            } else {
                gi6.j("playbackDuration cannot be NaN.");
                return null;
            }
        }
        gi6.j("media cannot be null.");
        return null;
    }

    @Override
    public final void invalidate() {
        ((PhotoViewer) this.b).f0.invalidate();
    }

    @Override
    public final job j(int i, int i2, byte[] bArr) {
        return ps9.c(this, bArr, i2);
    }

    @Override
    public final void k(boolean r9, float r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wl4.k(boolean, float):void");
    }

    @Override
    public final void l(i31 i31Var, s21 s21Var, ct0 ct0Var, p62 p62Var) {
        ((qm8) this.b).g(true, s21Var, ct0Var, p62Var);
    }

    @Override
    public final void l1(int i, int i2) {
        ((ig9) this.b).q(i, i2);
    }

    @Override
    public final void l2(ArrayList arrayList) {
        w77 w77Var = (w77) this.b;
        String str = w77Var.a0;
        if (str != null) {
            w77Var.U(str, w77Var.d0, w77Var.e0, w77Var.c0, w77Var.b0);
        }
    }

    @Override
    public final void m(byte[] bArr, int i, int i2, sob sobVar, ew2 ew2Var) {
        boolean z;
        h73 a;
        boolean z2;
        s68 s68Var = (s68) this.b;
        s68Var.L(i2 + i, bArr);
        s68Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (s68Var.a() > 0) {
            if (s68Var.a() >= 8) {
                z = true;
            } else {
                z = false;
            }
            k7f.e("Incomplete Mp4Webvtt Top Level box header found.", z);
            int m = s68Var.m() - 8;
            if (s68Var.m() == 1987343459) {
                CharSequence charSequence = null;
                g73 g73Var = null;
                while (m > 0) {
                    if (m >= 8) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    k7f.e("Incomplete vtt cue box header found.", z2);
                    int m2 = s68Var.m();
                    int m3 = s68Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = s68Var.a;
                    int i4 = s68Var.b;
                    String str = nmc.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    s68Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        sad sadVar = new sad();
                        tad.e(str2, sadVar);
                        g73Var = sadVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = tad.f(null, str2.trim(), Collections.EMPTY_LIST);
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
                    Pattern pattern = tad.a;
                    sad sadVar2 = new sad();
                    sadVar2.c = charSequence;
                    a = sadVar2.a().a();
                }
                arrayList.add(a);
            } else {
                s68Var.O(m);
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
        ((hi8) this.b).n0(str);
    }

    @Override
    public final void o(i31 i31Var, s21 s21Var, t21 t21Var, dx dxVar) {
        ((qm8) this.b).g(false, s21Var, t21Var, dxVar);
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
        ((ig9) this.b).p(i, i2);
    }

    @Override
    public final void q1(boolean z) {
        ((ah8) this.b).c.setAspectLock(z);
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
        zg8 zg8Var = ((ah8) this.b).a;
        if (zg8Var != null) {
            PhotoViewer photoViewer = ((kj8) zg8Var).a;
            if (photoViewer.d2 == 1) {
                photoViewer.H2 = true;
                photoViewer.B2();
            }
        }
    }

    @Override
    public final void s(int i) {
        ((w77) this.b).f();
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
            h36 h36Var = (h36) this.b;
            n36 n36Var = new n36(stringWriter, h36Var.a, h36Var.b, h36Var.c, h36Var.d);
            n36Var.h(obj);
            n36Var.j();
            n36Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    @Override
    public final to6 u1() {
        return null;
    }

    public final ClipDescription v() {
        return ((rw5) this.b).getDescription();
    }

    public final void w() {
        eo5[] eo5VarArr;
        eo5[] eo5VarArr2;
        fn5 fn5Var = (fn5) this.b;
        int i = fn5Var.I - 1;
        fn5Var.I = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (eo5 eo5Var : fn5Var.K) {
            eo5Var.b();
            i2 += eo5Var.Z.a;
        }
        zbc[] zbcVarArr = new zbc[i2];
        int i3 = 0;
        for (eo5 eo5Var2 : fn5Var.K) {
            eo5Var2.b();
            int i4 = eo5Var2.Z.a;
            int i5 = 0;
            while (i5 < i4) {
                eo5Var2.b();
                zbcVarArr[i3] = eo5Var2.Z.a(i5);
                i5++;
                i3++;
            }
        }
        fn5Var.J = new acc(zbcVarArr);
        fn5Var.H.a(fn5Var);
    }

    @Override
    public final void w0(ab7 ab7Var) {
        ((emb) ((ef8) this.b).r1).f(false);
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
        ((ig9) this.b).j(i, i2);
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
    public final void P1(ro7 ro7Var) {
    }

    @Override
    public final void b(cy7 cy7Var) {
    }

    public wl4(byte b) {
        this.a = b;
        switch (b) {
            case 21:
                this.b = new s68();
                return;
            default:
                this.b = new ArrayList();
                return;
        }
    }

    public wl4(MediaInfo mediaInfo) {
        this.a = (byte) 19;
        j07 j07Var = new j07(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = j07Var;
        } else {
            gi6.j("media cannot be null.");
            throw null;
        }
    }

    public wl4(JSONObject jSONObject) {
        this.a = (byte) 19;
        this.b = new j07(jSONObject);
    }

    public wl4(int i) {
        this.a = (byte) 5;
        this.b = lj7.s1(i).a4;
    }

    public wl4(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 4;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    public wl4(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 10;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new qw5(uri, clipDescription, uri2);
        } else {
            this.b = new lp3(uri, clipDescription, uri2, (byte) 12);
        }
    }

    public wl4(Context context, Uri uri) {
        this.a = (byte) 2;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public wl4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
