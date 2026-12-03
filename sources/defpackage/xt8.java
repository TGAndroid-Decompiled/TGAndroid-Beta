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
public final class xt8 implements yl0, cib, vmc, a4a, oj, rk9, ll9, oja, kw7, jlc, yca, rna, i83, jqa, gkb, d4a, toc, WebMessageListenerBoundaryInterface, bf9 {
    public final byte a;
    public Object b;

    public xt8(View view) {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT >= 30) {
            ?? xc9Var = new xc9(view, (byte) 10);
            xc9Var.c = view;
            this.b = xc9Var;
            return;
        }
        this.b = new xc9(view, (byte) 10);
    }

    @Override
    public final int A() {
        return ((zc9) this.b).C();
    }

    @Override
    public final boolean B(int i) {
        noc nocVar = ((voc) this.b).M;
        if (nocVar == null) {
            return false;
        }
        return nocVar.c(i);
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
            km9 km9Var = xn9Var.R3;
            if (km9Var != null) {
                km9Var.g();
            }
            xn9Var.p3.onContentChanged();
        }
    }

    @Override
    public final void C(long j, int i, va8 va8Var) {
        int i2 = ProfileStoriesView.t0;
        ((tv8) this.b).f(true, false);
        va8Var.run();
    }

    @Override
    public final boolean D() {
        switch (this.a) {
            case 11:
                if (ol.D3()) {
                    ((nw9) this.b).J.k(0L, 33, null, null, null, null);
                }
                return true;
            default:
                ((StickersActivity) this.b).e0();
                return true;
        }
    }

    @Override
    public final void E() {
        cda cdaVar = (cda) this.b;
        HashMap hashMap = cdaVar.n;
        cdaVar.getNotificationCenter().k(ds7.R0, new HashMap(hashMap));
        hashMap.clear();
    }

    @Override
    public final yrb E0() {
        mo9 mo9Var = ((oo9) this.b).H;
        if (mo9Var != null) {
            return ((tn9) mo9Var).a.getTextSelectionHelper();
        }
        return null;
    }

    @Override
    public final boolean F(ml9 ml9Var) {
        return false;
    }

    @Override
    public final boolean H() {
        return true;
    }

    @Override
    public final void I() {
        ((by5) this.b).k();
    }

    @Override
    public final a8 J(String str) {
        a8 g = ((by5) this.b).g();
        g.setText(str);
        return g;
    }

    @Override
    public final int K() {
        zc9 zc9Var = (zc9) this.b;
        return zc9Var.m - zc9Var.D();
    }

    @Override
    public final void L(ArrayList arrayList) {
        noc nocVar = ((voc) this.b).M;
        if (nocVar == null) {
            return;
        }
        nocVar.a(arrayList);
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
        cda cdaVar = (cda) this.b;
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeo.geo = tL_geoPoint;
        tL_geoPoint.lat = ol.c0(location.getLatitude());
        tL_messageMediaGeo.geo._long = ol.c0(location.getLongitude());
        HashMap hashMap = cdaVar.n;
        for (Map.Entry entry : hashMap.entrySet()) {
            s87 s87Var = (s87) entry.getValue();
            cdaVar.q0(ada.d(tL_messageMediaGeo, s87.B0(s87Var.k), s87Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    @Override
    public final void O(Editable editable) {
        ((yq9) this.b).g();
    }

    @Override
    public final void P(ml9 ml9Var) {
        jl0 jl0Var;
        yq9 yq9Var = (yq9) this.b;
        wq9 wq9Var = yq9Var.s;
        if (wq9Var != null && (jl0Var = yq9Var.a) != null) {
            xn9 xn9Var = ((en9) wq9Var).a;
            ArrayList arrayList = xn9Var.t3;
            long j = jl0Var.t;
            if (j != 0) {
                int i = -1;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (((jl0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                        i = i2;
                    }
                }
                if (i >= 0) {
                    km9 km9Var = xn9Var.R3;
                    if (km9Var != null) {
                        km9Var.d();
                    }
                    jl0 jl0Var2 = new jl0(new TL_iv.pageBlockParagraph(), 0, 0);
                    ArrayList arrayList2 = jl0Var.k;
                    ArrayList arrayList3 = jl0Var2.k;
                    arrayList3.addAll(arrayList2);
                    if (!arrayList3.isEmpty()) {
                        ig4.v(1, arrayList3);
                    }
                    arrayList.add(i + 1, jl0Var2);
                    xn9Var.A4();
                    xn9Var.g3.O(false);
                    km9 km9Var2 = xn9Var.R3;
                    if (km9Var2 != null) {
                        km9Var2.h();
                    }
                    xn9Var.post(new rm9(xn9Var, jl0Var2, (byte) 26));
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
        lm0 lm0Var = profileActivity.M5;
        return wtb.p1(profileActivity.f2(), lm0Var.a(lm0Var.e));
    }

    @Override
    public final View R(int i) {
        return ((zc9) this.b).q(i);
    }

    @Override
    public final boolean S(boolean z) {
        return false;
    }

    @Override
    public final xrb S0() {
        return (oo9) this.b;
    }

    @Override
    public final int T(View view) {
        return zc9.x(view) + ((ViewGroup.MarginLayoutParams) ((ad9) view.getLayoutParams())).rightMargin;
    }

    @Override
    public final int V() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        lm0 lm0Var = profileActivity.M5;
        return lo2.f(profileActivity.f2(), 553648127, lm0Var.a(lm0Var.c));
    }

    @Override
    public final long W(long j) {
        return 1L;
    }

    @Override
    public final a8 X(int i, Runnable runnable, String str, boolean z, boolean z2) {
        by5 by5Var = (by5) this.b;
        int A = by5Var.A();
        by5Var.b(i, str, new rv6(runnable, z2, by5Var, (byte) 22), z);
        View z3 = by5Var.z(A);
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
    public final jl0 Y0() {
        return ((oo9) this.b).a;
    }

    public final void Z() {
        wf9 wf9Var = ((yf9) this.b).d;
        if (wf9Var != null) {
            vf9 vf9Var = wf9Var.s;
            if (vf9Var != null) {
                wf9Var.cancelRunnable(vf9Var);
                wf9Var.s = null;
            }
            vf9 vf9Var2 = new vf9(wf9Var, (byte) 2);
            wf9Var.s = vf9Var2;
            wf9Var.postRunnable(vf9Var2, 1L);
        }
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        voc vocVar = (voc) this.b;
        View[] viewArr = vocVar.e;
        if (i == 0) {
            if (viewArr[1] != null) {
                vocVar.F();
                vocVar.h.put(vocVar.f[1], viewArr[1]);
                vocVar.removeView(viewArr[1]);
                vocVar.E(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            vocVar.z(vocVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (vocVar.E) {
            vocVar.E(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            View view2 = viewArr[0];
            vocVar.E(view2, (-view2.getMeasuredWidth()) * f);
        } else {
            vocVar.E(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            View view3 = viewArr[0];
            vocVar.E(view3, view3.getMeasuredWidth() * f);
        }
        vocVar.w(false);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        ied iedVar = (ied) ((qed) obj).k();
        Parcel c = iedVar.c();
        mdd.b(c, (fqb) this.b);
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
        voc vocVar = (voc) this.b;
        if (!vocVar.y && !vocVar.I) {
            return true;
        }
        return false;
    }

    public final tga b0(JSONObject jSONObject) {
        kha gl2Var;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            gl2Var = new wgf((byte) 17);
        } else {
            gl2Var = new gl2((byte) 26);
        }
        return gl2Var.t0((qaf) this.b, jSONObject);
    }

    @Override
    public final void c(int i, boolean z) {
        voc vocVar = (voc) this.b;
        vocVar.E = z;
        vocVar.d = i;
        vocVar.J(1);
        vocVar.y(i, z);
        View[] viewArr = vocVar.e;
        int i2 = 0;
        View view = viewArr[0];
        if (view != null) {
            i2 = view.getMeasuredWidth();
        }
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                vocVar.E(view2, i2);
            } else {
                vocVar.E(view2, -i2);
            }
        }
    }

    public final void c0(od9 od9Var, v59 v59Var, v59 v59Var2) {
        int i;
        int i2;
        boolean z;
        od9 U;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(od9Var);
        recyclerView.h(od9Var);
        od9Var.q(false);
        rra rraVar = (rra) recyclerView.d0;
        rraVar.getClass();
        int i4 = v59Var.b;
        int i5 = v59Var.c;
        View view = od9Var.a;
        if (v59Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = v59Var2.b;
            i = v59Var2.c;
            i2 = i6;
        }
        if (!od9Var.j() && (i4 != i2 || i5 != i)) {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = rraVar.r(od9Var, v59Var, i4, i5, i2, i);
        } else {
            int i7 = od9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (U = recyclerView.U(childAt)) != null && !U.j() && (i3 = U.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            od9Var.i = (od9Var.h - i8) + (i8 * 1000);
            rraVar.s(od9Var, v59Var);
            z = true;
        }
        if (z) {
            recyclerView.p0();
        }
    }

    @Override
    public final void d() {
        ((voc) this.b).p();
    }

    @Override
    public final float d0() {
        int h;
        switch (this.a) {
            case 19:
                h = ch0.h(((e5b) this.b).c0);
                break;
            default:
                h = ch0.h(((onb) this.b).c0);
                break;
        }
        return z00.d(9.66f, h, 0);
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
    public final void e(ml9 ml9Var) {
        switch (this.a) {
            case 9:
                mo9 mo9Var = ((oo9) this.b).H;
                if (mo9Var != null) {
                    xn9 xn9Var = ((tn9) mo9Var).a;
                    xn9Var.p4(ml9Var);
                    xn9Var.p3.g(ml9Var, true);
                    return;
                }
                return;
            default:
                wq9 wq9Var = ((yq9) this.b).s;
                if (wq9Var != null) {
                    xn9 xn9Var2 = ((en9) wq9Var).a;
                    xn9Var2.p4(ml9Var);
                    xn9Var2.p3.g(ml9Var, true);
                    return;
                }
                return;
        }
    }

    public final void e0(od9 od9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        zc9 zc9Var = recyclerView.y;
        View view = od9Var.a;
        dj2 dj2Var = recyclerView.b;
        n17 n17Var = zc9Var.a;
        fw8 fw8Var = (fw8) n17Var.b;
        int indexOfChild = ((RecyclerView) fw8Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((oi2) n17Var.c).A(indexOfChild)) {
                n17Var.C0(view);
            }
            fw8Var.V(indexOfChild);
        }
        dj2Var.h(view);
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
        hk9 hk9Var = (hk9) this.b;
        s87 s87Var = hk9Var.Q;
        if (s87Var == null) {
            return;
        }
        s87Var.b0 = f;
        MediaController.y().j0(hk9Var.Q, f);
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
                return ((e5b) this.b).d0;
            default:
                return ((onb) this.b).d0;
        }
    }

    @Override
    public final void i(float f) {
        s87 s87Var = ((hk9) this.b).Q;
        if (s87Var == null) {
            return;
        }
        s87Var.b0 = f;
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
    public final boolean m(long j, int i, int i2, int i3, dib dibVar) {
        ImageReceiver imageReceiver;
        r09 r09Var;
        r09 r09Var2;
        r09 r09Var3;
        r09 r09Var4;
        dibVar.b = null;
        dibVar.c = null;
        tv8 tv8Var = (tv8) this.b;
        qv8 qv8Var = tv8Var.h;
        ArrayList arrayList = tv8Var.x;
        if (tv8Var.O < 0.2f) {
            dibVar.b = qv8Var.getImageReceiver();
            dibVar.c = null;
            dibVar.a = qv8Var;
            dibVar.h = 0.0f;
            dibVar.i = ol.q.y;
            dibVar.g = (View) tv8Var.getParent();
            dibVar.d = tv8Var.E;
            dibVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 < arrayList.size()) {
                r09 r09Var5 = (r09) arrayList.get(i4);
                if (r09Var5.e >= 1.0f && r09Var5.a == i2) {
                    int i5 = i4 - 1;
                    if (i5 >= 0) {
                        r09Var3 = (r09) arrayList.get(i5);
                    } else {
                        r09Var3 = null;
                    }
                    int i6 = i4 - 2;
                    if (i6 >= 0) {
                        r09Var4 = (r09) arrayList.get(i6);
                    } else {
                        r09Var4 = null;
                    }
                    r09 d = ProfileStoriesView.d(r09Var3, r09Var4, r09Var5);
                    imageReceiver = r09Var5.b;
                    r09Var2 = d;
                    r09Var = r09Var5;
                } else {
                    i4++;
                }
            } else {
                imageReceiver = null;
                r09Var = null;
                r09Var2 = null;
                break;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        dibVar.c = imageReceiver;
        dibVar.b = null;
        dibVar.a = tv8Var;
        dibVar.h = 0.0f;
        dibVar.i = ol.q.y;
        dibVar.g = (View) tv8Var.getParent();
        if (r09Var != null && r09Var2 != null) {
            dibVar.f = new eh(this, new RectF(r09Var.m), r09Var, new RectF(r09Var2.m), r09Var2);
            return true;
        }
        dibVar.f = null;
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
        km9 km9Var;
        mo9 mo9Var = ((oo9) this.b).H;
        if (mo9Var != null && (km9Var = ((tn9) mo9Var).a.R3) != null) {
            km9Var.f(i, i2);
        }
    }

    @Override
    public final void onPostMessage(android.webkit.WebView r8, java.lang.reflect.InvocationHandler r9, android.net.Uri r10, boolean r11, java.lang.reflect.InvocationHandler r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xt8.onPostMessage(android.webkit.WebView, java.lang.reflect.InvocationHandler, android.net.Uri, boolean, java.lang.reflect.InvocationHandler):void");
    }

    @Override
    public final void onRenderedFirstFrame() {
        ol.d3(new e1a(this, (byte) 6));
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        u3a u3aVar = (u3a) this.b;
        if (i == 4) {
            u3aVar.dismiss();
            return;
        }
        ol.r(u3aVar.a0);
        ol.e3(u3aVar.a0, 16L);
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        switch (this.a) {
            case 12:
                eu5 I0 = ol.I0(d9dVar, false);
                vz9 vz9Var = (vz9) this.b;
                vz9Var.w.setPadding(I0.a, I0.b, I0.c, I0.d);
                vz9Var.s.requestLayout();
                return d9d.b;
            default:
                izb izbVar = (izb) this.b;
                eu5 g = d9dVar.a.g(519);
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
        return zc9.w(view) - ((ViewGroup.MarginLayoutParams) ((ad9) view.getLayoutParams())).leftMargin;
    }

    @Override
    public final void s(ml9 ml9Var, int i, int i2) {
        wq9 wq9Var;
        yrb textSelectionHelper;
        yq9 yq9Var = (yq9) this.b;
        if (!yq9Var.x && i != i2 && (wq9Var = yq9Var.s) != null && (textSelectionHelper = ((en9) wq9Var).a.getTextSelectionHelper()) != null) {
            ml9Var.post(new f01(this, ml9Var, i2, textSelectionHelper, i, (byte) 4));
        }
    }

    @Override
    public final void t(boolean z) {
        switch (this.a) {
            case 19:
                e5b e5bVar = (e5b) this.b;
                cn0 cn0Var = e5bVar.Z;
                if (cn0Var != null) {
                    cn0Var.a(z, true);
                }
                u45 u45Var = e5bVar.s;
                if (u45Var != null) {
                    u45Var.invalidate();
                    return;
                }
                return;
            default:
                onb onbVar = (onb) this.b;
                cn0 cn0Var2 = onbVar.Z;
                if (cn0Var2 != null) {
                    cn0Var2.a(z, true);
                }
                u45 u45Var2 = onbVar.s;
                if (u45Var2 != null) {
                    u45Var2.invalidate();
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
    public final w79 v(long j) {
        return (w79) this.b;
    }

    @Override
    public final int v0() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        lm0 lm0Var = profileActivity.M5;
        return lo2.f(profileActivity.f2(), 352321535, lm0Var.a(lm0Var.d));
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
        lm0 lm0Var = profileActivity.M5;
        return wtb.p1(profileActivity.f2(), lm0Var.a(lm0Var.b));
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        gm9 gm9Var = (gm9) this.b;
        gm9Var.w0(i, i2, z);
        sa7 sa7Var = gm9Var.P0;
        if (sa7Var != null) {
            sa7Var.g();
            gm9Var.P0 = null;
        }
    }

    @Override
    public final boolean z(ml9 ml9Var) {
        return false;
    }

    @Override
    public final void onRenderedFirstFrame(bk bkVar) {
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
    public final void onSeekFinished(bk bkVar) {
    }

    @Override
    public final void onSeekStarted(bk bkVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public xt8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public xt8(byte b) {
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
    public final void onError(llc llcVar, Exception exc) {
    }

    @Override
    public final void p(int i, int i2) {
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
