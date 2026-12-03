package defpackage;

import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.location.Location;
import android.os.Build;
import android.os.Parcel;
import android.text.Editable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class yt8 implements zl0, dib, wmc, b4a, pj, sk9, ml9, pja, lw7, klc, zca, sna, j83, kqa, hkb, e4a, uoc, WebMessageListenerBoundaryInterface, cf9 {
    public final byte a;
    public Object b;

    public yt8(View view) {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT >= 30) {
            ?? yc9Var = new yc9(view, (byte) 10);
            yc9Var.c = view;
            this.b = yc9Var;
            return;
        }
        this.b = new yc9(view, (byte) 10);
    }

    @Override
    public final int A() {
        return ((ad9) this.b).C();
    }

    @Override
    public final boolean B(int i) {
        ooc oocVar = ((woc) this.b).M;
        if (oocVar == null) {
            return false;
        }
        return oocVar.c(i);
    }

    @Override
    public final float B0() {
        return -1.0f;
    }

    @Override
    public final void B1() {
        mo9 mo9Var = ((oo9) this.b).H;
        if (mo9Var != null) {
            xn9 xn9Var = ((tn9) mo9Var).a;
            lm9 lm9Var = xn9Var.R3;
            if (lm9Var != null) {
                lm9Var.g();
            }
            xn9Var.p3.onContentChanged();
        }
    }

    @Override
    public final void C(long j, int i, wa8 wa8Var) {
        int i2 = ProfileStoriesView.t0;
        ((uv8) this.b).f(true, false);
        wa8Var.run();
    }

    @Override
    public final boolean D() {
        switch (this.a) {
            case 11:
                if (pl.E3()) {
                    ((ow9) this.b).J.k(0L, 33, null, null, null, null);
                }
                return true;
            default:
                ((StickersActivity) this.b).e0();
                return true;
        }
    }

    @Override
    public final void E() {
        dda ddaVar = (dda) this.b;
        HashMap hashMap = ddaVar.n;
        ddaVar.getNotificationCenter().k(es7.R0, new HashMap(hashMap));
        hashMap.clear();
    }

    @Override
    public final zrb E0() {
        mo9 mo9Var = ((oo9) this.b).H;
        if (mo9Var != null) {
            return ((tn9) mo9Var).a.getTextSelectionHelper();
        }
        return null;
    }

    @Override
    public final boolean F(nl9 nl9Var) {
        return false;
    }

    @Override
    public final boolean H() {
        return true;
    }

    @Override
    public final void I() {
        ((dy5) this.b).k();
    }

    @Override
    public final a8 J(String str) {
        a8 g = ((dy5) this.b).g();
        g.setText(str);
        return g;
    }

    @Override
    public final int K() {
        ad9 ad9Var = (ad9) this.b;
        return ad9Var.m - ad9Var.D();
    }

    @Override
    public final void L(ArrayList arrayList) {
        ooc oocVar = ((woc) this.b).M;
        if (oocVar == null) {
            return;
        }
        oocVar.a(arrayList);
    }

    @Override
    public final void L0(CharSequence charSequence) {
        mo9 mo9Var = ((oo9) this.b).H;
        if (mo9Var != null) {
            tn9 tn9Var = (tn9) mo9Var;
            if (charSequence != null && charSequence.length() > 0) {
                tn9Var.a.B4(charSequence.toString());
            }
        }
    }

    @Override
    public final void N(Location location) {
        dda ddaVar = (dda) this.b;
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeo.geo = tL_geoPoint;
        tL_geoPoint.lat = pl.c0(location.getLatitude());
        tL_messageMediaGeo.geo._long = pl.c0(location.getLongitude());
        HashMap hashMap = ddaVar.n;
        for (Map.Entry entry : hashMap.entrySet()) {
            u87 u87Var = (u87) entry.getValue();
            ddaVar.q0(bda.d(tL_messageMediaGeo, u87.B0(u87Var.k), u87Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    @Override
    public final void O(Editable editable) {
        ((zq9) this.b).g();
    }

    @Override
    public final void P(nl9 nl9Var) {
        kl0 kl0Var;
        zq9 zq9Var = (zq9) this.b;
        xq9 xq9Var = zq9Var.s;
        if (xq9Var != null && (kl0Var = zq9Var.a) != null) {
            xn9 xn9Var = ((en9) xq9Var).a;
            ArrayList arrayList = xn9Var.t3;
            long j = kl0Var.t;
            if (j != 0) {
                int i = -1;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (((kl0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                        i = i2;
                    }
                }
                if (i >= 0) {
                    lm9 lm9Var = xn9Var.R3;
                    if (lm9Var != null) {
                        lm9Var.d();
                    }
                    kl0 kl0Var2 = new kl0(new TL_iv.pageBlockParagraph(), 0, 0);
                    ArrayList arrayList2 = kl0Var.k;
                    ArrayList arrayList3 = kl0Var2.k;
                    arrayList3.addAll(arrayList2);
                    if (!arrayList3.isEmpty()) {
                        en4.v(1, arrayList3);
                    }
                    arrayList.add(i + 1, kl0Var2);
                    xn9Var.A4();
                    xn9Var.g3.O(false);
                    lm9 lm9Var2 = xn9Var.R3;
                    if (lm9Var2 != null) {
                        lm9Var2.h();
                    }
                    xn9Var.post(new sm9(xn9Var, kl0Var2, (byte) 26));
                }
            }
        }
    }

    @Override
    public final long Q() {
        return 0L;
    }

    @Override
    public final int Q1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        mm0 mm0Var = profileActivity.M5;
        return wtb.p1(profileActivity.f2(), mm0Var.a(mm0Var.e));
    }

    @Override
    public final View R(int i) {
        return ((ad9) this.b).q(i);
    }

    @Override
    public final boolean S(boolean z) {
        return false;
    }

    @Override
    public final yrb S0() {
        return (oo9) this.b;
    }

    @Override
    public final int T(View view) {
        return ad9.x(view) + ((ViewGroup.MarginLayoutParams) ((bd9) view.getLayoutParams())).rightMargin;
    }

    @Override
    public final int V() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        mm0 mm0Var = profileActivity.M5;
        return mo2.f(profileActivity.f2(), 553648127, mm0Var.a(mm0Var.c));
    }

    @Override
    public final long W(long j) {
        return 1L;
    }

    @Override
    public final a8 X(int i, Runnable runnable, String str, boolean z, boolean z2) {
        dy5 dy5Var = (dy5) this.b;
        int A = dy5Var.A();
        dy5Var.b(i, str, new tv6(runnable, z2, dy5Var, (byte) 22), z);
        View z3 = dy5Var.z(A);
        if (z3 instanceof a8) {
            return (a8) z3;
        }
        return null;
    }

    @Override
    public final long Y(long j, long j2) {
        return 1L;
    }

    @Override
    public final kl0 Y0() {
        return ((oo9) this.b).a;
    }

    public final void Z() {
        xf9 xf9Var = ((zf9) this.b).d;
        if (xf9Var != null) {
            wf9 wf9Var = xf9Var.s;
            if (wf9Var != null) {
                xf9Var.cancelRunnable(wf9Var);
                xf9Var.s = null;
            }
            wf9 wf9Var2 = new wf9(xf9Var, (byte) 2);
            xf9Var.s = wf9Var2;
            xf9Var.postRunnable(wf9Var2, 1L);
        }
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        woc wocVar = (woc) this.b;
        View[] viewArr = wocVar.e;
        if (i == 0) {
            if (viewArr[1] != null) {
                wocVar.F();
                wocVar.h.put(wocVar.f[1], viewArr[1]);
                wocVar.removeView(viewArr[1]);
                wocVar.E(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            wocVar.z(wocVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (wocVar.E) {
            wocVar.E(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            View view2 = viewArr[0];
            wocVar.E(view2, (-view2.getMeasuredWidth()) * f);
        } else {
            wocVar.E(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            View view3 = viewArr[0];
            wocVar.E(view3, view3.getMeasuredWidth() * f);
        }
        wocVar.w(false);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        ied iedVar = (ied) ((qed) obj).k();
        Parcel c = iedVar.c();
        mdd.b(c, (gqb) this.b);
        try {
            iedVar.b.transact(1, c, null, 1);
            c.recycle();
            taskCompletionSource.setResult(null);
        } catch (Throwable th) {
            c.recycle();
            throw th;
        }
    }

    @Override
    public final boolean b() {
        woc wocVar = (woc) this.b;
        if (!wocVar.y && !wocVar.I) {
            return true;
        }
        return false;
    }

    public final uga b0(JSONObject jSONObject) {
        lha hl2Var;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            hl2Var = new wgf((byte) 17);
        } else {
            hl2Var = new hl2((byte) 26);
        }
        return hl2Var.t0((qaf) this.b, jSONObject);
    }

    @Override
    public final void c(int i, boolean z) {
        woc wocVar = (woc) this.b;
        wocVar.E = z;
        wocVar.d = i;
        wocVar.J(1);
        wocVar.y(i, z);
        View[] viewArr = wocVar.e;
        int i2 = 0;
        View view = viewArr[0];
        if (view != null) {
            i2 = view.getMeasuredWidth();
        }
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                wocVar.E(view2, i2);
            } else {
                wocVar.E(view2, -i2);
            }
        }
    }

    public final void c0(pd9 pd9Var, w59 w59Var, w59 w59Var2) {
        int i;
        int i2;
        boolean z;
        pd9 U;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(pd9Var);
        recyclerView.h(pd9Var);
        pd9Var.q(false);
        sra sraVar = (sra) recyclerView.d0;
        sraVar.getClass();
        int i4 = w59Var.b;
        int i5 = w59Var.c;
        View view = pd9Var.a;
        if (w59Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = w59Var2.b;
            i = w59Var2.c;
            i2 = i6;
        }
        if (!pd9Var.j() && (i4 != i2 || i5 != i)) {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = sraVar.r(pd9Var, w59Var, i4, i5, i2, i);
        } else {
            int i7 = pd9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (U = recyclerView.U(childAt)) != null && !U.j() && (i3 = U.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            pd9Var.i = (pd9Var.h - i8) + (i8 * 1000);
            sraVar.s(pd9Var, w59Var);
            z = true;
        }
        if (z) {
            recyclerView.p0();
        }
    }

    @Override
    public final void d() {
        ((woc) this.b).p();
    }

    @Override
    public final float d0() {
        int h;
        switch (this.a) {
            case 19:
                h = dh0.h(((f5b) this.b).c0);
                break;
            default:
                h = dh0.h(((pnb) this.b).c0);
                break;
        }
        return a10.d(9.66f, h, 0);
    }

    @Override
    public final boolean d1() {
        mo9 mo9Var = ((oo9) this.b).H;
        if (mo9Var != null && ((tn9) mo9Var).a.c5()) {
            return true;
        }
        return false;
    }

    @Override
    public final void e(nl9 nl9Var) {
        switch (this.a) {
            case 9:
                mo9 mo9Var = ((oo9) this.b).H;
                if (mo9Var != null) {
                    xn9 xn9Var = ((tn9) mo9Var).a;
                    xn9Var.p4(nl9Var);
                    xn9Var.p3.g(nl9Var, true);
                    return;
                }
                return;
            default:
                xq9 xq9Var = ((zq9) this.b).s;
                if (xq9Var != null) {
                    xn9 xn9Var2 = ((en9) xq9Var).a;
                    xn9Var2.p4(nl9Var);
                    xn9Var2.p3.g(nl9Var, true);
                    return;
                }
                return;
        }
    }

    public final void e0(pd9 pd9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        ad9 ad9Var = recyclerView.y;
        View view = pd9Var.a;
        ej2 ej2Var = recyclerView.b;
        p17 p17Var = ad9Var.a;
        gw8 gw8Var = (gw8) p17Var.b;
        int indexOfChild = ((RecyclerView) gw8Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((pi2) p17Var.c).A(indexOfChild)) {
                p17Var.C0(view);
            }
            gw8Var.V(indexOfChild);
        }
        ej2Var.h(view);
    }

    @Override
    public final long f(long j) {
        return 0L;
    }

    @Override
    public final void f2() {
        mo9 mo9Var = ((oo9) this.b).H;
        if (mo9Var != null) {
            ((tn9) mo9Var).a.d4();
        }
    }

    @Override
    public final void g(float f) {
        ik9 ik9Var = (ik9) this.b;
        u87 u87Var = ik9Var.Q;
        if (u87Var == null) {
            return;
        }
        u87Var.b0 = f;
        MediaController.z().k0(ik9Var.Q, f);
    }

    @Override
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override
    public final String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final int h0() {
        switch (this.a) {
            case 19:
                return ((f5b) this.b).d0;
            default:
                return ((pnb) this.b).d0;
        }
    }

    @Override
    public final void i(float f) {
        u87 u87Var = ((ik9) this.b).Q;
        if (u87Var == null) {
            return;
        }
        u87Var.b0 = f;
    }

    @Override
    public final int i0() {
        return 0;
    }

    @Override
    public final long l(long j, long j2) {
        return 0L;
    }

    @Override
    public final boolean m(long j, int i, int i2, int i3, eib eibVar) {
        ImageReceiver imageReceiver;
        s09 s09Var;
        s09 s09Var2;
        s09 s09Var3;
        s09 s09Var4;
        eibVar.b = null;
        eibVar.c = null;
        uv8 uv8Var = (uv8) this.b;
        rv8 rv8Var = uv8Var.h;
        ArrayList arrayList = uv8Var.x;
        if (uv8Var.O < 0.2f) {
            eibVar.b = rv8Var.getImageReceiver();
            eibVar.c = null;
            eibVar.a = rv8Var;
            eibVar.h = 0.0f;
            eibVar.i = pl.q.y;
            eibVar.g = (View) uv8Var.getParent();
            eibVar.d = uv8Var.E;
            eibVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 < arrayList.size()) {
                s09 s09Var5 = (s09) arrayList.get(i4);
                if (s09Var5.e >= 1.0f && s09Var5.a == i2) {
                    int i5 = i4 - 1;
                    if (i5 >= 0) {
                        s09Var3 = (s09) arrayList.get(i5);
                    } else {
                        s09Var3 = null;
                    }
                    int i6 = i4 - 2;
                    if (i6 >= 0) {
                        s09Var4 = (s09) arrayList.get(i6);
                    } else {
                        s09Var4 = null;
                    }
                    s09 d = ProfileStoriesView.d(s09Var3, s09Var4, s09Var5);
                    imageReceiver = s09Var5.b;
                    s09Var2 = d;
                    s09Var = s09Var5;
                } else {
                    i4++;
                }
            } else {
                imageReceiver = null;
                s09Var = null;
                s09Var2 = null;
                break;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        eibVar.c = imageReceiver;
        eibVar.b = null;
        eibVar.a = uv8Var;
        eibVar.h = 0.0f;
        eibVar.i = pl.q.y;
        eibVar.g = (View) uv8Var.getParent();
        if (s09Var != null && s09Var2 != null) {
            eibVar.f = new fh(this, new RectF(s09Var.m), s09Var, new RectF(s09Var2.m), s09Var2);
            return true;
        }
        eibVar.f = null;
        return true;
    }

    @Override
    public final int m0() {
        return 0;
    }

    @Override
    public final float m1() {
        return 0.0f;
    }

    @Override
    public final void n(boolean z, float f) {
        mwb mwbVar = (mwb) this.b;
        mwbVar.n1 = f;
        mwbVar.p1();
    }

    @Override
    public final long o(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override
    public final void o1(int i, int i2) {
        lm9 lm9Var;
        mo9 mo9Var = ((oo9) this.b).H;
        if (mo9Var != null && (lm9Var = ((tn9) mo9Var).a.R3) != null) {
            lm9Var.f(i, i2);
        }
    }

    @Override
    public final void onPostMessage(android.webkit.WebView r8, java.lang.reflect.InvocationHandler r9, android.net.Uri r10, boolean r11, java.lang.reflect.InvocationHandler r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yt8.onPostMessage(android.webkit.WebView, java.lang.reflect.InvocationHandler, android.net.Uri, boolean, java.lang.reflect.InvocationHandler):void");
    }

    @Override
    public final void onRenderedFirstFrame() {
        pl.e3(new d1a(this, (byte) 7));
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        v3a v3aVar = (v3a) this.b;
        if (i == 4) {
            v3aVar.dismiss();
            return;
        }
        pl.r(v3aVar.a0);
        pl.f3(v3aVar.a0, 16L);
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        switch (this.a) {
            case 12:
                gu5 I0 = pl.I0(d9dVar, false);
                wz9 wz9Var = (wz9) this.b;
                wz9Var.w.setPadding(I0.a, I0.b, I0.c, I0.d);
                wz9Var.s.requestLayout();
                return d9d.b;
            default:
                izb izbVar = (izb) this.b;
                gu5 g = d9dVar.a.g(519);
                izbVar.n = g;
                izbVar.c.setPadding(g.a, g.b, g.c, g.d);
                izbVar.b.requestLayout();
                return d9d.b;
        }
    }

    @Override
    public final int p1() {
        return 0;
    }

    @Override
    public final void q() {
        oo9 oo9Var = (oo9) this.b;
        mo9 mo9Var = oo9Var.H;
        if (mo9Var != null) {
            ((tn9) mo9Var).a.a4(oo9Var.a);
        }
    }

    @Override
    public final int r(View view) {
        return ad9.w(view) - ((ViewGroup.MarginLayoutParams) ((bd9) view.getLayoutParams())).leftMargin;
    }

    @Override
    public final void s(nl9 nl9Var, int i, int i2) {
        xq9 xq9Var;
        zrb textSelectionHelper;
        zq9 zq9Var = (zq9) this.b;
        if (!zq9Var.x && i != i2 && (xq9Var = zq9Var.s) != null && (textSelectionHelper = ((en9) xq9Var).a.getTextSelectionHelper()) != null) {
            nl9Var.post(new g01(this, nl9Var, i2, textSelectionHelper, i, (byte) 4));
        }
    }

    @Override
    public final void t(boolean z) {
        switch (this.a) {
            case 19:
                f5b f5bVar = (f5b) this.b;
                dn0 dn0Var = f5bVar.Z;
                if (dn0Var != null) {
                    dn0Var.a(z, true);
                }
                w45 w45Var = f5bVar.s;
                if (w45Var != null) {
                    w45Var.invalidate();
                    return;
                }
                return;
            default:
                pnb pnbVar = (pnb) this.b;
                dn0 dn0Var2 = pnbVar.Z;
                if (dn0Var2 != null) {
                    dn0Var2.a(z, true);
                }
                w45 w45Var2 = pnbVar.s;
                if (w45Var2 != null) {
                    w45Var2.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final void u() {
        switch (this.a) {
            case 11:
                return;
            default:
                ((StickersActivity) this.b).e0();
                return;
        }
    }

    @Override
    public final x79 v(long j) {
        return (x79) this.b;
    }

    @Override
    public final int v0() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        mm0 mm0Var = profileActivity.M5;
        return mo2.f(profileActivity.f2(), 352321535, mm0Var.a(mm0Var.d));
    }

    @Override
    public final long w(long j, long j2) {
        return 0L;
    }

    @Override
    public final float x0() {
        return -1.0f;
    }

    @Override
    public final int x1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        mm0 mm0Var = profileActivity.M5;
        return wtb.p1(profileActivity.f2(), mm0Var.a(mm0Var.b));
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        hm9 hm9Var = (hm9) this.b;
        hm9Var.w0(i, i2, z);
        ua7 ua7Var = hm9Var.P0;
        if (ua7Var != null) {
            ua7Var.g();
            hm9Var.P0 = null;
        }
    }

    @Override
    public final boolean z(nl9 nl9Var) {
        return false;
    }

    @Override
    public final void onRenderedFirstFrame(ck ckVar) {
    }

    private final void a0() {
    }

    @Override
    public final void G() {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void M(CharSequence charSequence) {
    }

    @Override
    public final void j(boolean z) {
    }

    @Override
    public final void onSeekFinished(ck ckVar) {
    }

    @Override
    public final void onSeekStarted(ck ckVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public yt8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public yt8(byte b) {
        this.a = b;
        switch (b) {
            case 25:
                return;
            default:
                this.b = new lpf((byte) 17);
                return;
        }
    }

    @Override
    public final long k(long j, long j2) {
        return j2;
    }

    @Override
    public final void onError(mlc mlcVar, Exception exc) {
    }

    @Override
    public final void p(int i, int i2) {
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
