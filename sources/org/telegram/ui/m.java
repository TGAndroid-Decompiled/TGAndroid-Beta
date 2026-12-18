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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class m extends FrameLayout {
    public int H;
    public djd I;
    public boolean J;
    public String K;
    public String L;
    public boolean M;
    public float N;
    public yw O;
    public final o P;
    public int a;
    public final gx b;
    public final dy c;
    public final ug6 d;
    public final hx e;
    public final l f;
    public boolean h;
    public boolean n;
    public bx r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    public m(o oVar, Activity activity) {
        super(activity);
        boolean z;
        this.P = oVar;
        int i = j6c.yl;
        this.x = j6c.v0(null, i, false);
        int v0 = j6c.v0(null, i, false);
        this.y = v0;
        this.H = v0;
        this.J = false;
        this.N = -1.0f;
        gx gxVar = new gx(this, activity);
        this.b = gxVar;
        gxVar.setClipToPadding(false);
        gxVar.setPadding(0, cm.M(56.0f), 0, 0);
        gxVar.setTopGlowOffset(cm.M(56.0f));
        ((pg3) gxVar.getItemAnimator()).C = false;
        if (oVar.O != null) {
            z = true;
        } else {
            z = false;
        }
        dy dyVar = new dy(oVar, activity, z);
        this.c = dyVar;
        gxVar.setAdapter(dyVar);
        ug6 ug6Var = new ug6(1, false);
        this.d = ug6Var;
        gxVar.setLayoutManager(ug6Var);
        gxVar.setOnScrollListener(new defpackage.x(this, (byte) 4));
        addView(gxVar, zdf.c(-1.0f, -1));
        ?? w42Var = new w42(getContext());
        this.e = w42Var;
        w42Var.setShouldWaitWebViewScroll(true);
        w42Var.setFullSize(true);
        w42Var.setAllowFullSizeSwipe(true);
        l lVar = new l(this, getContext(), j6c.v0(null, j6c.X5, false));
        this.f = lVar;
        lVar.setOnCloseRequestedListener(new Runnable(this) {
            public final m b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                boolean z2 = false;
                m mVar = this.b;
                switch (b) {
                    case 0:
                        o oVar2 = mVar.P;
                        LaunchActivity launchActivity = LaunchActivity.L1;
                        if (launchActivity != null) {
                            vz0 O = launchActivity.O();
                            if (O != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = vz0.O;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                uz0 uz0Var = (uz0) obj;
                                                if (uz0Var.J == oVar2) {
                                                    z2 = O.h(i2, uz0Var, true);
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
                            oVar2.l(true, true);
                            return;
                        }
                        return;
                    case 1:
                        mVar.f.l(true, false);
                        return;
                    default:
                        hx hxVar = mVar.e;
                        mVar.f.l(false, false);
                        bx bxVar = mVar.r;
                        if (bxVar != null) {
                            bxVar.a.setTranslationY(((hxVar.getTopActionBarOffsetY() + (-hxVar.getOffsetY())) - hxVar.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.P.d0();
                        return;
                }
            }
        });
        lVar.setWebViewProgressListener(new fx(this, (byte) 0));
        lVar.setDelegate(new ix(this));
        lVar.setWebViewScrollListener(new y2a(this, (byte) 6));
        w42Var.addView(lVar, zdf.c(-1.0f, -1));
        w42Var.setScrollEndListener(new Runnable(this) {
            public final m b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                boolean z2 = false;
                m mVar = this.b;
                switch (b) {
                    case 0:
                        o oVar2 = mVar.P;
                        LaunchActivity launchActivity = LaunchActivity.L1;
                        if (launchActivity != null) {
                            vz0 O = launchActivity.O();
                            if (O != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = vz0.O;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                uz0 uz0Var = (uz0) obj;
                                                if (uz0Var.J == oVar2) {
                                                    z2 = O.h(i2, uz0Var, true);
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
                            oVar2.l(true, true);
                            return;
                        }
                        return;
                    case 1:
                        mVar.f.l(true, false);
                        return;
                    default:
                        hx hxVar = mVar.e;
                        mVar.f.l(false, false);
                        bx bxVar = mVar.r;
                        if (bxVar != null) {
                            bxVar.a.setTranslationY(((hxVar.getTopActionBarOffsetY() + (-hxVar.getOffsetY())) - hxVar.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.P.d0();
                        return;
                }
            }
        });
        w42Var.setDelegate(new l0(this, (byte) 20));
        w42Var.setScrollListener(new Runnable(this) {
            public final m b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                boolean z2 = false;
                m mVar = this.b;
                switch (b) {
                    case 0:
                        o oVar2 = mVar.P;
                        LaunchActivity launchActivity = LaunchActivity.L1;
                        if (launchActivity != null) {
                            vz0 O = launchActivity.O();
                            if (O != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = vz0.O;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                uz0 uz0Var = (uz0) obj;
                                                if (uz0Var.J == oVar2) {
                                                    z2 = O.h(i2, uz0Var, true);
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
                            oVar2.l(true, true);
                            return;
                        }
                        return;
                    case 1:
                        mVar.f.l(true, false);
                        return;
                    default:
                        hx hxVar = mVar.e;
                        mVar.f.l(false, false);
                        bx bxVar = mVar.r;
                        if (bxVar != null) {
                            bxVar.a.setTranslationY(((hxVar.getTopActionBarOffsetY() + (-hxVar.getOffsetY())) - hxVar.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.P.d0();
                        return;
                }
            }
        });
        w42Var.setTopActionBarOffsetY(cm.M(56.0f) + cm.m);
        addView((View) w42Var, zdf.c(-1.0f, -1));
        a();
        setType(0);
    }

    public final void a() {
        boolean z;
        this.s = false;
        this.w = false;
        setWeb(null);
        l lVar = this.f;
        lVar.f();
        lVar.a = null;
        int i = j6c.yl;
        this.x = j6c.v0(null, i, false);
        int v0 = j6c.v0(null, i, false);
        this.y = v0;
        this.H = v0;
        bx bxVar = this.r;
        if (bxVar != null) {
            if (cm.B(v0) <= 0.721f) {
                z = true;
            } else {
                z = false;
            }
            bxVar.b(z, true);
            this.r.setBackgroundColor(this.y);
            bx bxVar2 = this.r;
            this.n = false;
            cm.W3(bxVar2, false, 1.0f, true, false);
        }
        dy dyVar = this.c;
        dyVar.I = null;
        dyVar.e.clear();
        dyVar.f.clear();
        dyVar.s.clear();
        dyVar.w.clear();
        dyVar.h.clear();
        dyVar.r.clear();
        dyVar.n.clear();
        dyVar.y.clear();
        dyVar.x.clear();
        dyVar.J = null;
        dyVar.f();
        invalidate();
    }

    public final boolean b() {
        if (this.a == 0) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        dy dyVar;
        TLRPC.WebPage webPage;
        TL_iv.Page page;
        if (!e() && (dyVar = this.c) != null && (webPage = dyVar.I) != null && (page = webPage.cached_page) != null && page.local != null) {
            return true;
        }
        return false;
    }

    public final boolean d() {
        ix0 webView;
        String r;
        if (!e() || (webView = getWebView()) == null || (r = nx0.r(webView.getUrl())) == null || !nx0.n(Uri.parse(r))) {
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
            rx rxVar = this.P.O;
            int i2 = 0;
            if (rxVar != null) {
                i = 1;
            } else {
                i = 0;
            }
            if (rxVar != null) {
                i2 = cm.M(32.0f);
            }
            this.d.g1(i, i2);
        } else if (e()) {
            hx hxVar = this.e;
            hxVar.setSwipeOffsetY(hxVar.getTopActionBarOffsetY() + (-hxVar.getOffsetY()));
        }
    }

    public final void g(int i, boolean z) {
        o oVar = this.P;
        rx rxVar = oVar.O;
        if (z) {
            int s = j6c.s(j6c.v0(null, j6c.yl, false), i);
            this.x = s;
            if (this == oVar.y0[0]) {
                if (hwa.r0) {
                    oVar.l0.d(s, true);
                }
                if (rxVar != null) {
                    rxVar.u();
                }
            }
        } else {
            int s2 = j6c.s(-1, i);
            this.y = s2;
            if (this == oVar.y0[0]) {
                if (hwa.r0) {
                    oVar.l0.setMenuColors(s2);
                }
                if (rxVar != null) {
                    rxVar.u();
                }
            }
        }
        oVar.d0();
    }

    public int getActionBarColor() {
        if (e() && hwa.r0) {
            return this.x;
        }
        return j6c.v0(null, j6c.yl, false);
    }

    public dy getAdapter() {
        return this.c;
    }

    public int getBackgroundColor() {
        if (e() && hwa.r0) {
            if (this.n) {
                return j6c.v0(null, j6c.yl, false);
            }
            return this.y;
        }
        return j6c.v0(null, j6c.yl, false);
    }

    public float getListTop() {
        int i;
        if (b()) {
            gx gxVar = this.b;
            float height = gxVar.getHeight();
            for (int i2 = 0; i2 < gxVar.getChildCount(); i2++) {
                View childAt = gxVar.getChildAt(i2);
                if (gxVar.getLayoutManager() == null) {
                    i = 0;
                } else {
                    gxVar.getLayoutManager().getClass();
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

    public bn9 getListView() {
        return this.b;
    }

    public float getProgress() {
        ix0 webView;
        dy dyVar;
        int i;
        int A;
        View m;
        float min;
        rx rxVar = this.P.O;
        if (b()) {
            float f = this.N;
            if (f >= 0.0f) {
                return f;
            }
            ug6 ug6Var = this.d;
            int K0 = ug6Var.K0();
            View m2 = ug6Var.m(K0);
            if (m2 != null) {
                int[] iArr = this.c.N;
                gx gxVar = this.b;
                int i2 = 0;
                if (iArr == null) {
                    int M0 = ug6Var.M0();
                    if (rxVar != null) {
                        if (K0 < 1) {
                            K0 = 1;
                        }
                        if (M0 < 1) {
                            M0 = 1;
                        }
                    }
                    int A2 = ug6Var.A() - 2;
                    if (M0 >= A2) {
                        m = ug6Var.m(A2);
                    } else {
                        m = ug6Var.m(K0);
                    }
                    if (m != null) {
                        float width = getWidth() / (A - 1);
                        float measuredHeight = m.getMeasuredHeight();
                        if (M0 >= A2) {
                            min = (((A2 - K0) * width) * (gxVar.getMeasuredHeight() - m.getTop())) / measuredHeight;
                        } else {
                            min = (1.0f - ((Math.min(0, m.getTop() - gxVar.getPaddingTop()) + measuredHeight) / measuredHeight)) * width;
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
                    if (K0 != 0 || rxVar == null) {
                        i2 = -m2.getTop();
                    }
                    return Utilities.l((i + i2) / Math.max(1, dyVar.O - gxVar.getHeight()));
                }
            }
        } else if (e() && (webView = this.f.getWebView()) != null) {
            return webView.getScrollProgress();
        }
        return 0.0f;
    }

    public String getSubtitle() {
        ix0 webView;
        String uri;
        String[] split;
        vu vuVar;
        if (!e() || (webView = this.f.getWebView()) == null) {
            return "";
        }
        if (TextUtils.equals(this.K, webView.getUrl())) {
            return this.L;
        }
        try {
            String url = webView.getUrl();
            this.K = url;
            Uri parse = Uri.parse(nx0.r(url));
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
                        String a = l21.a(parse.getHost());
                        if (a.split("\\.").length > 2 && (vuVar = this.P.l0) != null && pr5.h(a, vuVar.I) > cm.q.x - cm.M(162.0f)) {
                            a = split[split.length - 2] + '.' + split[split.length - 1];
                        }
                        uri = l21.x(parse, null, "", a, null);
                    } catch (Exception e) {
                        pj4.g(e, false);
                    }
                    uri = URLDecoder.decode(uri.replaceAll("\\+", "%2b"), "UTF-8");
                }
            } catch (Exception e2) {
                pj4.g(e2, true);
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
        ix0 webView;
        TLRPC.WebPage webPage;
        if (b() && (webPage = this.c.I) != null) {
            String str = webPage.site_name;
            if (str != null) {
                return str;
            }
            String str2 = webPage.title;
            if (str2 != null) {
                return str2;
            }
        }
        if (e() && (webView = this.f.getWebView()) != null) {
            return webView.getTitle();
        }
        return "";
    }

    public nx0 getWebContainer() {
        return this.f;
    }

    public ix0 getWebView() {
        l lVar = this.f;
        if (lVar != null) {
            return lVar.getWebView();
        }
        return null;
    }

    @Override
    public final void onAttachedToWindow() {
        bx bxVar;
        boolean z;
        super.onAttachedToWindow();
        if (this.n && (bxVar = this.r) != null) {
            int i = j6c.yl;
            if (cm.B(j6c.v0(null, i, false)) <= 0.721f) {
                z = true;
            } else {
                z = false;
            }
            bxVar.b(z, false);
            m7c.h(i, null, this.r);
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
        o oVar = this.P;
        oVar.d0();
        if (oVar.j0.f) {
            oVar.k0.invalidate();
        }
        if (oVar.j0.e) {
            oVar.k0.invalidate();
            oVar.V((int) (((cm.M(56.0f) - oVar.j0.h) * (f / getMeasuredWidth())) + oVar.j0.h));
        }
        rx rxVar = oVar.O;
        if (rxVar != null) {
            rxVar.A();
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

    public void setWeb(yw ywVar) {
        yw ywVar2 = this.O;
        if (ywVar2 != ywVar) {
            if (ywVar2 != null) {
                ywVar2.c(this);
            }
            this.O = ywVar;
            if (ywVar != null) {
                ix0 ix0Var = ywVar.b;
                l lVar = this.f;
                if (ix0Var != null) {
                    ix0Var.onResume();
                    lVar.L(ztc.w0, ywVar.b, ywVar.d, ywVar.x, false);
                    g(ywVar.q, true);
                    g(ywVar.r, false);
                } else {
                    String str = ywVar.x;
                    if (str != null) {
                        lVar.q(ztc.w0, str, false);
                    }
                }
            }
            djd djdVar = this.I;
            if (djdVar != null) {
                djdVar.a();
                djd djdVar2 = this.I;
                TLRPC.TL_webPage tL_webPage = djdVar2.j;
                if (tL_webPage != null) {
                    fjd.o(tL_webPage);
                    djdVar2.j = null;
                }
                this.I = null;
            }
        }
    }
}
