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
    public n6d F;
    public boolean G;
    public String H;
    public String I;
    public boolean J;
    public float K;
    public vw L;
    public final o M;
    public int a;
    public final dx b;
    public final zx c;
    public final pa6 d;
    public final ex e;
    public final l f;
    public boolean h;
    public boolean n;
    public yw r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    public m(o oVar, Activity activity) {
        super(activity);
        boolean z;
        this.M = oVar;
        int i = jwb.El;
        this.x = jwb.x0(null, i, false);
        int x0 = jwb.x0(null, i, false);
        this.y = x0;
        this.E = x0;
        this.G = false;
        this.K = -1.0f;
        dx dxVar = new dx(this, activity);
        this.b = dxVar;
        dxVar.setClipToPadding(false);
        dxVar.setPadding(0, am.M(56.0f), 0, 0);
        dxVar.setTopGlowOffset(am.M(56.0f));
        ((he3) dxVar.getItemAnimator()).C = false;
        if (oVar.L != null) {
            z = true;
        } else {
            z = false;
        }
        zx zxVar = new zx(oVar, activity, z);
        this.c = zxVar;
        dxVar.setAdapter(zxVar);
        pa6 pa6Var = new pa6(1, false);
        this.d = pa6Var;
        dxVar.setLayoutManager(pa6Var);
        dxVar.setOnScrollListener(new defpackage.y(this, (byte) 4));
        addView(dxVar, b1f.c(-1.0f, -1));
        ?? v32Var = new v32(getContext());
        this.e = v32Var;
        v32Var.setShouldWaitWebViewScroll(true);
        v32Var.setFullSize(true);
        v32Var.setAllowFullSizeSwipe(true);
        l lVar = new l(this, getContext(), jwb.x0(null, jwb.d6, false));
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
                        LaunchActivity launchActivity = LaunchActivity.I1;
                        if (launchActivity != null) {
                            hz0 O = launchActivity.O();
                            if (O != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = hz0.L;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                gz0 gz0Var = (gz0) obj;
                                                if (gz0Var.J == oVar2) {
                                                    z2 = O.h(i2, gz0Var, true);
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
                        ex exVar = mVar.e;
                        mVar.f.l(false, false);
                        yw ywVar = mVar.r;
                        if (ywVar != null) {
                            ywVar.a.setTranslationY(((exVar.getTopActionBarOffsetY() + (-exVar.getOffsetY())) - exVar.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.M.d0();
                        return;
                }
            }
        });
        lVar.setWebViewProgressListener(new cx(this, (byte) 0));
        lVar.setDelegate(new fx(this));
        lVar.setWebViewScrollListener(new ou9(this, (byte) 7));
        v32Var.addView(lVar, b1f.c(-1.0f, -1));
        v32Var.setScrollEndListener(new Runnable(this) {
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
                        LaunchActivity launchActivity = LaunchActivity.I1;
                        if (launchActivity != null) {
                            hz0 O = launchActivity.O();
                            if (O != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = hz0.L;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                gz0 gz0Var = (gz0) obj;
                                                if (gz0Var.J == oVar2) {
                                                    z2 = O.h(i2, gz0Var, true);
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
                        ex exVar = mVar.e;
                        mVar.f.l(false, false);
                        yw ywVar = mVar.r;
                        if (ywVar != null) {
                            ywVar.a.setTranslationY(((exVar.getTopActionBarOffsetY() + (-exVar.getOffsetY())) - exVar.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.M.d0();
                        return;
                }
            }
        });
        v32Var.setDelegate(new m0(this, (byte) 20));
        v32Var.setScrollListener(new Runnable(this) {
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
                        LaunchActivity launchActivity = LaunchActivity.I1;
                        if (launchActivity != null) {
                            hz0 O = launchActivity.O();
                            if (O != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = hz0.L;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                gz0 gz0Var = (gz0) obj;
                                                if (gz0Var.J == oVar2) {
                                                    z2 = O.h(i2, gz0Var, true);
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
                        ex exVar = mVar.e;
                        mVar.f.l(false, false);
                        yw ywVar = mVar.r;
                        if (ywVar != null) {
                            ywVar.a.setTranslationY(((exVar.getTopActionBarOffsetY() + (-exVar.getOffsetY())) - exVar.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.M.d0();
                        return;
                }
            }
        });
        v32Var.setTopActionBarOffsetY(am.M(56.0f) + am.m);
        addView((View) v32Var, b1f.c(-1.0f, -1));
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
        int i = jwb.El;
        this.x = jwb.x0(null, i, false);
        int x0 = jwb.x0(null, i, false);
        this.y = x0;
        this.E = x0;
        yw ywVar = this.r;
        if (ywVar != null) {
            if (am.B(x0) <= 0.721f) {
                z = true;
            } else {
                z = false;
            }
            ywVar.b(z, true);
            this.r.setBackgroundColor(this.y);
            yw ywVar2 = this.r;
            this.n = false;
            am.W3(ywVar2, false, 1.0f, true, false);
        }
        zx zxVar = this.c;
        zxVar.F = null;
        zxVar.e.clear();
        zxVar.f.clear();
        zxVar.s.clear();
        zxVar.w.clear();
        zxVar.h.clear();
        zxVar.r.clear();
        zxVar.n.clear();
        zxVar.y.clear();
        zxVar.x.clear();
        zxVar.G = null;
        zxVar.f();
        invalidate();
    }

    public final boolean b() {
        if (this.a == 0) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        zx zxVar;
        TLRPC.WebPage webPage;
        TL_iv.Page page;
        if (!e() && (zxVar = this.c) != null && (webPage = zxVar.F) != null && (page = webPage.cached_page) != null && page.local != null) {
            return true;
        }
        return false;
    }

    public final boolean d() {
        uw0 webView;
        String r;
        if (!e() || (webView = getWebView()) == null || (r = zw0.r(webView.getUrl())) == null || !zw0.n(Uri.parse(r))) {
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
            ox oxVar = this.M.L;
            int i2 = 0;
            if (oxVar != null) {
                i = 1;
            } else {
                i = 0;
            }
            if (oxVar != null) {
                i2 = am.M(32.0f);
            }
            this.d.g1(i, i2);
        } else if (e()) {
            ex exVar = this.e;
            exVar.setSwipeOffsetY(exVar.getTopActionBarOffsetY() + (-exVar.getOffsetY()));
        }
    }

    public final void g(int i, boolean z) {
        o oVar = this.M;
        ox oxVar = oVar.L;
        if (z) {
            int v = jwb.v(jwb.x0(null, jwb.El, false), i);
            this.x = v;
            if (this == oVar.v0[0]) {
                if (uma.r0) {
                    oVar.i0.d(v, true);
                }
                if (oxVar != null) {
                    oxVar.s();
                }
            }
        } else {
            int v2 = jwb.v(-1, i);
            this.y = v2;
            if (this == oVar.v0[0]) {
                if (uma.r0) {
                    oVar.i0.setMenuColors(v2);
                }
                if (oxVar != null) {
                    oxVar.s();
                }
            }
        }
        oVar.d0();
    }

    public int getActionBarColor() {
        if (e() && uma.r0) {
            return this.x;
        }
        return jwb.x0(null, jwb.El, false);
    }

    public zx getAdapter() {
        return this.c;
    }

    public int getBackgroundColor() {
        if (e() && uma.r0) {
            if (this.n) {
                return jwb.x0(null, jwb.El, false);
            }
            return this.y;
        }
        return jwb.x0(null, jwb.El, false);
    }

    public float getListTop() {
        int i;
        if (b()) {
            dx dxVar = this.b;
            float height = dxVar.getHeight();
            for (int i2 = 0; i2 < dxVar.getChildCount(); i2++) {
                View childAt = dxVar.getChildAt(i2);
                if (dxVar.getLayoutManager() == null) {
                    i = 0;
                } else {
                    dxVar.getLayoutManager().getClass();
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

    public ye9 getListView() {
        return this.b;
    }

    public float getProgress() {
        uw0 webView;
        zx zxVar;
        int i;
        int A;
        View m;
        float min;
        ox oxVar = this.M.L;
        if (b()) {
            float f = this.K;
            if (f >= 0.0f) {
                return f;
            }
            pa6 pa6Var = this.d;
            int K0 = pa6Var.K0();
            View m2 = pa6Var.m(K0);
            if (m2 != null) {
                int[] iArr = this.c.K;
                dx dxVar = this.b;
                int i2 = 0;
                if (iArr == null) {
                    int M0 = pa6Var.M0();
                    if (oxVar != null) {
                        if (K0 < 1) {
                            K0 = 1;
                        }
                        if (M0 < 1) {
                            M0 = 1;
                        }
                    }
                    int A2 = pa6Var.A() - 2;
                    if (M0 >= A2) {
                        m = pa6Var.m(A2);
                    } else {
                        m = pa6Var.m(K0);
                    }
                    if (m != null) {
                        float width = getWidth() / (A - 1);
                        float measuredHeight = m.getMeasuredHeight();
                        if (M0 >= A2) {
                            min = (((A2 - K0) * width) * (dxVar.getMeasuredHeight() - m.getTop())) / measuredHeight;
                        } else {
                            min = (1.0f - ((Math.min(0, m.getTop() - dxVar.getPaddingTop()) + measuredHeight) / measuredHeight)) * width;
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
                    if (K0 != 0 || oxVar == null) {
                        i2 = -m2.getTop();
                    }
                    return Utilities.l((i + i2) / Math.max(1, zxVar.L - dxVar.getHeight()));
                }
            }
        } else if (e() && (webView = this.f.getWebView()) != null) {
            return webView.getScrollProgress();
        }
        return 0.0f;
    }

    public String getSubtitle() {
        uw0 webView;
        String uri;
        String[] split;
        su suVar;
        if (!e() || (webView = this.f.getWebView()) == null) {
            return "";
        }
        if (TextUtils.equals(this.H, webView.getUrl())) {
            return this.I;
        }
        try {
            String url = webView.getUrl();
            this.H = url;
            Uri parse = Uri.parse(zw0.r(url));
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
                        String a = v11.a(parse.getHost());
                        if (a.split("\\.").length > 2 && (suVar = this.M.i0) != null && xl5.h(a, suVar.F) > am.q.x - am.M(162.0f)) {
                            a = split[split.length - 2] + '.' + split[split.length - 1];
                        }
                        uri = v11.x(parse, null, "", a, null);
                    } catch (Exception e) {
                        lf4.g(e, false);
                    }
                    uri = URLDecoder.decode(uri.replaceAll("\\+", "%2b"), "UTF-8");
                }
            } catch (Exception e2) {
                lf4.g(e2, true);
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
        uw0 webView;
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

    public zw0 getWebContainer() {
        return this.f;
    }

    public uw0 getWebView() {
        l lVar = this.f;
        if (lVar != null) {
            return lVar.getWebView();
        }
        return null;
    }

    @Override
    public final void onAttachedToWindow() {
        yw ywVar;
        boolean z;
        super.onAttachedToWindow();
        if (this.n && (ywVar = this.r) != null) {
            int i = jwb.El;
            if (am.B(jwb.x0(null, i, false)) <= 0.721f) {
                z = true;
            } else {
                z = false;
            }
            ywVar.b(z, false);
            hxb.h(i, null, this.r);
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
            oVar.V((int) (((am.M(56.0f) - oVar.g0.h) * (f / getMeasuredWidth())) + oVar.g0.h));
        }
        ox oxVar = oVar.L;
        if (oxVar != null) {
            oxVar.A();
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

    public void setWeb(vw vwVar) {
        vw vwVar2 = this.L;
        if (vwVar2 != vwVar) {
            if (vwVar2 != null) {
                vwVar2.c(this);
            }
            this.L = vwVar;
            if (vwVar != null) {
                uw0 uw0Var = vwVar.b;
                if (uw0Var != null) {
                    uw0Var.onResume();
                    this.f.L(djc.t0, vwVar.b, vwVar.d, vwVar.x, false);
                    g(vwVar.q, true);
                    g(vwVar.r, false);
                } else {
                    String str = vwVar.x;
                    if (str != null) {
                        this.f.q(djc.t0, str, false);
                    }
                }
            }
            n6d n6dVar = this.F;
            if (n6dVar != null) {
                n6dVar.a();
                n6d n6dVar2 = this.F;
                TLRPC.TL_webPage tL_webPage = n6dVar2.j;
                if (tL_webPage != null) {
                    p6d.o(tL_webPage);
                    n6dVar2.j = null;
                }
                this.F = null;
            }
        }
    }
}
