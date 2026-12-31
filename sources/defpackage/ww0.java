package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebResourceResponse;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.net.HttpURLConnection;
import java.net.IDN;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.chromium.support_lib_boundary.ScriptHandlerBoundaryInterface;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;
public abstract class ww0 extends FrameLayout implements ss7, tue {
    public static boolean U0 = true;
    public static int V0;
    public static HashMap W0;
    public int A0;
    public boolean B0;
    public boolean C0;
    public float D0;
    public int E0;
    public boolean F0;
    public int G0;
    public int H;
    public Runnable H0;
    public int I;
    public boolean I0;
    public String J;
    public m8g J0;
    public String K;
    public String K0;
    public int L;
    public final Rect L0;
    public int M;
    public int M0;
    public String N;
    public uw0 N0;
    public String O;
    public final hv0 O0;
    public String P;
    public int P0;
    public int Q;
    public int Q0;
    public boolean R;
    public long R0;
    public boolean S;
    public final int S0;
    public long T;
    public vjf T0;
    public long U;
    public boolean V;
    public boolean W;
    public sw0 a;
    public boolean a0;
    public String b;
    public s8d b0;
    public aw0 c;
    public ft6 c0;
    public vw0 d;
    public Activity d0;
    public final wue e;
    public boolean e0;
    public final TextView f;
    public String f0;
    public bf g0;
    public boolean h;
    public int h0;
    public long i0;
    public long j0;
    public jb1 k0;
    public boolean l0;
    public String m0;
    public final gf1 n;
    public iq0 n0;
    public gs0 o0;
    public ar0 p0;
    public uu0 q0;
    public ijb r;
    public uu0 r0;
    public final jd0 s;
    public final boolean s0;
    public int t0;
    public boolean u0;
    public BotWebViewContainer$BotWebViewProxy v0;
    public boolean w;
    public long w0;
    public au2 x;
    public boolean x0;
    public ValueCallback y;
    public BotWebViewContainer$WebViewProxy y0;
    public sw0 z0;

