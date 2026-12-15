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
    public j8d F;
    public boolean G;
    public String H;
    public String I;
    public boolean J;
    public float K;
    public ww L;
    public final o M;
    public int a;
    public final ex b;
    public final ay c;
    public final lb6 d;
    public final fx e;
    public final l f;
    public boolean h;
    public boolean n;
    public zw r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    public m(o oVar, Activity activity) {
        super(activity);
        boolean z;
        this.M = oVar;
        int i = vxb.yl;
        this.x = vxb.v0(null, i, false);
        int v0 = vxb.v0(null, i, false);
        this.y = v0;
        this.E = v0;
        this.G = false;
        this.K = -1.0f;
        ex exVar = new ex(this, activity);
        this.b = exVar;
        exVar.setClipToPadding(false);
        exVar.setPadding(0, bm.M(56.0f), 0, 0);
        exVar.setTopGlowOffset(bm.M(56.0f));
        ((ve3) exVar.getItemAnimator()).C = false;
        if (oVar.L != null) {
            z = true;
        } else {
            z = false;
        }
        ay ayVar = new ay(oVar, activity, z);
        this.c = ayVar;
        exVar.setAdapter(ayVar);
        lb6 lb6Var = new lb6(1, false);
        this.d = lb6Var;
        exVar.setLayoutManager(lb6Var);
        exVar.setOnScrollListener(new defpackage.y(this, (byte) 4));
        addView(exVar, x2f.c(-1.0f, -1));
        ?? v32Var = new v32(getContext());
        this.e = v32Var;
        v32Var.setShouldWaitWebViewScroll(true);
        v32Var.setFullSize(true);
        v32Var.setAllowFullSizeSwipe(true);
        l lVar = new l(this, getContext(), vxb.v0(null, vxb.X5, false));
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
                        fx fxVar = mVar.e;
                        mVar.f.l(false, false);
                        zw zwVar = mVar.r;
                        if (zwVar != null) {
                            zwVar.a.setTranslationY(((fxVar.getTopActionBarOffsetY() + (-fxVar.getOffsetY())) - fxVar.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.M.d0();
                        return;
                }
            }
        });
        lVar.setWebViewProgressListener(new dx(this, (byte) 0));
        lVar.setDelegate(new gx(this));
        lVar.setWebViewScrollListener(new vv9(this, (byte) 6));
        v32Var.addView(lVar, x2f.c(-1.0f, -1));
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
                        fx fxVar = mVar.e;
                        mVar.f.l(false, false);
                        zw zwVar = mVar.r;
                        if (zwVar != null) {
                            zwVar.a.setTranslationY(((fxVar.getTopActionBarOffsetY() + (-fxVar.getOffsetY())) - fxVar.getSwipeOffsetY()) / 2.0f);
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
                        fx fxVar = mVar.e;
                        mVar.f.l(false, false);
                        zw zwVar = mVar.r;
                        if (zwVar != null) {
                            zwVar.a.setTranslationY(((fxVar.getTopActionBarOffsetY() + (-fxVar.getOffsetY())) - fxVar.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.M.d0();
                        return;
                }
            }
        });
        v32Var.setTopActionBarOffsetY(bm.M(56.0f) + bm.m);
        addView((View) v32Var, x2f.c(-1.0f, -1));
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
        int i = vxb.yl;
        this.x = vxb.v0(null, i, false);
        int v0 = vxb.v0(null, i, false);
        this.y = v0;
        this.E = v0;
        zw zwVar = this.r;
        if (zwVar != null) {
            if (bm.B(v0) <= 0.721f) {
                z = true;
            } else {
                z = false;
            }
            zwVar.b(z, true);
            this.r.setBackgroundColor(this.y);
            zw zwVar2 = this.r;
            this.n = false;
            bm.W3(zwVar2, false, 1.0f, true, false);
        }
        ay ayVar = this.c;
        ayVar.F = null;
        ayVar.e.clear();
        ayVar.f.clear();
        ayVar.s.clear();
        ayVar.w.clear();
        ayVar.h.clear();
        ayVar.r.clear();
        ayVar.n.clear();
        ayVar.y.clear();
        ayVar.x.clear();
        ayVar.G = null;
        ayVar.f();
        invalidate();
    }

    public final boolean b() {
        if (this.a == 0) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        ay ayVar;
        TLRPC.WebPage webPage;
        TL_iv.Page page;
        if (!e() && (ayVar = this.c) != null && (webPage = ayVar.F) != null && (page = webPage.cached_page) != null && page.local != null) {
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
            px pxVar = this.M.L;
            int i2 = 0;
            if (pxVar != null) {
                i = 1;
            } else {
                i = 0;
            }
            if (pxVar != null) {
                i2 = bm.M(32.0f);
            }
            this.d.g1(i, i2);
        } else if (e()) {
            fx fxVar = this.e;
            fxVar.setSwipeOffsetY(fxVar.getTopActionBarOffsetY() + (-fxVar.getOffsetY()));
        }
    }

    public final void g(int i, boolean z) {
        o oVar = this.M;
        px pxVar = oVar.L;
        if (z) {
            int s = vxb.s(vxb.v0(null, vxb.yl, false), i);
            this.x = s;
            if (this == oVar.v0[0]) {
                if (doa.r0) {
                    oVar.i0.d(s, true);
                }
                if (pxVar != null) {
                    pxVar.u();
                }
            }
        } else {
            int s2 = vxb.s(-1, i);
            this.y = s2;
            if (this == oVar.v0[0]) {
                if (doa.r0) {
                    oVar.i0.setMenuColors(s2);
                }
                if (pxVar != null) {
                    pxVar.u();
                }
            }
        }
        oVar.d0();
    }

    public int getActionBarColor() {
        if (e() && doa.r0) {
            return this.x;
        }
        return vxb.v0(null, vxb.yl, false);
    }

    public ay getAdapter() {
        return this.c;
    }

    public int getBackgroundColor() {
        if (e() && doa.r0) {
            if (this.n) {
                return vxb.v0(null, vxb.yl, false);
            }
            return this.y;
        }
        return vxb.v0(null, vxb.yl, false);
    }

    public float getListTop() {
        int i;
        if (b()) {
            ex exVar = this.b;
            float height = exVar.getHeight();
            for (int i2 = 0; i2 < exVar.getChildCount(); i2++) {
                View childAt = exVar.getChildAt(i2);
                if (exVar.getLayoutManager() == null) {
                    i = 0;
                } else {
                    exVar.getLayoutManager().getClass();
                    i = RecyclerView.W(childAt).f;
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

    public ag9 getListView() {
        return this.b;
    }

    public float getProgress() {
        uw0 webView;
        ay ayVar;
        int i;
        int A;
        View m;
        float min;
        px pxVar = this.M.L;
        if (b()) {
            float f = this.K;
            if (f >= 0.0f) {
                return f;
            }
            lb6 lb6Var = this.d;
            int K0 = lb6Var.K0();
            View m2 = lb6Var.m(K0);
            if (m2 != null) {
                int[] iArr = this.c.K;
                ex exVar = this.b;
                int i2 = 0;
                if (iArr == null) {
                    int M0 = lb6Var.M0();
                    if (pxVar != null) {
                        if (K0 < 1) {
                            K0 = 1;
                        }
                        if (M0 < 1) {
                            M0 = 1;
                        }
                    }
                    int A2 = lb6Var.A() - 2;
                    if (M0 >= A2) {
                        m = lb6Var.m(A2);
                    } else {
                        m = lb6Var.m(K0);
                    }
                    if (m != null) {
                        float width = getWidth() / (A - 1);
                        float measuredHeight = m.getMeasuredHeight();
                        if (M0 >= A2) {
                            min = (((A2 - K0) * width) * (exVar.getMeasuredHeight() - m.getTop())) / measuredHeight;
                        } else {
                            min = (1.0f - ((Math.min(0, m.getTop() - exVar.getPaddingTop()) + measuredHeight) / measuredHeight)) * width;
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
                    if (K0 != 0 || pxVar == null) {
                        i2 = -m2.getTop();
                    }
                    return Utilities.l((i + i2) / Math.max(1, ayVar.L - exVar.getHeight()));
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
        tu tuVar;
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
                        if (a.split("\\.").length > 2 && (tuVar = this.M.i0) != null && sm5.h(a, tuVar.F) > bm.q.x - bm.M(162.0f)) {
                            a = split[split.length - 2] + '.' + split[split.length - 1];
                        }
                        uri = v11.x(parse, null, "", a, null);
                    } catch (Exception e) {
                        zf4.g(e, false);
                    }
                    uri = URLDecoder.decode(uri.replaceAll("\\+", "%2b"), "UTF-8");
                }
            } catch (Exception e2) {
                zf4.g(e2, true);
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
        zw zwVar;
        boolean z;
        super.onAttachedToWindow();
        if (this.n && (zwVar = this.r) != null) {
            int i = vxb.yl;
            if (bm.B(vxb.v0(null, i, false)) <= 0.721f) {
                z = true;
            } else {
                z = false;
            }
            zwVar.b(z, false);
            xyb.h(i, null, this.r);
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
            oVar.V((int) (((bm.M(56.0f) - oVar.g0.h) * (f / getMeasuredWidth())) + oVar.g0.h));
        }
        px pxVar = oVar.L;
        if (pxVar != null) {
            pxVar.A();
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

    public void setWeb(ww wwVar) {
        ww wwVar2 = this.L;
        if (wwVar2 != wwVar) {
            if (wwVar2 != null) {
                wwVar2.c(this);
            }
            this.L = wwVar;
            if (wwVar != null) {
                uw0 uw0Var = wwVar.b;
                l lVar = this.f;
                if (uw0Var != null) {
                    uw0Var.onResume();
                    lVar.L(wkc.t0, wwVar.b, wwVar.d, wwVar.x, false);
                    g(wwVar.q, true);
                    g(wwVar.r, false);
                } else {
                    String str = wwVar.x;
                    if (str != null) {
                        lVar.q(wkc.t0, str, false);
                    }
                }
            }
            j8d j8dVar = this.F;
            if (j8dVar != null) {
                j8dVar.a();
                j8d j8dVar2 = this.F;
                TLRPC.TL_webPage tL_webPage = j8dVar2.j;
                if (tL_webPage != null) {
                    l8d.o(tL_webPage);
                    j8dVar2.j = null;
                }
                this.F = null;
            }
        }
    }
}
