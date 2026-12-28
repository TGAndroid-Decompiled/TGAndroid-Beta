package org.telegram.ui;

import android.app.Activity;
import android.graphics.Canvas;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.k;
import org.telegram.ui.l;
public final class k extends FrameLayout {
    public int H;
    public hvf I;
    public boolean J;
    public String K;
    public String L;
    public boolean M;
    public float N;
    public ix O;
    public final l P;
    public int a;
    public final qx b;
    public final my c;
    public final tb6 d;
    public final rx e;
    public final j f;
    public boolean h;
    public boolean n;
    public lx r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    public k(l lVar, Activity activity) {
        super(activity);
        boolean z;
        this.P = lVar;
        int i = aje.yl;
        this.x = aje.v0(null, i, false);
        int v0 = aje.v0(null, i, false);
        this.y = v0;
        this.H = v0;
        this.J = false;
        this.N = -1.0f;
        qx qxVar = new qx(this, activity);
        this.b = qxVar;
        qxVar.setClipToPadding(false);
        qxVar.setPadding(0, nm.M(56.0f), 0, 0);
        qxVar.setTopGlowOffset(nm.M(56.0f));
        ((qe3) qxVar.getItemAnimator()).C = false;
        if (lVar.O != null) {
            z = true;
        } else {
            z = false;
        }
        my myVar = new my(lVar, activity, z);
        this.c = myVar;
        qxVar.setAdapter(myVar);
        tb6 tb6Var = new tb6(1, false);
        this.d = tb6Var;
        qxVar.setLayoutManager(tb6Var);
        qxVar.setOnScrollListener(new defpackage.x(this, (byte) 5));
        addView(qxVar, nqh.c(-1.0f, -1));
        ?? o32Var = new o32(getContext());
        this.e = o32Var;
        o32Var.setShouldWaitWebViewScroll(true);
        o32Var.setFullSize(true);
        o32Var.setAllowFullSizeSwipe(true);
        j jVar = new j(this, getContext(), aje.v0(null, aje.X5, false));
        this.f = jVar;
        jVar.setOnCloseRequestedListener(new Runnable(this) {
            public final k b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                boolean z2 = false;
                k kVar = this.b;
                switch (b) {
                    case 0:
                        l lVar2 = kVar.P;
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity != null) {
                            oz0 P = launchActivity.P();
                            if (P != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = oz0.O;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                nz0 nz0Var = (nz0) obj;
                                                if (nz0Var.J == lVar2) {
                                                    z2 = P.h(i2, nz0Var, true);
                                                }
                                            }
                                            continue;
                                        }
                                        i2++;
                                    }
                                }
                                if (z2) {
                                    return;
                                }
                            }
                            lVar2.l(true, true);
                            return;
                        }
                        return;
                    case 1:
                        kVar.f.l(true, false);
                        return;
                    default:
                        rx rxVar = kVar.e;
                        kVar.f.l(false, false);
                        lx lxVar = kVar.r;
                        if (lxVar != null) {
                            lxVar.a.setTranslationY(((rxVar.getTopActionBarOffsetY() + (-rxVar.getOffsetY())) - rxVar.getSwipeOffsetY()) / 2.0f);
                        }
                        kVar.P.d0();
                        return;
                }
            }
        });
        jVar.setWebViewProgressListener(new px(this, (byte) 0));
        jVar.setDelegate(new yu9(this, (byte) 6));
        jVar.setWebViewScrollListener(new i75(this, (byte) 7));
        o32Var.addView(jVar, nqh.c(-1.0f, -1));
        o32Var.setScrollEndListener(new Runnable(this) {
            public final k b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                boolean z2 = false;
                k kVar = this.b;
                switch (b) {
                    case 0:
                        l lVar2 = kVar.P;
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity != null) {
                            oz0 P = launchActivity.P();
                            if (P != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = oz0.O;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                nz0 nz0Var = (nz0) obj;
                                                if (nz0Var.J == lVar2) {
                                                    z2 = P.h(i2, nz0Var, true);
                                                }
                                            }
                                            continue;
                                        }
                                        i2++;
                                    }
                                }
                                if (z2) {
                                    return;
                                }
                            }
                            lVar2.l(true, true);
                            return;
                        }
                        return;
                    case 1:
                        kVar.f.l(true, false);
                        return;
                    default:
                        rx rxVar = kVar.e;
                        kVar.f.l(false, false);
                        lx lxVar = kVar.r;
                        if (lxVar != null) {
                            lxVar.a.setTranslationY(((rxVar.getTopActionBarOffsetY() + (-rxVar.getOffsetY())) - rxVar.getSwipeOffsetY()) / 2.0f);
                        }
                        kVar.P.d0();
                        return;
                }
            }
        });
        o32Var.setDelegate(new l0(this, (byte) 22));
        o32Var.setScrollListener(new Runnable(this) {
            public final k b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                boolean z2 = false;
                k kVar = this.b;
                switch (b) {
                    case 0:
                        l lVar2 = kVar.P;
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity != null) {
                            oz0 P = launchActivity.P();
                            if (P != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = oz0.O;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                nz0 nz0Var = (nz0) obj;
                                                if (nz0Var.J == lVar2) {
                                                    z2 = P.h(i2, nz0Var, true);
                                                }
                                            }
                                            continue;
                                        }
                                        i2++;
                                    }
                                }
                                if (z2) {
                                    return;
                                }
                            }
                            lVar2.l(true, true);
                            return;
                        }
                        return;
                    case 1:
                        kVar.f.l(true, false);
                        return;
                    default:
                        rx rxVar = kVar.e;
                        kVar.f.l(false, false);
                        lx lxVar = kVar.r;
                        if (lxVar != null) {
                            lxVar.a.setTranslationY(((rxVar.getTopActionBarOffsetY() + (-rxVar.getOffsetY())) - rxVar.getSwipeOffsetY()) / 2.0f);
                        }
                        kVar.P.d0();
                        return;
                }
            }
        });
        o32Var.setTopActionBarOffsetY(nm.M(56.0f) + nm.m);
        addView((View) o32Var, nqh.c(-1.0f, -1));
        a();
        setType(0);
    }

    public final void a() {
        boolean z;
        this.s = false;
        this.w = false;
        setWeb(null);
        j jVar = this.f;
        jVar.f();
        jVar.a = null;
        int i = aje.yl;
        this.x = aje.v0(null, i, false);
        int v0 = aje.v0(null, i, false);
        this.y = v0;
        this.H = v0;
        lx lxVar = this.r;
        if (lxVar != null) {
            if (nm.B(v0) <= 0.721f) {
                z = true;
            } else {
                z = false;
            }
            lxVar.b(z, true);
            this.r.setBackgroundColor(this.y);
            lx lxVar2 = this.r;
            this.n = false;
            nm.Y3(lxVar2, false, 1.0f, true, false);
        }
        my myVar = this.c;
        myVar.I = null;
        myVar.e.clear();
        myVar.f.clear();
        myVar.s.clear();
        myVar.w.clear();
        myVar.h.clear();
        myVar.r.clear();
        myVar.n.clear();
        myVar.y.clear();
        myVar.x.clear();
        myVar.J = null;
        myVar.f();
        invalidate();
    }

    public final boolean b() {
        if (this.a == 0) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        my myVar;
        j2d j2dVar;
        fhc fhcVar;
        if (!e() && (myVar = this.c) != null && (j2dVar = myVar.I) != null && (fhcVar = j2dVar.cached_page) != null && fhcVar.local != null) {
            return true;
        }
        return false;
    }

    public final boolean d() {
        cx0 webView;
        String r;
        if (!e() || (webView = getWebView()) == null || (r = hx0.r(webView.getUrl())) == null || !hx0.n(Uri.parse(r))) {
            return false;
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    public final boolean e() {
        if (this.a == 1) {
            return true;
        }
        return false;
    }

    public final void f() {
        int i;
        if (b()) {
            ay ayVar = this.P.O;
            int i2 = 0;
            if (ayVar != null) {
                i = 1;
            } else {
                i = 0;
            }
            if (ayVar != null) {
                i2 = nm.M(32.0f);
            }
            this.d.g1(i, i2);
        } else if (e()) {
            rx rxVar = this.e;
            rxVar.setSwipeOffsetY(rxVar.getTopActionBarOffsetY() + (-rxVar.getOffsetY()));
        }
    }

    public final void g(int i, boolean z) {
        l lVar = this.P;
        ay ayVar = lVar.O;
        if (z) {
            int s = aje.s(aje.v0(null, aje.yl, false), i);
            this.x = s;
            if (this == lVar.y0[0]) {
                if (fna.q0) {
                    lVar.l0.d(s, true);
                }
                if (ayVar != null) {
                    ayVar.u();
                }
            }
        } else {
            int s2 = aje.s(-1, i);
            this.y = s2;
            if (this == lVar.y0[0]) {
                if (fna.q0) {
                    lVar.l0.setMenuColors(s2);
                }
                if (ayVar != null) {
                    ayVar.u();
                }
            }
        }
        lVar.d0();
    }

    public int getActionBarColor() {
        if (e() && fna.q0) {
            return this.x;
        }
        return aje.v0(null, aje.yl, false);
    }

    public my getAdapter() {
        return this.c;
    }

    public int getBackgroundColor() {
        if (e() && fna.q0) {
            if (this.n) {
                return aje.v0(null, aje.yl, false);
            }
            return this.y;
        }
        return aje.v0(null, aje.yl, false);
    }

    public float getListTop() {
        int i;
        if (b()) {
            qx qxVar = this.b;
            float height = qxVar.getHeight();
            for (int i2 = 0; i2 < qxVar.getChildCount(); i2++) {
                View childAt = qxVar.getChildAt(i2);
                if (qxVar.getLayoutManager() == null) {
                    i = 0;
                } else {
                    qxVar.getLayoutManager().getClass();
                    i = RecyclerView.X(childAt).f;
                }
                if (i == 2147483646) {
                    height = Math.min(height, childAt.getBottom());
                } else {
                    height = Math.min(height, childAt.getTop());
                }
            }
            return height;
        } else if (e()) {
            return this.e.getTranslationY();
        } else {
            return 0.0f;
        }
    }

    public kf9 getListView() {
        return this.b;
    }

    public float getProgress() {
        cx0 webView;
        my myVar;
        int i;
        int A;
        View m;
        float min;
        ay ayVar = this.P.O;
        if (b()) {
            float f = this.N;
            if (f >= 0.0f) {
                return f;
            }
            tb6 tb6Var = this.d;
            int K0 = tb6Var.K0();
            View m2 = tb6Var.m(K0);
            if (m2 != null) {
                int[] iArr = this.c.N;
                qx qxVar = this.b;
                int i2 = 0;
                if (iArr == null) {
                    int M0 = tb6Var.M0();
                    if (ayVar != null) {
                        if (K0 < 1) {
                            K0 = 1;
                        }
                        if (M0 < 1) {
                            M0 = 1;
                        }
                    }
                    int A2 = tb6Var.A() - 2;
                    if (M0 >= A2) {
                        m = tb6Var.m(A2);
                    } else {
                        m = tb6Var.m(K0);
                    }
                    if (m != null) {
                        float width = getWidth() / (A - 1);
                        float measuredHeight = m.getMeasuredHeight();
                        if (M0 >= A2) {
                            min = (((A2 - K0) * width) * (qxVar.getMeasuredHeight() - m.getTop())) / measuredHeight;
                        } else {
                            min = (1.0f - ((Math.min(0, m.getTop() - qxVar.getPaddingTop()) + measuredHeight) / measuredHeight)) * width;
                        }
                        return ((K0 * width) + min) / getWidth();
                    }
                } else {
                    int i3 = K0 - 1;
                    if (i3 >= 0 && i3 < iArr.length) {
                        i = iArr[i3];
                    } else {
                        i = 0;
                    }
                    if (K0 != 0 || ayVar == null) {
                        i2 = -m2.getTop();
                    }
                    return Utilities.l((i + i2) / Math.max(1, myVar.O - qxVar.getHeight()));
                }
            }
        } else if (e() && (webView = this.f.getWebView()) != null) {
            return webView.getScrollProgress();
        }
        return 0.0f;
    }

    public String getSubtitle() {
        cx0 webView;
        String uri;
        String[] split;
        fv fvVar;
        if (!e() || (webView = this.f.getWebView()) == null) {
            return "";
        }
        if (TextUtils.equals(this.K, webView.getUrl())) {
            return this.L;
        }
        try {
            String url = webView.getUrl();
            this.K = url;
            Uri parse = Uri.parse(hx0.r(url));
            if (parse.getScheme() != null && (parse.getScheme().equalsIgnoreCase("http") || parse.getScheme().equalsIgnoreCase("https"))) {
                uri = parse.getSchemeSpecificPart();
            } else {
                uri = parse.toString();
            }
            try {
                if (!d()) {
                    try {
                        Uri parse2 = Uri.parse(uri);
                        if (parse2.getHost() != null) {
                            parse = parse2;
                        }
                        String a = e21.a(parse.getHost());
                        if (a.split("\\.").length > 2 && (fvVar = this.P.l0) != null && ym5.h(a, fvVar.I) > nm.q.x - nm.M(162.0f)) {
                            a = split[split.length - 2] + '.' + split[split.length - 1];
                        }
                        uri = e21.x(parse, null, "", a, null);
                    } catch (Exception e) {
                        tg4.g(e, false);
                    }
                    uri = URLDecoder.decode(uri.replaceAll("\\+", "%2b"), "UTF-8");
                }
            } catch (Exception e2) {
                tg4.g(e2, true);
            }
            if (uri.startsWith("//")) {
                uri = uri.substring(2);
            }
            if (uri.startsWith("www.")) {
                uri = uri.substring(4);
            }
            if (uri.endsWith("/")) {
                uri = uri.substring(0, uri.length() - 1);
            }
            int indexOf = uri.indexOf("#");
            if (indexOf >= 0) {
                uri = uri.substring(0, indexOf);
            }
            this.L = uri;
            return uri;
        } catch (Exception unused) {
            return webView.getUrl();
        }
    }

    public String getTitle() {
        cx0 webView;
        j2d j2dVar;
        if (b() && (j2dVar = this.c.I) != null) {
            String str = j2dVar.site_name;
            if (str != null) {
                return str;
            }
            String str2 = j2dVar.title;
            if (str2 != null) {
                return str2;
            }
        }
        if (e() && (webView = this.f.getWebView()) != null) {
            return webView.getTitle();
        }
        return "";
    }

    public hx0 getWebContainer() {
        return this.f;
    }

    public cx0 getWebView() {
        j jVar = this.f;
        if (jVar != null) {
            return jVar.getWebView();
        }
        return null;
    }

    @Override
    public final void onAttachedToWindow() {
        lx lxVar;
        boolean z;
        super.onAttachedToWindow();
        if (this.n && (lxVar = this.r) != null) {
            int i = aje.yl;
            if (nm.B(aje.v0(null, i, false)) <= 0.721f) {
                z = true;
            } else {
                z = false;
            }
            lxVar.b(z, false);
            cke.h(i, null, this.r);
        }
    }

    public void setLastVisible(boolean z) {
        if (this.M != z) {
            this.M = z;
            this.f.setKeyboardFocusable(z);
        }
    }

    @Override
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        l lVar = this.P;
        lVar.d0();
        if (lVar.j0.f) {
            lVar.k0.invalidate();
        }
        if (lVar.j0.e) {
            lVar.k0.invalidate();
            lVar.V((int) (((nm.M(56.0f) - lVar.j0.h) * (f / getMeasuredWidth())) + lVar.j0.h));
        }
        ay ayVar = lVar.O;
        if (ayVar != null) {
            ayVar.A();
        }
    }

    public void setType(int i) {
        int i2;
        if (this.a != i) {
            a();
        }
        this.a = i;
        int i3 = 8;
        if (b()) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.b.setVisibility(i2);
        if (e()) {
            i3 = 0;
        }
        this.e.setVisibility(i3);
    }

    public void setWeb(ix ixVar) {
        ix ixVar2 = this.O;
        if (ixVar2 != ixVar) {
            if (ixVar2 != null) {
                ixVar2.c(this);
            }
            this.O = ixVar;
            if (ixVar != null) {
                cx0 cx0Var = ixVar.b;
                j jVar = this.f;
                if (cx0Var != null) {
                    cx0Var.onResume();
                    jVar.L(b6f.w0, ixVar.b, ixVar.d, ixVar.x, false);
                    g(ixVar.q, true);
                    g(ixVar.r, false);
                } else {
                    String str = ixVar.x;
                    if (str != null) {
                        jVar.q(b6f.w0, str, false);
                    }
                }
            }
            hvf hvfVar = this.I;
            if (hvfVar != null) {
                hvfVar.a();
                hvf hvfVar2 = this.I;
                k2d k2dVar = hvfVar2.j;
                if (k2dVar != null) {
                    jvf.o(k2dVar);
                    hvfVar2.j = null;
                }
                this.I = null;
            }
        }
    }
}