    public ww0(int i, wue wueVar, Context context, boolean z) {
        super(context);
        gf1 gf1Var = new gf1();
        this.n = gf1Var;
        int i2 = ave.xi;
        this.H = h(i2);
        int i3 = ave.Bi;
        this.I = h(i3);
        this.J = "";
        this.L = h(i2);
        this.M = h(i3);
        this.N = "";
        this.O = "";
        this.Q = zhf.w0;
        this.E0 = -1;
        this.L0 = new Rect(0, 0, 0, 0);
        this.M0 = 0;
        this.O0 = new hv0(this, (byte) 2);
        this.P0 = -1;
        this.Q0 = 0;
        int i4 = V0;
        V0 = i4 + 1;
        this.S0 = i4;
        this.s0 = z;
        this.e = wueVar;
        e("created new webview container");
        if (context instanceof Activity) {
            this.d0 = (Activity) context;
        }
        gf1Var.k = false;
        gf1Var.b(i, 153);
        jd0 jd0Var = new jd0(this, context);
        this.s = jd0Var;
        int h = h(ave.tj);
        this.t0 = h;
        jd0Var.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
        jd0Var.getImageReceiver().V0 = true;
        addView(jd0Var, g2i.e(-1, -2, 48));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setText(rf6.M0(2131752856, null));
        bwe.X(textView, ave.s6, wueVar);
        textView.setTextSize(1, 15.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        int M = pm.M(16.0f);
        textView.setPadding(M, M, M, M);
        addView(textView, g2i.e(-1, -2, 17));
        setFocusable(false);
    }

    public static WebResourceResponse K(String str, String str2, Map map) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(j4h.x(Uri.parse(str2), "https", null, Q(pm.L0(str2, false)), null)).openConnection();
            httpURLConnection.setRequestMethod(str);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
            httpURLConnection.connect();
            return new WebResourceResponse(httpURLConnection.getContentType().split(";", 2)[0], httpURLConnection.getContentEncoding(), httpURLConnection.getInputStream());
        } catch (Exception e) {
            qe4.g(e, true);
            return null;
        }
    }

    public static String Q(String str) {
        try {
            str = IDN.toASCII(str, 1);
        } catch (Exception e) {
            qe4.g(e, true);
        }
        String[] split = str.split("\\.");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < split.length; i++) {
            if (i > 0) {
                sb.append("-d");
            }
            sb.append(split[i].replaceAll("\\-", "-h"));
        }
        sb.append(".");
        sb.append((String) gg7.w1(zhf.w0).r4.L2.g);
        return sb.toString();
    }

    public static String X(String str) {
        if (str == null) {
            return str;
        }
        if (n(Uri.parse(str))) {
            String L0 = pm.L0(str, false);
            try {
                L0 = IDN.toASCII(L0, 1);
            } catch (Exception unused) {
            }
            String Q = Q(L0);
            HashMap hashMap = W0;
            if (hashMap == null) {
                hashMap = new HashMap();
                W0 = hashMap;
            }
            hashMap.put(Q, L0);
            return j4h.x(Uri.parse(str), "https", null, Q, null);
        }
        return str;
    }

    public static String i(String str) {
        if (str != null && !str.isEmpty()) {
            Uri parse = Uri.parse(str);
            String scheme = parse.getScheme();
            String host = parse.getHost();
            int port = parse.getPort();
            if (scheme != null && host != null) {
                StringBuilder p = qp8.p(scheme, "://", host);
                if (port != -1 && ((!scheme.equalsIgnoreCase("http") || port != 80) && (!scheme.equalsIgnoreCase("https") || port != 443))) {
                    p.append(":");
                    p.append(port);
                }
                return p.toString();
            }
        }
        return null;
    }

    public static boolean n(Uri uri) {
        if ("tonsite".equals(uri.getScheme())) {
            return true;
        }
        String authority = uri.getAuthority();
        if (authority == null && uri.getScheme() == null) {
            authority = Uri.parse("http://" + uri.toString()).getAuthority();
        }
        if (authority != null) {
            if (authority.endsWith(".ton") || authority.endsWith(".adnl")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static String r(String str) {
        String str2;
        if (W0 == null || str == null) {
            return str;
        }
        String L0 = pm.L0(str, false);
        if (L0 != null) {
            if (L0.endsWith("." + ((String) gg7.w1(zhf.w0).r4.L2.g)) && (str2 = (String) W0.get(L0)) != null) {
                return j4h.x(Uri.parse(str), "tonsite", null, str2, null);
            }
            return str;
        }
        return str;
    }

    private void setupFlickerParams(boolean z) {
        int i;
        this.w = z;
        jd0 jd0Var = this.s;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) jd0Var.getLayoutParams();
        if (z) {
            i = 17;
        } else {
            i = 48;
        }
        layoutParams.gravity = i;
        if (z) {
            int M = pm.M(100.0f);
            layoutParams.height = M;
            layoutParams.width = M;
        } else {
            layoutParams.width = -1;
            layoutParams.height = -2;
        }
        jd0Var.requestLayout();
    }

    private void setupWebView(sw0 sw0Var) {
        V(sw0Var, null);
    }

    public static void t(int i, sw0 sw0Var, uw0 uw0Var, String str, JSONObject jSONObject) {
        if (sw0Var == null) {
            return;
        }
        ws7.f(i).d(new ic7(sw0Var, uw0Var, str, jSONObject, (byte) 15));
    }

    public static JSONObject x(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(str, obj);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public static JSONObject y(String str, Object obj, String str2, Object obj2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(str, obj);
            jSONObject.put(str2, obj2);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public static JSONObject z(String str, Object obj, String str2, Object obj2, String str3, Object obj3, String str4, Object obj4) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(str, obj);
            jSONObject.put(str2, obj2);
            jSONObject.put(str3, obj3);
            jSONObject.put(str4, obj4);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public final boolean A() {
        if (this.a != null && this.V) {
            v("back_button_pressed", null);
            return true;
        }
        return false;
    }

    public final void C(org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy r55, final defpackage.uw0 r56, java.lang.String r57, java.lang.String r58) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ww0.C(org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy, uw0, java.lang.String, java.lang.String):void");
    }

    public final void D(String str, String str2, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("slug", str);
            jSONObject.put("status", str2);
            v("invoice_closed", jSONObject);
            qe4.b("invoice_closed " + jSONObject);
            if (!z && Objects.equals(this.f0, str)) {
                this.f0 = null;
            }
        } catch (JSONException e) {
            qe4.g(e, true);
        }
    }

    public final void E(Uri uri, String str, boolean z, boolean z2, boolean z3) {
        if (System.currentTimeMillis() - this.T > 10000 && z2) {
            return;
        }
        this.T = 0L;
        boolean[] zArr = {false};
        if (j4h.g(uri, false, zArr) && !zArr[0] && this.c != null) {
            setKeyboardFocusable(false);
        }
        j4h.t(getContext(), uri, true, z, false, null, str, false, true, z3, false);
    }

    public abstract void H(sw0 sw0Var);

    public final void J() {
        e("preserveWebView");
        this.F0 = true;
        if (this.s0) {
            v("visibility_changed", x(Boolean.FALSE, "is_visible"));
            this.w0++;
        }
        sw0 sw0Var = this.a;
        if (sw0Var != null) {
            sw0Var.f(null, null);
            this.a.setCloseListener(null);
        }
        BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = this.v0;
        if (botWebViewContainer$BotWebViewProxy != null) {
            botWebViewContainer$BotWebViewProxy.a = null;
        }
        BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy = this.y0;
        if (botWebViewContainer$WebViewProxy != null) {
            botWebViewContainer$WebViewProxy.a = null;
        }
    }

    public final void L(int i, sw0 sw0Var, Object obj, String str, boolean z) {
        String str2;
        this.Q = i;
        this.F0 = false;
        boolean z2 = this.s0;
        if (z2) {
            this.w0++;
            this.x0 = z;
            if (z) {
                str2 = i(str);
            } else {
                str2 = null;
            }
            this.K0 = str2;
        }
        V(sw0Var, obj);
        if (z2) {
            v("visibility_changed", x(Boolean.TRUE, "is_visible"));
        }
    }

    public final void M(int i, boolean z) {
        if (!z && i == this.M0) {
            return;
        }
        v("content_safe_area_changed", z("left", 0, "top", Float.valueOf(i / pm.p), "right", 0, "bottom", 0));
        this.M0 = i;
    }

    public final void N(Rect rect, boolean z) {
        if (rect != null) {
            Rect rect2 = this.L0;
            if (z || !rect2.equals(rect)) {
                v("safe_area_changed", z("left", Float.valueOf(rect.left / pm.p), "top", Float.valueOf(rect.top / pm.p), "right", Float.valueOf(rect.right / pm.p), "bottom", Float.valueOf(rect.bottom / pm.p)));
                rect2.set(rect);
            }
        }
    }

    public final void O() {
        try {
            if (this.K != null) {
                C(this.v0, d(), "web_app_setup_main_button", this.K);
            }
            if (this.P != null) {
                C(this.v0, d(), "web_app_setup_secondary_button", this.P);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void P(uw0 uw0Var, uu0 uu0Var, String str) {
        wue wueVar;
        boolean z;
        boolean z2;
        if (uu0Var != null && this.b0 != null) {
            boolean z3 = true;
            try {
                JSONObject c = l8i.c(str);
                String string = c.getString("req_id");
                try {
                    String optString = c.optString("key");
                    if (optString == null) {
                        u(uw0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
                        return;
                    }
                    try {
                        ArrayList h = uu0Var.h(optString);
                        if (h.isEmpty()) {
                            u(uw0Var, "secure_storage_failed", y("req_id", string, "error", "RESTORE_UNAVAILABLE"));
                            return;
                        }
                        Context context = getContext();
                        nv0 nv0Var = new nv0(this, uw0Var, string, uu0Var, optString);
                        e T = LaunchActivity.T();
                        if (T != null) {
                            wueVar = T.getResourceProvider();
                        } else {
                            wueVar = null;
                        }
                        String[] strArr = new String[1];
                        boolean[] zArr = new boolean[1];
                        sy0 g = dd8.g(1, wueVar, context, false);
                        LinearLayout j = dd8.j(context, 1);
                        wf0 wf0Var = new wf0(context);
                        s8d b2 = gg7.w1(uu0Var.a).b2(Long.valueOf(uu0Var.b));
                        nd0 nd0Var = new nd0((wue) null);
                        nd0Var.p(b2);
                        wf0Var.g(b2, nd0Var);
                        j.addView(wf0Var, g2i.t(80, 80, 49, 0, 21, 0, 13));
                        int i = ave.A6;
                        TextView b = nci.b(context, 20.0f, i, true, null);
                        b.setText(rf6.M0(2131752933, null));
                        b.setGravity(17);
                        j.addView(b, g2i.t(-1, -2, 7, 32, 0, 32, 10));
                        TextView b3 = nci.b(context, 14.0f, i, false, null);
                        dd8.p(null, null, 2131752934, new Object[]{nth.G(null, null, b2)}, b3);
                        b3.setGravity(17);
                        j.addView(b3, g2i.t(-1, -2, 7, 32, 0, 32, 19));
                        hse hseVar = new hse(context, wueVar);
                        int i2 = -1;
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        hseVar.setBackground(new in2(colorDrawable, ave.X0(context, 2131231238, ave.u0(ave.V6, wueVar))));
                        bwe.x(hseVar, colorDrawable, ave.U6, wueVar, PorterDuff.Mode.SRC_IN);
                        hseVar.setFixedSize(12);
                        j.addView(hseVar, g2i.t(-1, 12, 7, 0, 0, 0, 0));
                        xi5 xi5Var = new xi5(context, wueVar);
                        xi5Var.setText(rf6.M0(2131752935, null));
                        j.addView(xi5Var, g2i.t(-1, -2, 7, 0, 0, 0, 0));
                        k61 k61Var = new k61(wueVar, context, true);
                        ArrayList arrayList = new ArrayList();
                        int i3 = 0;
                        while (i3 < h.size()) {
                            tu0 tu0Var = (tu0) h.get(i3);
                            boolean z4 = z3;
                            if (i3 < h.size() - 1) {
                                z2 = z4;
                            } else {
                                z2 = false;
                            }
                            su0 su0Var = new su0(tu0Var, z2, context);
                            int i4 = ave.c6;
                            nv0 nv0Var2 = nv0Var;
                            rq9 d0 = ave.d0(ave.u0(i4, wueVar), 2, i2);
                            xve M = bwe.M(i4);
                            su0Var.setBackground(d0);
                            bwe.j(su0Var, d0, null, M, wueVar);
                            int i5 = i2;
                            su0Var.setOnClickListener(new vh(strArr, tu0Var, arrayList, k61Var, (byte) 5));
                            j.addView(su0Var, g2i.o(i5, 56));
                            arrayList.add(su0Var);
                            i3++;
                            nv0Var = nv0Var2;
                            i2 = i5;
                            z3 = z4;
                        }
                        nv0 nv0Var3 = nv0Var;
                        k61Var.i(rf6.M0(2131752937, null), false, z3);
                        if (strArr[0] != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        k61Var.setEnabled(z);
                        j.addView(k61Var, g2i.t(-1, 48, 7, 8, 8, 8, 4));
                        g.Q = j;
                        g.F(ave.b5);
                        k61Var.setOnClickListener(new vh(zArr, nv0Var3, strArr, g, (byte) 6));
                        g.setOnDismissListener(new ah(zArr, nv0Var3, (byte) 6));
                        g.show();
                    } catch (Exception e) {
                        u(uw0Var, "secure_storage_failed", y("req_id", string, "error", e.getMessage()));
                    }
                } catch (Exception unused) {
                    u(uw0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
                }
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
        }
    }

    public final void R(String[] strArr, au2 au2Var) {
        for (String str : strArr) {
            if (getContext().checkSelfPermission(str) != 0) {
                this.c0 = new ft6(this, au2Var, strArr, (byte) 29);
                Activity activity = this.d0;
                if (activity != null) {
                    activity.requestPermissions(strArr, 4000);
                    return;
                }
                return;
            }
        }
        au2Var.accept(Boolean.TRUE);
    }

    public void S(String str, boolean z) {
        boolean z2;
        boolean z3;
        sw0 sw0Var = this.a;
        if (sw0Var != null && sw0Var.canGoBack()) {
            z2 = false;
        } else {
            z2 = true;
        }
        sw0 sw0Var2 = this.a;
        if (sw0Var2 != null && sw0Var2.canGoForward()) {
            z3 = false;
        } else {
            z3 = true;
        }
        G(z2, z3);
        sw0 sw0Var3 = this.a;
        if (sw0Var3 != null) {
            sw0Var3.b = true;
        }
        if (this.R) {
            e("setPageLoaded: already loaded");
            return;
        }
        jd0 jd0Var = this.s;
        if (z && sw0Var3 != null && jd0Var != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.a, property, 1.0f), ObjectAnimator.ofFloat(jd0Var, property, 0.0f));
            animatorSet.addListener(new g0(this, (byte) 27));
            animatorSet.start();
        } else {
            if (sw0Var3 != null) {
                sw0Var3.setAlpha(1.0f);
            }
            if (jd0Var != null) {
                jd0Var.setAlpha(0.0f);
                jd0Var.setVisibility(8);
            }
        }
        this.b = str;
        e("setPageLoaded: isPageLoaded = true!");
        this.R = true;
        this.c.getClass();
    }

    public final void T(uw0 uw0Var, uu0 uu0Var, String str, String str2, String str3) {
        if (uu0Var != null && this.b0 != null) {
            try {
                JSONObject c = l8i.c(str);
                String string = c.getString("req_id");
                try {
                    String optString = c.optString("key");
                    if (optString == null) {
                        u(uw0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                        return;
                    }
                    try {
                        try {
                            uu0Var.n(optString, c.optString("value"));
                            u(uw0Var, str2, x(string, "req_id"));
                        } catch (RuntimeException e) {
                            u(uw0Var, str3, y("req_id", string, "error", e.getMessage()));
                        }
                    } catch (Exception unused) {
                        u(uw0Var, str3, y("req_id", string, "error", "VALUE_INVALID"));
                    }
                } catch (Exception unused2) {
                    u(uw0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                }
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
        }
    }

    public final void U() {
        sw0 sw0Var = this.a;
        if (sw0Var != null && this.s0) {
            sw0Var.removeJavascriptInterface("TelegramWebviewProxy");
            if (!i8g.a("WEB_MESSAGE_LISTENER")) {
                e("Bot WebMessageListener is unsupported; native bridge disabled");
                return;
            }
            Set singleton = Collections.singleton("*");
            sw0 sw0Var2 = this.a;
            if (!sw0Var2.V) {
                f8g.a(sw0Var2, "TelegramWebviewProxyMessage", singleton, new uf0(sw0Var2, (byte) 16));
                this.a.V = true;
            }
            if (i8g.a("DOCUMENT_START_SCRIPT")) {
                sw0 sw0Var3 = this.a;
                if (sw0Var3.W == null) {
                    boolean z = f8g.a;
                    if (i8g.d.b()) {
                        sw0Var3.W = new g88((ScriptHandlerBoundaryInterface) uz0.a(ScriptHandlerBoundaryInterface.class, f8g.c(sw0Var3).a.addDocumentStartJavaScript("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};", (String[]) singleton.toArray(new String[0]))), (byte) 21);
                        return;
                    }
                    w7g.c("This method is not supported by the current version of the framework and the current WebView APK");
                }
            }
        }
    }

    public final void V(defpackage.sw0 r12, java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ww0.V(sw0, java.lang.Object):void");
    }

    public final void W(int i, bf bfVar, Runnable runnable) {
        if (bfVar != null && !k(i)) {
            bfVar.setOnDismissListener(new ah(this, runnable, (byte) 7));
            this.g0 = bfVar;
            bfVar.n0 = false;
            bfVar.show();
            if (this.P0 != i) {
                this.P0 = i;
                this.Q0 = 0;
                this.R0 = 0L;
            }
            this.Q0++;
        }
    }

    public final void Y(String str) {
        String str2;
        String M0 = rf6.M0(2131743292, "UnknownError");
        if (str != null) {
            str2 = ": ".concat(str);
        } else {
            str2 = "";
        }
        g(M0.concat(str2));
    }

    public final void a() {
        if (this.a == null && !this.h) {
            try {
                setupWebView(null);
            } catch (Throwable th) {
                qe4.g(th, true);
                this.s.setVisibility(8);
                this.h = true;
                this.f.setVisibility(0);
                sw0 sw0Var = this.a;
                if (sw0Var != null) {
                    removeView(sw0Var);
                }
            }
        }
    }

    public final void b(uw0 uw0Var, uu0 uu0Var, String str, String str2, String str3) {
        if (uu0Var != null && this.b0 != null) {
            try {
                String string = l8i.c(str).getString("req_id");
                try {
                    uu0Var.m(new JSONObject());
                    u(uw0Var, str2, x(string, "req_id"));
                } catch (RuntimeException e) {
                    u(uw0Var, str3, y("req_id", string, "error", e.getMessage()));
                }
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
        }
    }

    public final void c() {
        if (this.b0 == null) {
            return;
        }
        iq0 iq0Var = this.n0;
        if (iq0Var == null) {
            this.n0 = iq0.b(getContext(), this.Q, this.b0.id);
        } else {
            iq0Var.f();
        }
    }

    public final uw0 d() {
        sw0 sw0Var = this.a;
        long j = this.w0;
        boolean z = this.x0;
        String str = this.K0;
        ?? obj = new Object();
        obj.c = this;
        obj.d = sw0Var;
        obj.a = j;
        obj.b = z;
        obj.e = str;
        return obj;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ft6 ft6Var;
        Uri[] uriArr;
        if (i == ws7.w4) {
            sw0 sw0Var = this.a;
            if (sw0Var != null) {
                sw0Var.setBackgroundColor(h(ave.X5));
            }
            if (!this.u0) {
                int i3 = ave.tj;
                int h = h(i3);
                this.t0 = h;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN);
                jd0 jd0Var = this.s;
                jd0Var.setColorFilter(porterDuffColorFilter);
                ijb ijbVar = this.r;
                if (ijbVar != null) {
                    ijbVar.m = Integer.valueOf(this.t0);
                    this.r.d(1.0f, i3, this.e);
                }
                jd0Var.invalidate();
            }
            w();
            return;
        }
        if (i == ws7.l5) {
            int intValue = ((Integer) objArr[0]).intValue();
            int intValue2 = ((Integer) objArr[1]).intValue();
            Intent intent = (Intent) objArr[2];
            if (intValue == 3000 && this.y != null) {
                if (intValue2 == -1 && intent != null) {
                    if (intent.getClipData() != null) {
                        ClipData clipData = intent.getClipData();
                        uriArr = new Uri[clipData.getItemCount()];
                        for (int i4 = 0; i4 < clipData.getItemCount(); i4++) {
                            uriArr[i4] = clipData.getItemAt(i4).getUri();
                        }
                    } else if (intent.getData() != null) {
                        uriArr = new Uri[]{intent.getData()};
                    }
                    this.y.onReceiveValue(uriArr);
                    this.y = null;
                }
                uriArr = null;
                this.y.onReceiveValue(uriArr);
                this.y = null;
            }
        } else if (i == ws7.m5) {
            int intValue3 = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue3 == 4000 && (ft6Var = this.c0) != null) {
                ft6Var.run();
                this.c0 = null;
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.s) {
            if (this.w) {
                canvas.save();
                canvas.translate(0.0f, (a.getCurrentActionBarHeight() - ((View) getParent()).getTranslationY()) / 2.0f);
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            if (this.w) {
                canvas.restore();
            }
            if (!this.w) {
                RectF rectF = pm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                this.n.a(0.0f, canvas, rectF, this);
                invalidate();
            }
            return drawChild;
        } else if (view == this.f) {
            canvas.save();
            canvas.translate(0.0f, (a.getCurrentActionBarHeight() - ((View) getParent()).getTranslationY()) / 2.0f);
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        } else {
            if (view == this.a) {
                if (!pm.n0) {
                    if (getLayerType() == 2 && !canvas.isHardwareAccelerated()) {
                        return true;
                    }
                } else {
                    return true;
                }
            }
            return super.drawChild(canvas, view, j);
        }
    }

    public final void e(String str) {
        qe4.b("[webviewcontainer] #" + this.S0 + " " + str);
    }

    public final void f() {
        e("destroyWebView preserving=" + this.F0);
        sw0 sw0Var = this.a;
        if (sw0Var != null) {
            if (sw0Var.getParent() != null) {
                removeView(this.a);
            }
            if (!this.F0) {
                this.a.destroy();
                I(this.a);
            }
            this.R = false;
            if (this.n0 != null) {
                this.n0 = null;
            }
            if (this.q0 != null) {
                this.q0 = null;
            }
            if (this.r0 != null) {
                this.r0 = null;
            }
            gs0 gs0Var = this.o0;
            if (gs0Var != null) {
                gs0Var.f.remove(this.O0);
                this.o0 = null;
                this.N0 = null;
            }
        }
    }

    public final void g(String str) {
        new j41(this, this.e).Q(2131624012, 36, str).j();
    }

    public BotWebViewContainer$BotWebViewProxy getBotProxy() {
        return this.v0;
    }

    public int getMinHeight() {
        if (getParent() instanceof l22) {
            l22 l22Var = (l22) getParent();
            if (l22Var.N) {
                return (int) ((l22Var.getMeasuredHeight() - l22Var.getOffsetY()) + this.D0);
            }
            return 0;
        }
        return 0;
    }

    public String getOriginHost() {
        sw0 sw0Var = this.a;
        if (sw0Var == null) {
            return null;
        }
        return i(sw0Var.getUrl());
    }

    public BotWebViewContainer$WebViewProxy getProxy() {
        return this.y0;
    }

    public String getTrustedOrigin() {
        return this.K0;
    }

    public String getUrlLoaded() {
        return this.b;
    }

    public sw0 getWebView() {
        return this.a;
    }

    public final int h(int i) {
        wue wueVar = this.e;
        if (wueVar != null) {
            return wueVar.h(i);
        }
        return ave.v0(null, i, false);
    }

    public final void j(uw0 uw0Var, uu0 uu0Var, String str, String str2, String str3) {
        Object obj;
        JSONObject jSONObject;
        if (uu0Var != null && this.b0 != null) {
            try {
                JSONObject c = l8i.c(str);
                String string = c.getString("req_id");
                try {
                    String optString = c.optString("key");
                    if (optString == null) {
                        u(uw0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                        return;
                    }
                    try {
                        Pair f = uu0Var.f(optString);
                        if (uu0Var.d && (obj = f.first) == null) {
                            Object obj2 = f.second;
                            try {
                                jSONObject = new JSONObject();
                                jSONObject.put("req_id", string);
                                jSONObject.put("value", obj);
                                jSONObject.put("can_restore", obj2);
                            } catch (Exception unused) {
                                jSONObject = null;
                            }
                            u(uw0Var, str2, jSONObject);
                            return;
                        }
                        u(uw0Var, str2, y("req_id", string, "value", f.first));
                    } catch (RuntimeException e) {
                        u(uw0Var, str3, y("req_id", string, "error", e.getMessage()));
                    }
                } catch (Exception unused2) {
                    u(uw0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                }
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
        }
    }

    public final boolean k(int i) {
        if (this.g0 != null || (this.R0 > 0 && System.currentTimeMillis() < this.R0)) {
            return true;
        }
        if (this.P0 != i || this.Q0 <= 3) {
            return false;
        }
        this.R0 = System.currentTimeMillis() + 3000;
        this.Q0 = 0;
        return true;
    }

    public final void l(boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        invalidate();
        if ((this.R || z2) && (z3 = this.s0) && (getParent() instanceof l22)) {
            l22 l22Var = (l22) getParent();
            if (z) {
                if (l22Var.getSwipeOffsetY() == l22Var.getTopActionBarOffsetY() + (-l22Var.getOffsetY())) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                this.S = z4;
            }
            int max = Math.max(getMinHeight(), (int) (l22Var.getTopActionBarOffsetY() + ((l22Var.getMeasuredHeight() - l22Var.getOffsetY()) - l22Var.getSwipeOffsetY()) + this.D0));
            if (z2 || max != this.A0 || this.B0 != z || this.C0 != this.S) {
                this.A0 = max;
                this.B0 = z;
                this.C0 = this.S;
                String str = "{height:" + (max / pm.p) + ",is_state_stable:" + z + ",is_expanded:" + this.S + "}";
                if (z3 && !o()) {
                    e("notifyEvent viewport_changed dropped for untrusted document");
                } else {
                    ws7.f(this.Q).d(new pv0(this, zo6.o("window.Telegram.WebView.receiveEvent('viewport_changed', ", str, ");"), (byte) 0));
                }
            }
        }
    }

    public final boolean m(uw0 uw0Var) {
        boolean z;
        if (uw0Var != null) {
            String str = (String) uw0Var.e;
            if (((ww0) uw0Var.c) == this && ((sw0) uw0Var.d) == this.a && uw0Var.a == this.w0 && (z = uw0Var.b) == this.x0) {
                if (z) {
                    if (!TextUtils.isEmpty(str) && TextUtils.equals(str, this.K0) && TextUtils.equals(str, getOriginHost())) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean o() {
        if (this.a == null) {
            return false;
        }
        if (this.x0) {
            if (TextUtils.isEmpty(this.K0) || !TextUtils.equals(this.K0, getOriginHost())) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e("attached");
        ws7.e().b(this, ws7.w4);
        ws7.e().b(this, ws7.l5);
        ws7.e().b(this, ws7.m5);
        setTag(2131296353, new pz(this, (byte) 2));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e("detached");
        ws7.e().n(this, ws7.w4);
        ws7.e().n(this, ws7.l5);
        ws7.e().n(this, ws7.m5);
        setTag(2131296353, null);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = this.E0;
        if (i3 >= 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        }
        super.onMeasure(i, i2);
        this.n.f = getMeasuredWidth();
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (!this.e0) {
            l(true, false);
        }
    }

    public final void p(int i, long j) {
        mkb mkbVar;
        qlb qlbVar;
        klb klbVar;
        okb okbVar;
        s8d b2 = gg7.w1(i).b2(Long.valueOf(j));
        t8d c2 = gg7.w1(i).c2(j);
        String p = iif.p(b2);
        jd0 jd0Var = this.s;
        if (p != null && p.equals("DurgerKingBot")) {
            jd0Var.setVisibility(0);
            jd0Var.setAlpha(1.0f);
            jd0Var.p(null, null, jjb.g(2131624006, Integer.valueOf(h(ave.U6))));
            setupFlickerParams(false);
            return;
        }
        ArrayList<mkb> arrayList = cw6.e0(i).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                mkb mkbVar2 = arrayList.get(i2);
                i2++;
                mkbVar = mkbVar2;
                if (mkbVar.bot_id == j) {
                    break;
                }
            } else {
                mkbVar = null;
                break;
            }
        }
        boolean z = true;
        if (mkbVar != null) {
            ArrayList<okb> arrayList2 = mkbVar.icons;
            int size2 = arrayList2.size();
            int i3 = 0;
            while (true) {
                if (i3 < size2) {
                    okb okbVar2 = arrayList2.get(i3);
                    i3++;
                    okbVar = okbVar2;
                    if (okbVar.name.equals("placeholder_static")) {
                        break;
                    }
                } else {
                    okbVar = null;
                    break;
                }
            }
            if (okbVar == null) {
                okbVar = cw6.m0(mkbVar);
            } else {
                z = false;
            }
            if (okbVar != null) {
                jd0Var.setVisibility(0);
                jd0Var.setAlpha(1.0f);
                jd0Var.n(tq5.c(okbVar.icon), null, null, mkbVar);
                setupFlickerParams(z);
                return;
            }
            return;
        }
        wue wueVar = this.e;
        if (c2 != null && (qlbVar = c2.bot_info) != null && (klbVar = qlbVar.app_settings) != null && klbVar.placeholder_svg_path != null) {
            jd0Var.setVisibility(0);
            jd0Var.setAlpha(1.0f);
            ijb i4 = jjb.i(512, 512, c2.bot_info.app_settings.placeholder_svg_path);
            this.r = i4;
            if (i4 != null) {
                i4.m = Integer.valueOf(this.t0);
                this.r.d(1.0f, ave.tj, wueVar);
            }
            jd0Var.p(null, null, this.r);
            setupFlickerParams(true);
            return;
        }
        Path path = new Path();
        RectF rectF = pm.P;
        rectF.set(106.66499f, 106.66499f, 240.355f, 240.355f);
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(271.645f, 106.66499f, 405.335f, 240.355f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(106.66499f, 271.645f, 240.355f, 405.335f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(271.645f, 271.645f, 405.335f, 405.335f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        jd0Var.setVisibility(0);
        jd0Var.setAlpha(1.0f);
        ijb i5 = jjb.i(512, 512, path);
        this.r = i5;
        if (i5 != null) {
            i5.m = Integer.valueOf(this.t0);
            this.r.d(1.0f, ave.tj, wueVar);
        }
        jd0Var.p(null, null, this.r);
        setupFlickerParams(true);
    }

    public final void q(int i, String str, boolean z) {
        String str2;
        this.Q = i;
        if (this.s0) {
            this.w0++;
            this.x0 = z;
            if (z) {
                str2 = i(str);
            } else {
                str2 = null;
            }
            this.K0 = str2;
            if (this.a != null) {
                U();
            }
        }
        ws7.f(i).d(new pv0(this, str, (byte) 1));
    }

    public final void s(uw0 uw0Var) {
        if (this.b0 != null) {
            c();
            iq0 iq0Var = this.n0;
            if (iq0Var == null) {
                return;
            }
            try {
                u(uw0Var, "biometry_info_received", iq0Var.e());
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    public void setBotUser(s8d s8dVar) {
        this.b0 = s8dVar;
    }

    public void setDelegate(aw0 aw0Var) {
        this.c = aw0Var;
    }

    public void setFlickerViewColor(int i) {
        int a;
        if (pm.B(i) > 0.7f) {
            a = ave.a(0.0f, -0.15f, i);
        } else {
            a = ave.a(0.025f, 0.15f, i);
        }
        if (this.t0 == a) {
            return;
        }
        this.t0 = a;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(a, PorterDuff.Mode.SRC_IN);
        jd0 jd0Var = this.s;
        jd0Var.setColorFilter(porterDuffColorFilter);
        ijb ijbVar = this.r;
        if (ijbVar != null) {
            ijbVar.m = Integer.valueOf(this.t0);
            this.r.d(1.0f, ave.tj, this.e);
        }
        this.u0 = true;
        jd0Var.invalidate();
        invalidate();
    }

    public void setForceHeight(int i) {
        if (this.E0 == i) {
            return;
        }
        this.E0 = i;
        requestLayout();
    }

    public void setIsBackButtonVisible(boolean z) {
        this.V = z;
    }

    public void setOnCloseRequestedListener(Runnable runnable) {
        this.H0 = runnable;
        sw0 sw0Var = this.a;
        if (sw0Var != null) {
            sw0Var.setCloseListener(runnable);
        }
    }

    public void setOnVerifiedAge(vjf vjfVar) {
        this.T0 = vjfVar;
    }

    public void setOpener(sw0 sw0Var) {
        sw0 sw0Var2;
        this.z0 = sw0Var;
        if (!this.s0 && (sw0Var2 = this.a) != null) {
            sw0Var2.f = sw0Var;
        }
    }

    public void setParentActivity(Activity activity) {
        this.d0 = activity;
    }

    public void setViewPortByMeasureSuppressed(boolean z) {
        this.e0 = z;
    }

    public void setViewPortHeightOffset(float f) {
        this.D0 = f;
    }

    public void setWasOpenedByBot(m8g m8gVar) {
        this.J0 = m8gVar;
    }

    public void setWasOpenedByLinkIntent(boolean z) {
        this.I0 = z;
    }

    public void setWebViewProgressListener(au2 au2Var) {
        this.x = au2Var;
    }

    public void setWebViewScrollListener(vw0 vw0Var) {
        this.d = vw0Var;
        sw0 sw0Var = this.a;
        if (sw0Var != null) {
            sw0Var.f(this, vw0Var);
        }
    }

    public final void u(uw0 uw0Var, String str, JSONObject jSONObject) {
        if (!m(uw0Var)) {
            e("notifyEvent " + str + " dropped after document change");
            return;
        }
        v(str, jSONObject);
    }

    @Override
    public final void updateColors() {
        jd0 jd0Var;
        int h;
        try {
            if (this.a != null && (h = h(ave.X5)) != this.G0) {
                this.G0 = h;
                this.a.setBackgroundColor(h);
            }
            if (!this.u0 && (jd0Var = this.s) != null) {
                int i = this.t0;
                int i2 = ave.tj;
                if (i != h(i2)) {
                    int h2 = h(i2);
                    this.t0 = h2;
                    jd0Var.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
                    ijb ijbVar = this.r;
                    if (ijbVar != null) {
                        ijbVar.m = Integer.valueOf(this.t0);
                    }
                    jd0Var.invalidate();
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void v(String str, JSONObject jSONObject) {
        if (this.s0 && !o()) {
            e("notifyEvent " + str + " dropped for untrusted document");
            return;
        }
        e("notifyEvent " + str);
        ws7.f(this.Q).d(new pv0(this, "window.Telegram.WebView.receiveEvent('" + str + "', " + jSONObject + ");", (byte) 0));
    }

    public final void w() {
        JSONObject jSONObject;
        JSONObject u;
        try {
            u = cy0.u(this.e, true);
        } catch (Exception e) {
            qe4.g(e, true);
        }
        if (u != null) {
            jSONObject = new JSONObject().put("theme_params", u);
            v("theme_changed", jSONObject);
        }
        jSONObject = new JSONObject();
        v("theme_changed", jSONObject);
    }

    public void F() {
    }

    public void I(sw0 sw0Var) {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setKeyboardFocusable(boolean z) {
    }

    public void B(boolean z, String str) {
    }

    public void G(boolean z, boolean z2) {
    }
}
