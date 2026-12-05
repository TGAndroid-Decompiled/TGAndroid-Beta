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
    public int E;
    public w5d F;
    public boolean G;
    public String H;
    public String I;
    public boolean J;
    public float K;
    public mw L;
    public final o M;
    public int a;
    public final uw b;
    public final qx c;
    public final g96 d;
    public final vw e;
    public final l f;
    public boolean h;
    public boolean n;
    public pw r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    public m(o oVar, Activity activity) {
        super(activity);
        boolean z;
        this.M = oVar;
        int i = lvb.Gl;
        this.x = lvb.w0(null, i, false);
        int w0 = lvb.w0(null, i, false);
        this.y = w0;
        this.E = w0;
        this.G = false;
        this.K = -1.0f;
        uw uwVar = new uw(this, activity);
        this.b = uwVar;
        uwVar.setClipToPadding(false);
        uwVar.setPadding(0, pl.M(56.0f), 0, 0);
        uwVar.setTopGlowOffset(pl.M(56.0f));
        ((yd3) uwVar.getItemAnimator()).C = false;
        if (oVar.L != null) {
            z = true;
        } else {
            z = false;
        }
        qx qxVar = new qx(oVar, activity, z);
        this.c = qxVar;
        uwVar.setAdapter(qxVar);
        g96 g96Var = new g96(1, false);
        this.d = g96Var;
        uwVar.setLayoutManager(g96Var);
        uwVar.setOnScrollListener(new defpackage.y(this, (byte) 4));
        addView(uwVar, j0f.c(-1.0f, -1));
        ?? q32Var = new q32(getContext());
        this.e = q32Var;
        q32Var.setShouldWaitWebViewScroll(true);
        q32Var.setFullSize(true);
        q32Var.setAllowFullSizeSwipe(true);
        l lVar = new l(this, getContext(), lvb.w0(null, lvb.d6, false));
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
                        o oVar2 = mVar.M;
                        LaunchActivity launchActivity = LaunchActivity.H1;
                        if (launchActivity != null) {
                            xy0 O = launchActivity.O();
                            if (O != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = xy0.L;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                wy0 wy0Var = (wy0) obj;
                                                if (wy0Var.J == oVar2) {
                                                    z2 = O.h(i2, wy0Var, true);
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
                        vw vwVar = mVar.e;
                        mVar.f.l(false, false);
                        pw pwVar = mVar.r;
                        if (pwVar != null) {
                            pwVar.a.setTranslationY(((vwVar.getTopActionBarOffsetY() + (-vwVar.getOffsetY())) - vwVar.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.M.d0();
                        return;
                }
            }
        });
        lVar.setWebViewProgressListener(new tw(this, (byte) 0));
        lVar.setDelegate(new ww(this));
        lVar.setWebViewScrollListener(new qt9(this, (byte) 6));
        q32Var.addView(lVar, j0f.c(-1.0f, -1));
        q32Var.setScrollEndListener(new Runnable(this) {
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
                        o oVar2 = mVar.M;
                        LaunchActivity launchActivity = LaunchActivity.H1;
                        if (launchActivity != null) {
                            xy0 O = launchActivity.O();
                            if (O != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = xy0.L;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                wy0 wy0Var = (wy0) obj;
                                                if (wy0Var.J == oVar2) {
                                                    z2 = O.h(i2, wy0Var, true);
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
                        vw vwVar = mVar.e;
                        mVar.f.l(false, false);
                        pw pwVar = mVar.r;
                        if (pwVar != null) {
                            pwVar.a.setTranslationY(((vwVar.getTopActionBarOffsetY() + (-vwVar.getOffsetY())) - vwVar.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.M.d0();
                        return;
                }
            }
        });
        q32Var.setDelegate(new m0(this, (byte) 20));
        q32Var.setScrollListener(new Runnable(this) {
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
                        o oVar2 = mVar.M;
                        LaunchActivity launchActivity = LaunchActivity.H1;
                        if (launchActivity != null) {
                            xy0 O = launchActivity.O();
                            if (O != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = xy0.L;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                wy0 wy0Var = (wy0) obj;
                                                if (wy0Var.J == oVar2) {
                                                    z2 = O.h(i2, wy0Var, true);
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
                        vw vwVar = mVar.e;
                        mVar.f.l(false, false);
                        pw pwVar = mVar.r;
                        if (pwVar != null) {
                            pwVar.a.setTranslationY(((vwVar.getTopActionBarOffsetY() + (-vwVar.getOffsetY())) - vwVar.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.M.d0();
                        return;
                }
            }
        });
        q32Var.setTopActionBarOffsetY(pl.M(56.0f) + pl.m);
        addView((View) q32Var, j0f.c(-1.0f, -1));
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
        int i = lvb.Gl;
        this.x = lvb.w0(null, i, false);
        int w0 = lvb.w0(null, i, false);
        this.y = w0;
        this.E = w0;
        pw pwVar = this.r;
        if (pwVar != null) {
            if (pl.B(w0) <= 0.721f) {
                z = true;
            } else {
                z = false;
            }
            pwVar.b(z, true);
            this.r.setBackgroundColor(this.y);
            pw pwVar2 = this.r;
            this.n = false;
            pl.V3(pwVar2, false, 1.0f, true, false);
        }
        qx qxVar = this.c;
        qxVar.F = null;
        qxVar.e.clear();
        qxVar.f.clear();
        qxVar.s.clear();
        qxVar.w.clear();
        qxVar.h.clear();
        qxVar.r.clear();
        qxVar.n.clear();
        qxVar.y.clear();
        qxVar.x.clear();
        qxVar.G = null;
        qxVar.f();
        invalidate();
    }

    public final boolean b() {
        if (this.a == 0) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        qx qxVar;
        TLRPC.WebPage webPage;
        TL_iv.Page page;
        if (!e() && (qxVar = this.c) != null && (webPage = qxVar.F) != null && (page = webPage.cached_page) != null && page.local != null) {
            return true;
        }
        return false;
    }

    public final boolean d() {
        lw0 webView;
        String r;
        if (!e() || (webView = getWebView()) == null || (r = pw0.r(webView.getUrl())) == null || !pw0.n(Uri.parse(r))) {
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
            fx fxVar = this.M.L;
            int i2 = 0;
            if (fxVar != null) {
                i = 1;
            } else {
                i = 0;
            }
            if (fxVar != null) {
                i2 = pl.M(32.0f);
            }
            this.d.g1(i, i2);
        } else if (e()) {
            vw vwVar = this.e;
            vwVar.setSwipeOffsetY(vwVar.getTopActionBarOffsetY() + (-vwVar.getOffsetY()));
        }
    }

    public final void g(int i, boolean z) {
        o oVar = this.M;
        fx fxVar = oVar.L;
        if (z) {
            int v = lvb.v(lvb.w0(null, lvb.Gl, false), i);
            this.x = v;
            if (this == oVar.v0[0]) {
                if (tla.r0) {
                    oVar.i0.d(v, true);
                }
                if (fxVar != null) {
                    fxVar.u();
                }
            }
        } else {
            int v2 = lvb.v(-1, i);
            this.y = v2;
            if (this == oVar.v0[0]) {
                if (tla.r0) {
                    oVar.i0.setMenuColors(v2);
                }
                if (fxVar != null) {
                    fxVar.u();
                }
            }
        }
        oVar.d0();
    }

    public int getActionBarColor() {
        if (e() && tla.r0) {
            return this.x;
        }
        return lvb.w0(null, lvb.Gl, false);
    }

    public qx getAdapter() {
        return this.c;
    }

    public int getBackgroundColor() {
        if (e() && tla.r0) {
            if (this.n) {
                return lvb.w0(null, lvb.Gl, false);
            }
            return this.y;
        }
        return lvb.w0(null, lvb.Gl, false);
    }

    public float getListTop() {
        int i;
        if (b()) {
            uw uwVar = this.b;
            float height = uwVar.getHeight();
            for (int i2 = 0; i2 < uwVar.getChildCount(); i2++) {
                View childAt = uwVar.getChildAt(i2);
                if (uwVar.getLayoutManager() == null) {
                    i = 0;
                } else {
                    uwVar.getLayoutManager().getClass();
                    i = RecyclerView.V(childAt).f;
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

    public td9 getListView() {
        return this.b;
    }

    public float getProgress() {
        lw0 webView;
        qx qxVar;
        int i;
        int A;
        View m;
        float min;
        fx fxVar = this.M.L;
        if (b()) {
            float f = this.K;
            if (f >= 0.0f) {
                return f;
            }
            g96 g96Var = this.d;
            int K0 = g96Var.K0();
            View m2 = g96Var.m(K0);
            if (m2 != null) {
                int[] iArr = this.c.K;
                uw uwVar = this.b;
                int i2 = 0;
                if (iArr == null) {
                    int M0 = g96Var.M0();
                    if (fxVar != null) {
                        if (K0 < 1) {
                            K0 = 1;
                        }
                        if (M0 < 1) {
                            M0 = 1;
                        }
                    }
                    int A2 = g96Var.A() - 2;
                    if (M0 >= A2) {
                        m = g96Var.m(A2);
                    } else {
                        m = g96Var.m(K0);
                    }
                    if (m != null) {
                        float width = getWidth() / (A - 1);
                        float measuredHeight = m.getMeasuredHeight();
                        if (M0 >= A2) {
                            min = (((A2 - K0) * width) * (uwVar.getMeasuredHeight() - m.getTop())) / measuredHeight;
                        } else {
                            min = (1.0f - ((Math.min(0, m.getTop() - uwVar.getPaddingTop()) + measuredHeight) / measuredHeight)) * width;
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
                    if (K0 != 0 || fxVar == null) {
                        i2 = -m2.getTop();
                    }
                    return Utilities.l((i + i2) / Math.max(1, qxVar.L - uwVar.getHeight()));
                }
            }
        } else if (e() && (webView = this.f.getWebView()) != null) {
            return webView.getScrollProgress();
        }
        return 0.0f;
    }

    public String getSubtitle() {
        lw0 webView;
        String uri;
        String[] split;
        ju juVar;
        if (!e() || (webView = this.f.getWebView()) == null) {
            return "";
        }
        if (TextUtils.equals(this.H, webView.getUrl())) {
            return this.I;
        }
        try {
            String url = webView.getUrl();
            this.H = url;
            Uri parse = Uri.parse(pw0.r(url));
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
                        String a = l11.a(parse.getHost());
                        if (a.split("\\.").length > 2 && (juVar = this.M.i0) != null && ok5.h(a, juVar.F) > pl.q.x - pl.M(162.0f)) {
                            a = split[split.length - 2] + '.' + split[split.length - 1];
                        }
                        uri = l11.x(parse, null, "", a, null);
                    } catch (Exception e) {
                        ef4.g(e, false);
                    }
                    uri = URLDecoder.decode(uri.replaceAll("\\+", "%2b"), "UTF-8");
                }
            } catch (Exception e2) {
                ef4.g(e2, true);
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
            this.I = uri;
            return uri;
        } catch (Exception unused) {
            return webView.getUrl();
        }
    }

    public String getTitle() {
        lw0 webView;
        TLRPC.WebPage webPage;
        if (b() && (webPage = this.c.F) != null) {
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

    public pw0 getWebContainer() {
        return this.f;
    }

    public lw0 getWebView() {
        l lVar = this.f;
        if (lVar != null) {
            return lVar.getWebView();
        }
        return null;
    }

    @Override
    public final void onAttachedToWindow() {
        pw pwVar;
        boolean z;
        super.onAttachedToWindow();
        if (this.n && (pwVar = this.r) != null) {
            int i = lvb.Gl;
            if (pl.B(lvb.w0(null, i, false)) <= 0.721f) {
                z = true;
            } else {
                z = false;
            }
            pwVar.b(z, false);
            jwb.h(i, null, this.r);
        }
    }

    public void setLastVisible(boolean z) {
        if (this.J != z) {
            this.J = z;
            this.f.setKeyboardFocusable(z);
        }
    }

    @Override
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        o oVar = this.M;
        oVar.d0();
        if (oVar.g0.f) {
            oVar.h0.invalidate();
        }
        if (oVar.g0.e) {
            oVar.h0.invalidate();
            oVar.V((int) (((pl.M(56.0f) - oVar.g0.h) * (f / getMeasuredWidth())) + oVar.g0.h));
        }
        fx fxVar = oVar.L;
        if (fxVar != null) {
            fxVar.A();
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

    public void setWeb(mw mwVar) {
        mw mwVar2 = this.L;
        if (mwVar2 != mwVar) {
            if (mwVar2 != null) {
                mwVar2.c(this);
            }
            this.L = mwVar;
            if (mwVar != null) {
                lw0 lw0Var = mwVar.b;
                l lVar = this.f;
                if (lw0Var != null) {
                    lw0Var.onResume();
                    lVar.L(nic.t0, mwVar.b, mwVar.d, mwVar.x, false);
                    g(mwVar.q, true);
                    g(mwVar.r, false);
                } else {
                    String str = mwVar.x;
                    if (str != null) {
                        lVar.q(nic.t0, str, false);
                    }
                }
            }
            w5d w5dVar = this.F;
            if (w5dVar != null) {
                w5dVar.a();
                w5d w5dVar2 = this.F;
                TLRPC.TL_webPage tL_webPage = w5dVar2.j;
                if (tL_webPage != null) {
                    y5d.o(tL_webPage);
                    w5dVar2.j = null;
                }
                this.F = null;
            }
        }
    }
}
