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
    public x4f I;
    public boolean J;
    public String K;
    public String L;
    public boolean M;
    public float N;
    public wx O;
    public final o P;
    public int a;
    public final fy b;
    public final bz c;
    public final xh6 d;
    public final gy e;
    public final l f;
    public boolean h;
    public boolean n;
    public zx r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    public m(o oVar, Activity activity) {
        super(activity);
        boolean z;
        this.P = oVar;
        int i = ord.yl;
        this.x = ord.v0(null, i, false);
        int v0 = ord.v0(null, i, false);
        this.y = v0;
        this.H = v0;
        this.J = false;
        this.N = -1.0f;
        fy fyVar = new fy(this, activity);
        this.b = fyVar;
        fyVar.setClipToPadding(false);
        fyVar.setPadding(0, an.M(56.0f), 0, 0);
        fyVar.setTopGlowOffset(an.M(56.0f));
        ((lh3) fyVar.getItemAnimator()).C = false;
        if (oVar.O != null) {
            z = true;
        } else {
            z = false;
        }
        bz bzVar = new bz(oVar, activity, z);
        this.c = bzVar;
        fyVar.setAdapter(bzVar);
        xh6 xh6Var = new xh6(1, false);
        this.d = xh6Var;
        fyVar.setLayoutManager(xh6Var);
        fyVar.setOnScrollListener(new defpackage.x(this, (byte) 5));
        addView(fyVar, tzg.c(-1.0f, -1));
        ?? m52Var = new m52(getContext());
        this.e = m52Var;
        m52Var.setShouldWaitWebViewScroll(true);
        m52Var.setFullSize(true);
        m52Var.setAllowFullSizeSwipe(true);
        l lVar = new l(this, getContext(), ord.v0(null, ord.X5, false));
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
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity != null) {
                            p01 P = launchActivity.P();
                            if (P != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = p01.O;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                o01 o01Var = (o01) obj;
                                                if (o01Var.J == oVar2) {
                                                    z2 = P.h(i2, o01Var, true);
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
                        gy gyVar = mVar.e;
                        mVar.f.l(false, false);
                        zx zxVar = mVar.r;
                        if (zxVar != null) {
                            zxVar.a.setTranslationY(((gyVar.getTopActionBarOffsetY() + (-gyVar.getOffsetY())) - gyVar.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.P.d0();
                        return;
                }
            }
        });
        lVar.setWebViewProgressListener(new ey(this, (byte) 0));
        lVar.setDelegate(new hy(this));
        lVar.setWebViewScrollListener(new g4a(this, (byte) 6));
        m52Var.addView(lVar, tzg.c(-1.0f, -1));
        m52Var.setScrollEndListener(new Runnable(this) {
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
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity != null) {
                            p01 P = launchActivity.P();
                            if (P != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = p01.O;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                o01 o01Var = (o01) obj;
                                                if (o01Var.J == oVar2) {
                                                    z2 = P.h(i2, o01Var, true);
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
                        gy gyVar = mVar.e;
                        mVar.f.l(false, false);
                        zx zxVar = mVar.r;
                        if (zxVar != null) {
                            zxVar.a.setTranslationY(((gyVar.getTopActionBarOffsetY() + (-gyVar.getOffsetY())) - gyVar.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.P.d0();
                        return;
                }
            }
        });
        m52Var.setDelegate(new l0(this, (byte) 22));
        m52Var.setScrollListener(new Runnable(this) {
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
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity != null) {
                            p01 P = launchActivity.P();
                            if (P != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = p01.O;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                o01 o01Var = (o01) obj;
                                                if (o01Var.J == oVar2) {
                                                    z2 = P.h(i2, o01Var, true);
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
                        gy gyVar = mVar.e;
                        mVar.f.l(false, false);
                        zx zxVar = mVar.r;
                        if (zxVar != null) {
                            zxVar.a.setTranslationY(((gyVar.getTopActionBarOffsetY() + (-gyVar.getOffsetY())) - gyVar.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.P.d0();
                        return;
                }
            }
        });
        m52Var.setTopActionBarOffsetY(an.M(56.0f) + an.m);
        addView((View) m52Var, tzg.c(-1.0f, -1));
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
        int i = ord.yl;
        this.x = ord.v0(null, i, false);
        int v0 = ord.v0(null, i, false);
        this.y = v0;
        this.H = v0;
        zx zxVar = this.r;
        if (zxVar != null) {
            if (an.B(v0) <= 0.721f) {
                z = true;
            } else {
                z = false;
            }
            zxVar.b(z, true);
            this.r.setBackgroundColor(this.y);
            zx zxVar2 = this.r;
            this.n = false;
            an.Y3(zxVar2, false, 1.0f, true, false);
        }
        bz bzVar = this.c;
        bzVar.I = null;
        bzVar.e.clear();
        bzVar.f.clear();
        bzVar.s.clear();
        bzVar.w.clear();
        bzVar.h.clear();
        bzVar.r.clear();
        bzVar.n.clear();
        bzVar.y.clear();
        bzVar.x.clear();
        bzVar.J = null;
        bzVar.f();
        invalidate();
    }

    public final boolean b() {
        if (this.a == 0) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        bz bzVar;
        TLRPC.WebPage webPage;
        TL_iv.Page page;
        if (!e() && (bzVar = this.c) != null && (webPage = bzVar.I) != null && (page = webPage.cached_page) != null && page.local != null) {
            return true;
        }
        return false;
    }

    public final boolean d() {
        cy0 webView;
        String r;
        if (!e() || (webView = getWebView()) == null || (r = hy0.r(webView.getUrl())) == null || !hy0.n(Uri.parse(r))) {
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
            qy qyVar = this.P.O;
            int i2 = 0;
            if (qyVar != null) {
                i = 1;
            } else {
                i = 0;
            }
            if (qyVar != null) {
                i2 = an.M(32.0f);
            }
            this.d.g1(i, i2);
        } else if (e()) {
            gy gyVar = this.e;
            gyVar.setSwipeOffsetY(gyVar.getTopActionBarOffsetY() + (-gyVar.getOffsetY()));
        }
    }

    public final void g(int i, boolean z) {
        o oVar = this.P;
        qy qyVar = oVar.O;
        if (z) {
            int s = ord.s(ord.v0(null, ord.yl, false), i);
            this.x = s;
            if (this == oVar.y0[0]) {
                if (pxa.q0) {
                    oVar.l0.d(s, true);
                }
                if (qyVar != null) {
                    qyVar.u();
                }
            }
        } else {
            int s2 = ord.s(-1, i);
            this.y = s2;
            if (this == oVar.y0[0]) {
                if (pxa.q0) {
                    oVar.l0.setMenuColors(s2);
                }
                if (qyVar != null) {
                    qyVar.u();
                }
            }
        }
        oVar.d0();
    }

    public int getActionBarColor() {
        if (e() && pxa.q0) {
            return this.x;
        }
        return ord.v0(null, ord.yl, false);
    }

    public bz getAdapter() {
        return this.c;
    }

    public int getBackgroundColor() {
        if (e() && pxa.q0) {
            if (this.n) {
                return ord.v0(null, ord.yl, false);
            }
            return this.y;
        }
        return ord.v0(null, ord.yl, false);
    }

    public float getListTop() {
        int i;
        if (b()) {
            fy fyVar = this.b;
            float height = fyVar.getHeight();
            for (int i2 = 0; i2 < fyVar.getChildCount(); i2++) {
                View childAt = fyVar.getChildAt(i2);
                if (fyVar.getLayoutManager() == null) {
                    i = 0;
                } else {
                    fyVar.getLayoutManager().getClass();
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

    public oo9 getListView() {
        return this.b;
    }

    public float getProgress() {
        cy0 webView;
        bz bzVar;
        int i;
        int A;
        View m;
        float min;
        qy qyVar = this.P.O;
        if (b()) {
            float f = this.N;
            if (f >= 0.0f) {
                return f;
            }
            xh6 xh6Var = this.d;
            int K0 = xh6Var.K0();
            View m2 = xh6Var.m(K0);
            if (m2 != null) {
                int[] iArr = this.c.N;
                fy fyVar = this.b;
                int i2 = 0;
                if (iArr == null) {
                    int M0 = xh6Var.M0();
                    if (qyVar != null) {
                        if (K0 < 1) {
                            K0 = 1;
                        }
                        if (M0 < 1) {
                            M0 = 1;
                        }
                    }
                    int A2 = xh6Var.A() - 2;
                    if (M0 >= A2) {
                        m = xh6Var.m(A2);
                    } else {
                        m = xh6Var.m(K0);
                    }
                    if (m != null) {
                        float width = getWidth() / (A - 1);
                        float measuredHeight = m.getMeasuredHeight();
                        if (M0 >= A2) {
                            min = (((A2 - K0) * width) * (fyVar.getMeasuredHeight() - m.getTop())) / measuredHeight;
                        } else {
                            min = (1.0f - ((Math.min(0, m.getTop() - fyVar.getPaddingTop()) + measuredHeight) / measuredHeight)) * width;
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
                    if (K0 != 0 || qyVar == null) {
                        i2 = -m2.getTop();
                    }
                    return Utilities.l((i + i2) / Math.max(1, bzVar.O - fyVar.getHeight()));
                }
            }
        } else if (e() && (webView = this.f.getWebView()) != null) {
            return webView.getScrollProgress();
        }
        return 0.0f;
    }

    public String getSubtitle() {
        cy0 webView;
        String uri;
        String[] split;
        tv tvVar;
        if (!e() || (webView = this.f.getWebView()) == null) {
            return "";
        }
        if (TextUtils.equals(this.K, webView.getUrl())) {
            return this.L;
        }
        try {
            String url = webView.getUrl();
            this.K = url;
            Uri parse = Uri.parse(hy0.r(url));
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
                        String a = g31.a(parse.getHost());
                        if (a.split("\\.").length > 2 && (tvVar = this.P.l0) != null && ns5.h(a, tvVar.I) > an.q.x - an.M(162.0f)) {
                            a = split[split.length - 2] + '.' + split[split.length - 1];
                        }
                        uri = g31.x(parse, null, "", a, null);
                    } catch (Exception e) {
                        mk4.g(e, false);
                    }
                    uri = URLDecoder.decode(uri.replaceAll("\\+", "%2b"), "UTF-8");
                }
            } catch (Exception e2) {
                mk4.g(e2, true);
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
        cy0 webView;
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

    public hy0 getWebContainer() {
        return this.f;
    }

    public cy0 getWebView() {
        l lVar = this.f;
        if (lVar != null) {
            return lVar.getWebView();
        }
        return null;
    }

    @Override
    public final void onAttachedToWindow() {
        zx zxVar;
        boolean z;
        super.onAttachedToWindow();
        if (this.n && (zxVar = this.r) != null) {
            int i = ord.yl;
            if (an.B(ord.v0(null, i, false)) <= 0.721f) {
                z = true;
            } else {
                z = false;
            }
            zxVar.b(z, false);
            qsd.h(i, null, this.r);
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
            oVar.V((int) (((an.M(56.0f) - oVar.j0.h) * (f / getMeasuredWidth())) + oVar.j0.h));
        }
        qy qyVar = oVar.O;
        if (qyVar != null) {
            qyVar.A();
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

    public void setWeb(wx wxVar) {
        wx wxVar2 = this.O;
        if (wxVar2 != wxVar) {
            if (wxVar2 != null) {
                wxVar2.c(this);
            }
            this.O = wxVar;
            if (wxVar != null) {
                cy0 cy0Var = wxVar.b;
                l lVar = this.f;
                if (cy0Var != null) {
                    cy0Var.onResume();
                    lVar.L(mfe.w0, wxVar.b, wxVar.d, wxVar.x, false);
                    g(wxVar.q, true);
                    g(wxVar.r, false);
                } else {
                    String str = wxVar.x;
                    if (str != null) {
                        lVar.q(mfe.w0, str, false);
                    }
                }
            }
            x4f x4fVar = this.I;
            if (x4fVar != null) {
                x4fVar.a();
                x4f x4fVar2 = this.I;
                TLRPC.TL_webPage tL_webPage = x4fVar2.j;
                if (tL_webPage != null) {
                    z4f.o(tL_webPage);
                    x4fVar2.j = null;
                }
                this.I = null;
            }
        }
    }
}
