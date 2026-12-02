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
    public h4d F;
    public boolean G;
    public String H;
    public String I;
    public boolean J;
    public float K;
    public lw L;
    public final o M;
    public int a;
    public final tw b;
    public final px c;
    public final v86 d;
    public final uw e;
    public final l f;
    public boolean h;
    public boolean n;
    public ow r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    public m(o oVar, Activity activity) {
        super(activity);
        boolean z;
        this.M = oVar;
        int i = xtb.Gl;
        this.x = xtb.w0(null, i, false);
        int w0 = xtb.w0(null, i, false);
        this.y = w0;
        this.E = w0;
        this.G = false;
        this.K = -1.0f;
        tw twVar = new tw(this, activity);
        this.b = twVar;
        twVar.setClipToPadding(false);
        twVar.setPadding(0, ol.M(56.0f), 0, 0);
        twVar.setTopGlowOffset(ol.M(56.0f));
        ((yd3) twVar.getItemAnimator()).C = false;
        if (oVar.L != null) {
            z = true;
        } else {
            z = false;
        }
        px pxVar = new px(oVar, activity, z);
        this.c = pxVar;
        twVar.setAdapter(pxVar);
        v86 v86Var = new v86(1, false);
        this.d = v86Var;
        twVar.setLayoutManager(v86Var);
        twVar.setOnScrollListener(new defpackage.y(this, (byte) 4));
        addView(twVar, tye.c(-1.0f, -1));
        ?? q32Var = new q32(getContext());
        this.e = q32Var;
        q32Var.setShouldWaitWebViewScroll(true);
        q32Var.setFullSize(true);
        q32Var.setAllowFullSizeSwipe(true);
        l lVar = new l(this, getContext(), xtb.w0(null, xtb.d6, false));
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
                            wy0 O = launchActivity.O();
                            if (O != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = wy0.L;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                vy0 vy0Var = (vy0) obj;
                                                if (vy0Var.J == oVar2) {
                                                    z2 = O.h(i2, vy0Var, true);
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
                        uw uwVar = mVar.e;
                        mVar.f.l(false, false);
                        ow owVar = mVar.r;
                        if (owVar != null) {
                            owVar.a.setTranslationY(((uwVar.getTopActionBarOffsetY() + (-uwVar.getOffsetY())) - uwVar.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.M.d0();
                        return;
                }
            }
        });
        lVar.setWebViewProgressListener(new sw(this, (byte) 0));
        lVar.setDelegate(new vw(this));
        lVar.setWebViewScrollListener(new ls9(this, (byte) 6));
        q32Var.addView(lVar, tye.c(-1.0f, -1));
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
                            wy0 O = launchActivity.O();
                            if (O != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = wy0.L;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                vy0 vy0Var = (vy0) obj;
                                                if (vy0Var.J == oVar2) {
                                                    z2 = O.h(i2, vy0Var, true);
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
                        uw uwVar = mVar.e;
                        mVar.f.l(false, false);
                        ow owVar = mVar.r;
                        if (owVar != null) {
                            owVar.a.setTranslationY(((uwVar.getTopActionBarOffsetY() + (-uwVar.getOffsetY())) - uwVar.getSwipeOffsetY()) / 2.0f);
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
                            wy0 O = launchActivity.O();
                            if (O != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = wy0.L;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                vy0 vy0Var = (vy0) obj;
                                                if (vy0Var.J == oVar2) {
                                                    z2 = O.h(i2, vy0Var, true);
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
                        uw uwVar = mVar.e;
                        mVar.f.l(false, false);
                        ow owVar = mVar.r;
                        if (owVar != null) {
                            owVar.a.setTranslationY(((uwVar.getTopActionBarOffsetY() + (-uwVar.getOffsetY())) - uwVar.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.M.d0();
                        return;
                }
            }
        });
        q32Var.setTopActionBarOffsetY(ol.M(56.0f) + ol.m);
        addView((View) q32Var, tye.c(-1.0f, -1));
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
        int i = xtb.Gl;
        this.x = xtb.w0(null, i, false);
        int w0 = xtb.w0(null, i, false);
        this.y = w0;
        this.E = w0;
        ow owVar = this.r;
        if (owVar != null) {
            if (ol.B(w0) <= 0.721f) {
                z = true;
            } else {
                z = false;
            }
            owVar.b(z, true);
            this.r.setBackgroundColor(this.y);
            ow owVar2 = this.r;
            this.n = false;
            ol.U3(owVar2, false, 1.0f, true, false);
        }
        px pxVar = this.c;
        pxVar.F = null;
        pxVar.e.clear();
        pxVar.f.clear();
        pxVar.s.clear();
        pxVar.w.clear();
        pxVar.h.clear();
        pxVar.r.clear();
        pxVar.n.clear();
        pxVar.y.clear();
        pxVar.x.clear();
        pxVar.G = null;
        pxVar.f();
        invalidate();
    }

    public final boolean b() {
        if (this.a == 0) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        px pxVar;
        TLRPC.WebPage webPage;
        TL_iv.Page page;
        if (!e() && (pxVar = this.c) != null && (webPage = pxVar.F) != null && (page = webPage.cached_page) != null && page.local != null) {
            return true;
        }
        return false;
    }

    public final boolean d() {
        kw0 webView;
        String r;
        if (!e() || (webView = getWebView()) == null || (r = ow0.r(webView.getUrl())) == null || !ow0.n(Uri.parse(r))) {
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
            ex exVar = this.M.L;
            int i2 = 0;
            if (exVar != null) {
                i = 1;
            } else {
                i = 0;
            }
            if (exVar != null) {
                i2 = ol.M(32.0f);
            }
            this.d.g1(i, i2);
        } else if (e()) {
            uw uwVar = this.e;
            uwVar.setSwipeOffsetY(uwVar.getTopActionBarOffsetY() + (-uwVar.getOffsetY()));
        }
    }

    public final void g(int i, boolean z) {
        o oVar = this.M;
        ex exVar = oVar.L;
        if (z) {
            int v = xtb.v(xtb.w0(null, xtb.Gl, false), i);
            this.x = v;
            if (this == oVar.v0[0]) {
                if (mka.r0) {
                    oVar.i0.d(v, true);
                }
                if (exVar != null) {
                    exVar.u();
                }
            }
        } else {
            int v2 = xtb.v(-1, i);
            this.y = v2;
            if (this == oVar.v0[0]) {
                if (mka.r0) {
                    oVar.i0.setMenuColors(v2);
                }
                if (exVar != null) {
                    exVar.u();
                }
            }
        }
        oVar.d0();
    }

    public int getActionBarColor() {
        if (e() && mka.r0) {
            return this.x;
        }
        return xtb.w0(null, xtb.Gl, false);
    }

    public px getAdapter() {
        return this.c;
    }

    public int getBackgroundColor() {
        if (e() && mka.r0) {
            if (this.n) {
                return xtb.w0(null, xtb.Gl, false);
            }
            return this.y;
        }
        return xtb.w0(null, xtb.Gl, false);
    }

    public float getListTop() {
        int i;
        if (b()) {
            tw twVar = this.b;
            float height = twVar.getHeight();
            for (int i2 = 0; i2 < twVar.getChildCount(); i2++) {
                View childAt = twVar.getChildAt(i2);
                if (twVar.getLayoutManager() == null) {
                    i = 0;
                } else {
                    twVar.getLayoutManager().getClass();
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

    public mc9 getListView() {
        return this.b;
    }

    public float getProgress() {
        kw0 webView;
        px pxVar;
        int i;
        int A;
        View m;
        float min;
        ex exVar = this.M.L;
        if (b()) {
            float f = this.K;
            if (f >= 0.0f) {
                return f;
            }
            v86 v86Var = this.d;
            int K0 = v86Var.K0();
            View m2 = v86Var.m(K0);
            if (m2 != null) {
                int[] iArr = this.c.K;
                tw twVar = this.b;
                int i2 = 0;
                if (iArr == null) {
                    int M0 = v86Var.M0();
                    if (exVar != null) {
                        if (K0 < 1) {
                            K0 = 1;
                        }
                        if (M0 < 1) {
                            M0 = 1;
                        }
                    }
                    int A2 = v86Var.A() - 2;
                    if (M0 >= A2) {
                        m = v86Var.m(A2);
                    } else {
                        m = v86Var.m(K0);
                    }
                    if (m != null) {
                        float width = getWidth() / (A - 1);
                        float measuredHeight = m.getMeasuredHeight();
                        if (M0 >= A2) {
                            min = (((A2 - K0) * width) * (twVar.getMeasuredHeight() - m.getTop())) / measuredHeight;
                        } else {
                            min = (1.0f - ((Math.min(0, m.getTop() - twVar.getPaddingTop()) + measuredHeight) / measuredHeight)) * width;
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
                    if (K0 != 0 || exVar == null) {
                        i2 = -m2.getTop();
                    }
                    return Utilities.l((i + i2) / Math.max(1, pxVar.L - twVar.getHeight()));
                }
            }
        } else if (e() && (webView = this.f.getWebView()) != null) {
            return webView.getScrollProgress();
        }
        return 0.0f;
    }

    public String getSubtitle() {
        kw0 webView;
        String uri;
        String[] split;
        iu iuVar;
        if (!e() || (webView = this.f.getWebView()) == null) {
            return "";
        }
        if (TextUtils.equals(this.H, webView.getUrl())) {
            return this.I;
        }
        try {
            String url = webView.getUrl();
            this.H = url;
            Uri parse = Uri.parse(ow0.r(url));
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
                        String a = k11.a(parse.getHost());
                        if (a.split("\\.").length > 2 && (iuVar = this.M.i0) != null && fk5.h(a, iuVar.F) > ol.q.x - ol.M(162.0f)) {
                            a = split[split.length - 2] + '.' + split[split.length - 1];
                        }
                        uri = k11.x(parse, null, "", a, null);
                    } catch (Exception e) {
                        ve4.g(e, false);
                    }
                    uri = URLDecoder.decode(uri.replaceAll("\\+", "%2b"), "UTF-8");
                }
            } catch (Exception e2) {
                ve4.g(e2, true);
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
        kw0 webView;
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

    public ow0 getWebContainer() {
        return this.f;
    }

    public kw0 getWebView() {
        l lVar = this.f;
        if (lVar != null) {
            return lVar.getWebView();
        }
        return null;
    }

    @Override
    public final void onAttachedToWindow() {
        ow owVar;
        boolean z;
        super.onAttachedToWindow();
        if (this.n && (owVar = this.r) != null) {
            int i = xtb.Gl;
            if (ol.B(xtb.w0(null, i, false)) <= 0.721f) {
                z = true;
            } else {
                z = false;
            }
            owVar.b(z, false);
            vub.h(i, null, this.r);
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
            oVar.V((int) (((ol.M(56.0f) - oVar.g0.h) * (f / getMeasuredWidth())) + oVar.g0.h));
        }
        ex exVar = oVar.L;
        if (exVar != null) {
            exVar.A();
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

    public void setWeb(lw lwVar) {
        lw lwVar2 = this.L;
        if (lwVar2 != lwVar) {
            if (lwVar2 != null) {
                lwVar2.c(this);
            }
            this.L = lwVar;
            if (lwVar != null) {
                kw0 kw0Var = lwVar.b;
                l lVar = this.f;
                if (kw0Var != null) {
                    kw0Var.onResume();
                    lVar.L(ygc.t0, lwVar.b, lwVar.d, lwVar.x, false);
                    g(lwVar.q, true);
                    g(lwVar.r, false);
                } else {
                    String str = lwVar.x;
                    if (str != null) {
                        lVar.q(ygc.t0, str, false);
                    }
                }
            }
            h4d h4dVar = this.F;
            if (h4dVar != null) {
                h4dVar.a();
                h4d h4dVar2 = this.F;
                TLRPC.TL_webPage tL_webPage = h4dVar2.j;
                if (tL_webPage != null) {
                    j4d.o(tL_webPage);
                    h4dVar2.j = null;
                }
                this.F = null;
            }
        }
    }
}
