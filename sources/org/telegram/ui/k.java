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
    public v6g I;
    public boolean J;
    public String K;
    public String L;
    public boolean M;
    public float N;
    public ex O;
    public final l P;
    public int a;
    public final mx b;
    public final iy c;
    public final l86 d;
    public final nx e;
    public final j f;
    public boolean h;
    public boolean n;
    public hx r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    public k(l lVar, Activity activity) {
        super(activity);
        boolean z;
        this.P = lVar;
        int i = ave.yl;
        this.x = ave.v0(null, i, false);
        int v0 = ave.v0(null, i, false);
        this.y = v0;
        this.H = v0;
        this.J = false;
        this.N = -1.0f;
        mx mxVar = new mx(this, activity);
        this.b = mxVar;
        mxVar.setClipToPadding(false);
        mxVar.setPadding(0, pm.M(56.0f), 0, 0);
        mxVar.setTopGlowOffset(pm.M(56.0f));
        ((ad3) mxVar.getItemAnimator()).C = false;
        if (lVar.O != null) {
            z = true;
        } else {
            z = false;
        }
        iy iyVar = new iy(lVar, activity, z);
        this.c = iyVar;
        mxVar.setAdapter(iyVar);
        l86 l86Var = new l86(1, false);
        this.d = l86Var;
        mxVar.setLayoutManager(l86Var);
        mxVar.setOnScrollListener(new defpackage.x(this, (byte) 5));
        addView(mxVar, g2i.c(-1.0f, -1));
        ?? l22Var = new l22(getContext());
        this.e = l22Var;
        l22Var.setShouldWaitWebViewScroll(true);
        l22Var.setFullSize(true);
        l22Var.setAllowFullSizeSwipe(true);
        j jVar = new j(this, getContext(), ave.v0(null, ave.X5, false));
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
                            dz0 P = launchActivity.P();
                            if (P != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = dz0.O;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                cz0 cz0Var = (cz0) obj;
                                                if (cz0Var.J == lVar2) {
                                                    z2 = P.h(i2, cz0Var, true);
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
                        nx nxVar = kVar.e;
                        kVar.f.l(false, false);
                        hx hxVar = kVar.r;
                        if (hxVar != null) {
                            hxVar.a.setTranslationY(((nxVar.getTopActionBarOffsetY() + (-nxVar.getOffsetY())) - nxVar.getSwipeOffsetY()) / 2.0f);
                        }
                        kVar.P.d0();
                        return;
                }
            }
        });
        jVar.setWebViewProgressListener(new lx(this, (byte) 0));
        jVar.setDelegate(new tq9(this, (byte) 6));
        jVar.setWebViewScrollListener(new jt2(this, (byte) 6));
        l22Var.addView(jVar, g2i.c(-1.0f, -1));
        l22Var.setScrollEndListener(new Runnable(this) {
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
                            dz0 P = launchActivity.P();
                            if (P != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = dz0.O;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                cz0 cz0Var = (cz0) obj;
                                                if (cz0Var.J == lVar2) {
                                                    z2 = P.h(i2, cz0Var, true);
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
                        nx nxVar = kVar.e;
                        kVar.f.l(false, false);
                        hx hxVar = kVar.r;
                        if (hxVar != null) {
                            hxVar.a.setTranslationY(((nxVar.getTopActionBarOffsetY() + (-nxVar.getOffsetY())) - nxVar.getSwipeOffsetY()) / 2.0f);
                        }
                        kVar.P.d0();
                        return;
                }
            }
        });
        l22Var.setDelegate(new l0(this, (byte) 22));
        l22Var.setScrollListener(new Runnable(this) {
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
                            dz0 P = launchActivity.P();
                            if (P != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = dz0.O;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                cz0 cz0Var = (cz0) obj;
                                                if (cz0Var.J == lVar2) {
                                                    z2 = P.h(i2, cz0Var, true);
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
                        nx nxVar = kVar.e;
                        kVar.f.l(false, false);
                        hx hxVar = kVar.r;
                        if (hxVar != null) {
                            hxVar.a.setTranslationY(((nxVar.getTopActionBarOffsetY() + (-nxVar.getOffsetY())) - nxVar.getSwipeOffsetY()) / 2.0f);
                        }
                        kVar.P.d0();
                        return;
                }
            }
        });
        l22Var.setTopActionBarOffsetY(pm.M(56.0f) + pm.m);
        addView((View) l22Var, g2i.c(-1.0f, -1));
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
        int i = ave.yl;
        this.x = ave.v0(null, i, false);
        int v0 = ave.v0(null, i, false);
        this.y = v0;
        this.H = v0;
        hx hxVar = this.r;
        if (hxVar != null) {
            if (pm.B(v0) <= 0.721f) {
                z = true;
            } else {
                z = false;
            }
            hxVar.b(z, true);
            this.r.setBackgroundColor(this.y);
            hx hxVar2 = this.r;
            this.n = false;
            pm.Y3(hxVar2, false, 1.0f, true, false);
        }
        iy iyVar = this.c;
        iyVar.I = null;
        iyVar.e.clear();
        iyVar.f.clear();
        iyVar.s.clear();
        iyVar.w.clear();
        iyVar.h.clear();
        iyVar.r.clear();
        iyVar.n.clear();
        iyVar.y.clear();
        iyVar.x.clear();
        iyVar.J = null;
        iyVar.f();
        invalidate();
    }

    public final boolean b() {
        if (this.a == 0) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        iy iyVar;
        tcd tcdVar;
        vjc vjcVar;
        if (!e() && (iyVar = this.c) != null && (tcdVar = iyVar.I) != null && (vjcVar = tcdVar.cached_page) != null && vjcVar.local != null) {
            return true;
        }
        return false;
    }

    public final boolean d() {
        sw0 webView;
        String r;
        if (!e() || (webView = getWebView()) == null || (r = ww0.r(webView.getUrl())) == null || !ww0.n(Uri.parse(r))) {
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
            wx wxVar = this.P.O;
            int i2 = 0;
            if (wxVar != null) {
                i = 1;
            } else {
                i = 0;
            }
            if (wxVar != null) {
                i2 = pm.M(32.0f);
            }
            this.d.g1(i, i2);
        } else if (e()) {
            nx nxVar = this.e;
            nxVar.setSwipeOffsetY(nxVar.getTopActionBarOffsetY() + (-nxVar.getOffsetY()));
        }
    }

    public final void g(int i, boolean z) {
        l lVar = this.P;
        wx wxVar = lVar.O;
        if (z) {
            int s = ave.s(ave.v0(null, ave.yl, false), i);
            this.x = s;
            if (this == lVar.y0[0]) {
                if (oia.q0) {
                    lVar.l0.d(s, true);
                }
                if (wxVar != null) {
                    wxVar.u();
                }
            }
        } else {
            int s2 = ave.s(-1, i);
            this.y = s2;
            if (this == lVar.y0[0]) {
                if (oia.q0) {
                    lVar.l0.setMenuColors(s2);
                }
                if (wxVar != null) {
                    wxVar.u();
                }
            }
        }
        lVar.d0();
    }

    public int getActionBarColor() {
        if (e() && oia.q0) {
            return this.x;
        }
        return ave.v0(null, ave.yl, false);
    }

    public iy getAdapter() {
        return this.c;
    }

    public int getBackgroundColor() {
        if (e() && oia.q0) {
            if (this.n) {
                return ave.v0(null, ave.yl, false);
            }
            return this.y;
        }
        return ave.v0(null, ave.yl, false);
    }

    public float getListTop() {
        int i;
        if (b()) {
            mx mxVar = this.b;
            float height = mxVar.getHeight();
            for (int i2 = 0; i2 < mxVar.getChildCount(); i2++) {
                View childAt = mxVar.getChildAt(i2);
                if (mxVar.getLayoutManager() == null) {
                    i = 0;
                } else {
                    mxVar.getLayoutManager().getClass();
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

    public rb9 getListView() {
        return this.b;
    }

    public float getProgress() {
        sw0 webView;
        iy iyVar;
        int i;
        int A;
        View m;
        float min;
        wx wxVar = this.P.O;
        if (b()) {
            float f = this.N;
            if (f >= 0.0f) {
                return f;
            }
            l86 l86Var = this.d;
            int K0 = l86Var.K0();
            View m2 = l86Var.m(K0);
            if (m2 != null) {
                int[] iArr = this.c.N;
                mx mxVar = this.b;
                int i2 = 0;
                if (iArr == null) {
                    int M0 = l86Var.M0();
                    if (wxVar != null) {
                        if (K0 < 1) {
                            K0 = 1;
                        }
                        if (M0 < 1) {
                            M0 = 1;
                        }
                    }
                    int A2 = l86Var.A() - 2;
                    if (M0 >= A2) {
                        m = l86Var.m(A2);
                    } else {
                        m = l86Var.m(K0);
                    }
                    if (m != null) {
                        float width = getWidth() / (A - 1);
                        float measuredHeight = m.getMeasuredHeight();
                        if (M0 >= A2) {
                            min = (((A2 - K0) * width) * (mxVar.getMeasuredHeight() - m.getTop())) / measuredHeight;
                        } else {
                            min = (1.0f - ((Math.min(0, m.getTop() - mxVar.getPaddingTop()) + measuredHeight) / measuredHeight)) * width;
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
                    if (K0 != 0 || wxVar == null) {
                        i2 = -m2.getTop();
                    }
                    return Utilities.l((i + i2) / Math.max(1, iyVar.O - mxVar.getHeight()));
                }
            }
        } else if (e() && (webView = this.f.getWebView()) != null) {
            return webView.getScrollProgress();
        }
        return 0.0f;
    }

    public String getSubtitle() {
        sw0 webView;
        String uri;
        String[] split;
        gv gvVar;
        if (!e() || (webView = this.f.getWebView()) == null) {
            return "";
        }
        if (TextUtils.equals(this.K, webView.getUrl())) {
            return this.L;
        }
        try {
            String url = webView.getUrl();
            this.K = url;
            Uri parse = Uri.parse(ww0.r(url));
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
                        String a = j4h.a(parse.getHost());
                        if (a.split("\\.").length > 2 && (gvVar = this.P.l0) != null && wj5.h(a, gvVar.I) > pm.q.x - pm.M(162.0f)) {
                            a = split[split.length - 2] + '.' + split[split.length - 1];
                        }
                        uri = j4h.x(parse, null, "", a, null);
                    } catch (Exception e) {
                        qe4.g(e, false);
                    }
                    uri = URLDecoder.decode(uri.replaceAll("\\+", "%2b"), "UTF-8");
                }
            } catch (Exception e2) {
                qe4.g(e2, true);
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
        sw0 webView;
        tcd tcdVar;
        if (b() && (tcdVar = this.c.I) != null) {
            String str = tcdVar.site_name;
            if (str != null) {
                return str;
            }
            String str2 = tcdVar.title;
            if (str2 != null) {
                return str2;
            }
        }
        if (e() && (webView = this.f.getWebView()) != null) {
            return webView.getTitle();
        }
        return "";
    }

    public ww0 getWebContainer() {
        return this.f;
    }

    public sw0 getWebView() {
        j jVar = this.f;
        if (jVar != null) {
            return jVar.getWebView();
        }
        return null;
    }

    @Override
    public final void onAttachedToWindow() {
        hx hxVar;
        boolean z;
        super.onAttachedToWindow();
        if (this.n && (hxVar = this.r) != null) {
            int i = ave.yl;
            if (pm.B(ave.v0(null, i, false)) <= 0.721f) {
                z = true;
            } else {
                z = false;
            }
            hxVar.b(z, false);
            bwe.h(i, null, this.r);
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
            lVar.V((int) (((pm.M(56.0f) - lVar.j0.h) * (f / getMeasuredWidth())) + lVar.j0.h));
        }
        wx wxVar = lVar.O;
        if (wxVar != null) {
            wxVar.A();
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

    public void setWeb(ex exVar) {
        ex exVar2 = this.O;
        if (exVar2 != exVar) {
            if (exVar2 != null) {
                exVar2.c(this);
            }
            this.O = exVar;
            if (exVar != null) {
                sw0 sw0Var = exVar.b;
                j jVar = this.f;
                if (sw0Var != null) {
                    sw0Var.onResume();
                    jVar.L(zhf.w0, exVar.b, exVar.d, exVar.x, false);
                    g(exVar.q, true);
                    g(exVar.r, false);
                } else {
                    String str = exVar.x;
                    if (str != null) {
                        jVar.q(zhf.w0, str, false);
                    }
                }
            }
            v6g v6gVar = this.I;
            if (v6gVar != null) {
                v6gVar.a();
                v6g v6gVar2 = this.I;
                edd eddVar = v6gVar2.j;
                if (eddVar != null) {
                    x6g.o(eddVar);
                    v6gVar2.j = null;
                }
                this.I = null;
            }
        }
    }
}
