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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;
public abstract class zw0 extends FrameLayout implements qv7, zxb {
    public static boolean R0 = true;
    public static int S0;
    public static HashMap T0;
    public float A0;
    public int B0;
    public boolean C0;
    public int D0;
    public int E;
    public Runnable E0;
    public int F;
    public boolean F0;
    public String G;
    public mad G0;
    public String H;
    public String H0;
    public int I;
    public final Rect I0;
    public int J;
    public int J0;
    public String K;
    public ww0 K0;
    public String L;
    public final kv0 L0;
    public String M;
    public int M0;
    public int N;
    public int N0;
    public boolean O;
    public long O0;
    public boolean P;
    public final int P0;
    public long Q;
    public zmc Q0;
    public long R;
    public boolean S;
    public boolean T;
    public boolean U;
    public TLRPC.User V;
    public ly6 W;
    public uw0 a;
    public Activity a0;
    public String b;
    public boolean b0;
    public cw0 c;
    public String c0;
    public yw0 d;
    public de d0;
    public final cyb e;
    public int e0;
    public final TextView f;
    public long f0;
    public long g0;
    public boolean h;
    public vb1 h0;
    public boolean i0;
    public String j0;
    public dq0 k0;
    public cs0 l0;
    public vq0 m0;
    public final tf1 n;
    public xu0 n0;
    public xu0 o0;
    public final boolean p0;
    public int q0;
    public nqb r;
    public boolean r0;
    public final vc0 s;
    public BotWebViewContainer$BotWebViewProxy s0;
    public long t0;
    public boolean u0;
    public BotWebViewContainer$WebViewProxy v0;
    public boolean w;
    public uw0 w0;
    public fw2 x;
    public int x0;
    public ValueCallback y;
    public boolean y0;
    public boolean z0;

    public zw0(int i, cyb cybVar, Context context, boolean z) {
        super(context);
        tf1 tf1Var = new tf1();
        this.n = tf1Var;
        int i2 = gyb.xi;
        this.E = h(i2);
        int i3 = gyb.Bi;
        this.F = h(i3);
        this.G = "";
        this.I = h(i2);
        this.J = h(i3);
        this.K = "";
        this.L = "";
        this.N = ilc.t0;
        this.B0 = -1;
        this.I0 = new Rect(0, 0, 0, 0);
        this.J0 = 0;
        this.L0 = new kv0(this, (byte) 2);
        this.M0 = -1;
        this.N0 = 0;
        int i4 = S0;
        S0 = i4 + 1;
        this.P0 = i4;
        this.p0 = z;
        this.e = cybVar;
        e("created new webview container");
        if (context instanceof Activity) {
            this.a0 = (Activity) context;
        }
        tf1Var.k = false;
        tf1Var.b(i, 153);
        vc0 vc0Var = new vc0(this, context);
        this.s = vc0Var;
        int h = h(gyb.tj);
        this.q0 = h;
        vc0Var.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
        vc0Var.getImageReceiver().S0 = true;
        addView(vc0Var, l3f.e(-1, -2, 48));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setText(ki6.M0(2131752888, null));
        izb.X(textView, gyb.s6, cybVar);
        textView.setTextSize(1, 15.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        int M = bm.M(16.0f);
        textView.setPadding(M, M, M, M);
        addView(textView, l3f.e(-1, -2, 17));
        setFocusable(false);
    }

    public static WebResourceResponse K(String str, String str2, Map map) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(v11.x(Uri.parse(str2), "https", null, Q(bm.K0(str2, false)), null)).openConnection();
            httpURLConnection.setRequestMethod(str);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
            httpURLConnection.connect();
            return new WebResourceResponse(httpURLConnection.getContentType().split(";", 2)[0], httpURLConnection.getContentEncoding(), httpURLConnection.getInputStream());
        } catch (Exception e) {
            cg4.g(e, true);
            return null;
        }
    }

    public static String Q(String str) {
        try {
            str = IDN.toASCII(str, 1);
        } catch (Exception e) {
            cg4.g(e, true);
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
        sb.append(oj7.s1(ilc.t0).n4.C2.f);
        return sb.toString();
    }

    public static String X(String str) {
        if (str == null) {
            return str;
        }
        if (n(Uri.parse(str))) {
            String K0 = bm.K0(str, false);
            try {
                K0 = IDN.toASCII(K0, 1);
            } catch (Exception unused) {
            }
            String Q = Q(K0);
            HashMap hashMap = T0;
            if (hashMap == null) {
                hashMap = new HashMap();
                T0 = hashMap;
            }
            hashMap.put(Q, K0);
            return v11.x(Uri.parse(str), "https", null, Q, null);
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
                StringBuilder p = ft8.p(scheme, "://", host);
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
        if (T0 == null || str == null) {
            return str;
        }
        String K0 = bm.K0(str, false);
        if (K0 != null) {
            if (K0.endsWith("." + oj7.s1(ilc.t0).n4.C2.f) && (str2 = (String) T0.get(K0)) != null) {
                return v11.x(Uri.parse(str), "tonsite", null, str2, null);
            }
            return str;
        }
        return str;
    }

    private void setupFlickerParams(boolean z) {
        int i;
        this.w = z;
        vc0 vc0Var = this.s;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vc0Var.getLayoutParams();
        if (z) {
            i = 17;
        } else {
            i = 48;
        }
        layoutParams.gravity = i;
        if (z) {
            int M = bm.M(100.0f);
            layoutParams.height = M;
            layoutParams.width = M;
        } else {
            layoutParams.width = -1;
            layoutParams.height = -2;
        }
        vc0Var.requestLayout();
    }

    private void setupWebView(uw0 uw0Var) {
        V(uw0Var, null);
    }

    public static void t(int i, uw0 uw0Var, ww0 ww0Var, String str, JSONObject jSONObject) {
        if (uw0Var == null) {
            return;
        }
        uv7.f(i).d(new eg7(uw0Var, ww0Var, str, jSONObject, (byte) 15));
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
        if (this.a != null && this.S) {
            v("back_button_pressed", null);
            return true;
        }
        return false;
    }

    public final void C(org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy r56, final defpackage.ww0 r57, java.lang.String r58, java.lang.String r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw0.C(org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy, ww0, java.lang.String, java.lang.String):void");
    }

    public final void D(String str, String str2, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("slug", str);
            jSONObject.put("status", str2);
            v("invoice_closed", jSONObject);
            cg4.b("invoice_closed " + jSONObject);
            if (!z && Objects.equals(this.c0, str)) {
                this.c0 = null;
            }
        } catch (JSONException e) {
            cg4.g(e, true);
        }
    }

    public final void E(Uri uri, String str, boolean z, boolean z2, boolean z3) {
        if (System.currentTimeMillis() - this.Q > 10000 && z2) {
            return;
        }
        this.Q = 0L;
        boolean[] zArr = {false};
        if (v11.g(uri, false, zArr) && !zArr[0] && this.c != null) {
            setKeyboardFocusable(false);
        }
        v11.t(getContext(), uri, true, z, false, null, str, false, true, z3, false);
    }

    public abstract void H(uw0 uw0Var);

    public final void J() {
        e("preserveWebView");
        this.C0 = true;
        if (this.p0) {
            v("visibility_changed", x(Boolean.FALSE, "is_visible"));
            this.t0++;
        }
        uw0 uw0Var = this.a;
        if (uw0Var != null) {
            uw0Var.f(null, null);
            this.a.setCloseListener(null);
        }
        BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = this.s0;
        if (botWebViewContainer$BotWebViewProxy != null) {
            botWebViewContainer$BotWebViewProxy.a = null;
        }
        BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy = this.v0;
        if (botWebViewContainer$WebViewProxy != null) {
            botWebViewContainer$WebViewProxy.a = null;
        }
    }

    public final void L(int i, uw0 uw0Var, Object obj, String str, boolean z) {
        String str2;
        this.N = i;
        this.C0 = false;
        boolean z2 = this.p0;
        if (z2) {
            this.t0++;
            this.u0 = z;
            if (z) {
                str2 = i(str);
            } else {
                str2 = null;
            }
            this.H0 = str2;
        }
        V(uw0Var, obj);
        if (z2) {
            v("visibility_changed", x(Boolean.TRUE, "is_visible"));
        }
    }

    public final void M(int i, boolean z) {
        if (!z && i == this.J0) {
            return;
        }
        v("content_safe_area_changed", z("left", 0, "top", Float.valueOf(i / bm.p), "right", 0, "bottom", 0));
        this.J0 = i;
    }

    public final void N(Rect rect, boolean z) {
        if (rect != null) {
            Rect rect2 = this.I0;
            if (z || !rect2.equals(rect)) {
                v("safe_area_changed", z("left", Float.valueOf(rect.left / bm.p), "top", Float.valueOf(rect.top / bm.p), "right", Float.valueOf(rect.right / bm.p), "bottom", Float.valueOf(rect.bottom / bm.p)));
                rect2.set(rect);
            }
        }
    }

    public final void O() {
        try {
            if (this.H != null) {
                C(this.s0, d(), "web_app_setup_main_button", this.H);
            }
            if (this.M != null) {
                C(this.s0, d(), "web_app_setup_secondary_button", this.M);
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void P(ww0 ww0Var, xu0 xu0Var, String str) {
        cyb cybVar;
        boolean z;
        boolean z2;
        if (xu0Var != null && this.V != null) {
            boolean z3 = true;
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("req_id");
                try {
                    String optString = jSONObject.optString("key");
                    if (optString == null) {
                        u(ww0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
                        return;
                    }
                    try {
                        ArrayList h = xu0Var.h(optString);
                        if (h.isEmpty()) {
                            u(ww0Var, "secure_storage_failed", y("req_id", string, "error", "RESTORE_UNAVAILABLE"));
                            return;
                        }
                        Context context = getContext();
                        qv0 qv0Var = new qv0(this, ww0Var, string, xu0Var, optString);
                        e S = LaunchActivity.S();
                        if (S != null) {
                            cybVar = S.getResourceProvider();
                        } else {
                            cybVar = null;
                        }
                        String[] strArr = new String[1];
                        boolean[] zArr = new boolean[1];
                        vy0 g = ss9.g(1, cybVar, context, false);
                        LinearLayout i = ss9.i(context, 1);
                        mf0 mf0Var = new mf0(context);
                        TLRPC.User X1 = oj7.s1(xu0Var.a).X1(Long.valueOf(xu0Var.b));
                        ad0 ad0Var = new ad0((cyb) null);
                        ad0Var.q(X1);
                        mf0Var.g(X1, ad0Var);
                        i.addView(mf0Var, l3f.t(80, 80, 49, 0, 21, 0, 13));
                        int i2 = gyb.A6;
                        TextView b = obf.b(context, 20.0f, i2, true, null);
                        b.setText(ki6.M0(2131752965, null));
                        b.setGravity(17);
                        i.addView(b, l3f.t(-1, -2, 7, 32, 0, 32, 10));
                        TextView b2 = obf.b(context, 14.0f, i2, false, null);
                        ss9.q(null, null, 2131752966, new Object[]{si3.G(null, null, X1)}, b2);
                        b2.setGravity(17);
                        i.addView(b2, l3f.t(-1, -2, 7, 32, 0, 32, 19));
                        qvb qvbVar = new qvb(context, cybVar);
                        int i3 = -1;
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        qvbVar.setBackground(new lp2(colorDrawable, gyb.V0(context, 2131231235, gyb.u0(gyb.V6, cybVar))));
                        izb.x(qvbVar, colorDrawable, gyb.U6, cybVar, PorterDuff.Mode.SRC_IN);
                        qvbVar.setFixedSize(12);
                        i.addView(qvbVar, l3f.t(-1, 12, 7, 0, 0, 0, 0));
                        yl5 yl5Var = new yl5(context, cybVar);
                        yl5Var.setText(ki6.M0(2131752967, null));
                        i.addView(yl5Var, l3f.t(-1, -2, 7, 0, 0, 0, 0));
                        o61 o61Var = new o61(cybVar, context, true);
                        ArrayList arrayList = new ArrayList();
                        int i4 = 0;
                        while (i4 < h.size()) {
                            wu0 wu0Var = (wu0) h.get(i4);
                            boolean z4 = z3;
                            if (i4 < h.size() - 1) {
                                z2 = z4;
                            } else {
                                z2 = false;
                            }
                            vu0 vu0Var = new vu0(wu0Var, z2, context);
                            int i5 = gyb.c6;
                            qv0 qv0Var2 = qv0Var;
                            zv9 c0 = gyb.c0(gyb.u0(i5, cybVar), 2, i3);
                            ezb M = izb.M(i5);
                            vu0Var.setBackground(c0);
                            izb.j(vu0Var, c0, null, M, cybVar);
                            int i6 = i3;
                            vu0Var.setOnClickListener(new wg(strArr, wu0Var, arrayList, o61Var, (byte) 5));
                            i.addView(vu0Var, l3f.o(i6, 56));
                            arrayList.add(vu0Var);
                            i4++;
                            qv0Var = qv0Var2;
                            i3 = i6;
                            z3 = z4;
                        }
                        qv0 qv0Var3 = qv0Var;
                        o61Var.i(ki6.M0(2131752969, null), false, z3);
                        if (strArr[0] != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        o61Var.setEnabled(z);
                        i.addView(o61Var, l3f.t(-1, 48, 7, 8, 8, 8, 4));
                        g.N = i;
                        g.I(gyb.b5);
                        o61Var.setOnClickListener(new wg(zArr, qv0Var3, strArr, g, (byte) 6));
                        g.setOnDismissListener(new bg(zArr, qv0Var3, (byte) 6));
                        g.show();
                    } catch (Exception e) {
                        u(ww0Var, "secure_storage_failed", y("req_id", string, "error", e.getMessage()));
                    }
                } catch (Exception unused) {
                    u(ww0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
                }
            } catch (Exception e2) {
                cg4.g(e2, true);
            }
        }
    }

    public final void R(String[] strArr, fw2 fw2Var) {
        for (String str : strArr) {
            if (getContext().checkSelfPermission(str) != 0) {
                this.W = new ly6(this, fw2Var, strArr, (byte) 28);
                Activity activity = this.a0;
                if (activity != null) {
                    activity.requestPermissions(strArr, 4000);
                    return;
                }
                return;
            }
        }
        fw2Var.accept(Boolean.TRUE);
    }

    public void S(String str, boolean z) {
        boolean z2;
        boolean z3;
        uw0 uw0Var = this.a;
        if (uw0Var != null && uw0Var.canGoBack()) {
            z2 = false;
        } else {
            z2 = true;
        }
        uw0 uw0Var2 = this.a;
        if (uw0Var2 != null && uw0Var2.canGoForward()) {
            z3 = false;
        } else {
            z3 = true;
        }
        G(z2, z3);
        uw0 uw0Var3 = this.a;
        if (uw0Var3 != null) {
            uw0Var3.b = true;
        }
        if (this.O) {
            e("setPageLoaded: already loaded");
            return;
        }
        vc0 vc0Var = this.s;
        if (z && uw0Var3 != null && vc0Var != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.a, property, 1.0f), ObjectAnimator.ofFloat(vc0Var, property, 0.0f));
            animatorSet.addListener(new h0(this, (byte) 26));
            animatorSet.start();
        } else {
            if (uw0Var3 != null) {
                uw0Var3.setAlpha(1.0f);
            }
            if (vc0Var != null) {
                vc0Var.setAlpha(0.0f);
                vc0Var.setVisibility(8);
            }
        }
        this.b = str;
        e("setPageLoaded: isPageLoaded = true!");
        this.O = true;
        this.c.getClass();
    }

    public final void T(ww0 ww0Var, xu0 xu0Var, String str, String str2, String str3) {
        if (xu0Var != null && this.V != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("req_id");
                try {
                    String optString = jSONObject.optString("key");
                    if (optString == null) {
                        u(ww0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                        return;
                    }
                    try {
                        try {
                            xu0Var.n(optString, jSONObject.optString("value"));
                            u(ww0Var, str2, x(string, "req_id"));
                        } catch (RuntimeException e) {
                            u(ww0Var, str3, y("req_id", string, "error", e.getMessage()));
                        }
                    } catch (Exception unused) {
                        u(ww0Var, str3, y("req_id", string, "error", "VALUE_INVALID"));
                    }
                } catch (Exception unused2) {
                    u(ww0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                }
            } catch (Exception e2) {
                cg4.g(e2, true);
            }
        }
    }

    public final void U() {
        uw0 uw0Var = this.a;
        if (uw0Var != null && this.p0) {
            uw0Var.removeJavascriptInterface("TelegramWebviewProxy");
            if (!iad.a("WEB_MESSAGE_LISTENER")) {
                e("Bot WebMessageListener is unsupported; native bridge disabled");
                return;
            }
            Set singleton = Collections.singleton("*");
            uw0 uw0Var2 = this.a;
            if (!uw0Var2.S) {
                fad.a(uw0Var2, "TelegramWebviewProxyMessage", singleton, new mh0(uw0Var2, (byte) 14));
                this.a.S = true;
            }
            if (iad.a("DOCUMENT_START_SCRIPT")) {
                uw0 uw0Var3 = this.a;
                if (uw0Var3.T == null) {
                    boolean z = fad.a;
                    if (iad.d.b()) {
                        uw0Var3.T = new nx8((ScriptHandlerBoundaryInterface) yz0.a(ScriptHandlerBoundaryInterface.class, fad.c(uw0Var3).a.addDocumentStartJavaScript("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};", (String[]) singleton.toArray(new String[0]))), (byte) 13);
                        return;
                    }
                    rfc.g("This method is not supported by the current version of the framework and the current WebView APK");
                }
            }
        }
    }

    public final void V(defpackage.uw0 r12, java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw0.V(uw0, java.lang.Object):void");
    }

    public final void W(int i, de deVar, Runnable runnable) {
        if (deVar != null && !k(i)) {
            deVar.setOnDismissListener(new bg(this, runnable, (byte) 7));
            this.d0 = deVar;
            deVar.k0 = false;
            deVar.show();
            if (this.M0 != i) {
                this.M0 = i;
                this.N0 = 0;
                this.O0 = 0L;
            }
            this.N0++;
        }
    }

    public final void Y(String str) {
        String str2;
        String M0 = ki6.M0(2131743437, "UnknownError");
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
                cg4.g(th, true);
                this.s.setVisibility(8);
                this.h = true;
                this.f.setVisibility(0);
                uw0 uw0Var = this.a;
                if (uw0Var != null) {
                    removeView(uw0Var);
                }
            }
        }
    }

    public final void b(ww0 ww0Var, xu0 xu0Var, String str, String str2, String str3) {
        if (xu0Var != null && this.V != null) {
            try {
                String string = new JSONObject(str).getString("req_id");
                try {
                    xu0Var.m(new JSONObject());
                    u(ww0Var, str2, x(string, "req_id"));
                } catch (RuntimeException e) {
                    u(ww0Var, str3, y("req_id", string, "error", e.getMessage()));
                }
            } catch (Exception e2) {
                cg4.g(e2, true);
            }
        }
    }

    public final void c() {
        if (this.V == null) {
            return;
        }
        dq0 dq0Var = this.k0;
        if (dq0Var == null) {
            this.k0 = dq0.b(getContext(), this.N, this.V.id);
        } else {
            dq0Var.f();
        }
    }

    public final ww0 d() {
        uw0 uw0Var = this.a;
        long j = this.t0;
        boolean z = this.u0;
        String str = this.H0;
        ?? obj = new Object();
        obj.c = this;
        obj.d = uw0Var;
        obj.a = j;
        obj.b = z;
        obj.e = str;
        return obj;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ly6 ly6Var;
        Uri[] uriArr;
        if (i == uv7.s4) {
            uw0 uw0Var = this.a;
            if (uw0Var != null) {
                uw0Var.setBackgroundColor(h(gyb.X5));
            }
            if (!this.r0) {
                int i3 = gyb.tj;
                int h = h(i3);
                this.q0 = h;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN);
                vc0 vc0Var = this.s;
                vc0Var.setColorFilter(porterDuffColorFilter);
                nqb nqbVar = this.r;
                if (nqbVar != null) {
                    nqbVar.n = Integer.valueOf(this.q0);
                    this.r.e(i3, this.e, 1.0f, false);
                }
                vc0Var.invalidate();
            }
            w();
        } else if (i == uv7.h5) {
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
        } else if (i == uv7.i5) {
            int intValue3 = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue3 == 4000 && (ly6Var = this.W) != null) {
                ly6Var.run();
                this.W = null;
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
                RectF rectF = bm.P;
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
                if (!bm.n0) {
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
        cg4.b("[webviewcontainer] #" + this.P0 + " " + str);
    }

    public final void f() {
        e("destroyWebView preserving=" + this.C0);
        uw0 uw0Var = this.a;
        if (uw0Var != null) {
            if (uw0Var.getParent() != null) {
                removeView(this.a);
            }
            if (!this.C0) {
                this.a.destroy();
                I(this.a);
            }
            this.O = false;
            if (this.k0 != null) {
                this.k0 = null;
            }
            if (this.n0 != null) {
                this.n0 = null;
            }
            if (this.o0 != null) {
                this.o0 = null;
            }
            cs0 cs0Var = this.l0;
            if (cs0Var != null) {
                cs0Var.f.remove(this.L0);
                this.l0 = null;
                this.K0 = null;
            }
        }
    }

    public final void g(String str) {
        new m41(this, this.e).Q(2131624012, 36, str).j();
    }

    public BotWebViewContainer$BotWebViewProxy getBotProxy() {
        return this.s0;
    }

    public int getMinHeight() {
        if (getParent() instanceof v32) {
            v32 v32Var = (v32) getParent();
            if (v32Var.K) {
                return (int) ((v32Var.getMeasuredHeight() - v32Var.getOffsetY()) + this.A0);
            }
            return 0;
        }
        return 0;
    }

    public String getOriginHost() {
        uw0 uw0Var = this.a;
        if (uw0Var == null) {
            return null;
        }
        return i(uw0Var.getUrl());
    }

    public BotWebViewContainer$WebViewProxy getProxy() {
        return this.v0;
    }

    public String getTrustedOrigin() {
        return this.H0;
    }

    public String getUrlLoaded() {
        return this.b;
    }

    public uw0 getWebView() {
        return this.a;
    }

    public final int h(int i) {
        cyb cybVar = this.e;
        if (cybVar != null) {
            return cybVar.i(i);
        }
        return gyb.v0(null, i, false);
    }

    public final void j(ww0 ww0Var, xu0 xu0Var, String str, String str2, String str3) {
        Object obj;
        JSONObject jSONObject;
        if (xu0Var != null && this.V != null) {
            try {
                JSONObject jSONObject2 = new JSONObject(str);
                String string = jSONObject2.getString("req_id");
                try {
                    String optString = jSONObject2.optString("key");
                    if (optString == null) {
                        u(ww0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                        return;
                    }
                    try {
                        Pair f = xu0Var.f(optString);
                        if (xu0Var.d && (obj = f.first) == null) {
                            Object obj2 = f.second;
                            try {
                                jSONObject = new JSONObject();
                                jSONObject.put("req_id", string);
                                jSONObject.put("value", obj);
                                jSONObject.put("can_restore", obj2);
                            } catch (Exception unused) {
                                jSONObject = null;
                            }
                            u(ww0Var, str2, jSONObject);
                            return;
                        }
                        u(ww0Var, str2, y("req_id", string, "value", f.first));
                    } catch (RuntimeException e) {
                        u(ww0Var, str3, y("req_id", string, "error", e.getMessage()));
                    }
                } catch (Exception unused2) {
                    u(ww0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                }
            } catch (Exception e2) {
                cg4.g(e2, true);
            }
        }
    }

    public final boolean k(int i) {
        if (this.d0 != null || (this.O0 > 0 && System.currentTimeMillis() < this.O0)) {
            return true;
        }
        if (this.M0 != i || this.N0 <= 3) {
            return false;
        }
        this.O0 = System.currentTimeMillis() + 3000;
        this.N0 = 0;
        return true;
    }

    public final void l(boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        invalidate();
        if ((this.O || z2) && (z3 = this.p0) && (getParent() instanceof v32)) {
            v32 v32Var = (v32) getParent();
            if (z) {
                if (v32Var.getSwipeOffsetY() == v32Var.getTopActionBarOffsetY() + (-v32Var.getOffsetY())) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                this.P = z4;
            }
            int max = Math.max(getMinHeight(), (int) (v32Var.getTopActionBarOffsetY() + ((v32Var.getMeasuredHeight() - v32Var.getOffsetY()) - v32Var.getSwipeOffsetY()) + this.A0));
            if (z2 || max != this.x0 || this.y0 != z || this.z0 != this.P) {
                this.x0 = max;
                this.y0 = z;
                this.z0 = this.P;
                String str = "{height:" + (max / bm.p) + ",is_state_stable:" + z + ",is_expanded:" + this.P + "}";
                if (z3 && !o()) {
                    e("notifyEvent viewport_changed dropped for untrusted document");
                } else {
                    uv7.f(this.N).d(new sv0(this, jo4.x("window.Telegram.WebView.receiveEvent('viewport_changed', ", str, ");"), (byte) 0));
                }
            }
        }
    }

    public final boolean m(ww0 ww0Var) {
        boolean z;
        if (ww0Var != null) {
            String str = (String) ww0Var.e;
            if (((zw0) ww0Var.c) == this && ((uw0) ww0Var.d) == this.a && ww0Var.a == this.t0 && (z = ww0Var.b) == this.u0) {
                if (z) {
                    if (!TextUtils.isEmpty(str) && TextUtils.equals(str, this.H0) && TextUtils.equals(str, getOriginHost())) {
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
        if (this.u0) {
            if (TextUtils.isEmpty(this.H0) || !TextUtils.equals(this.H0, getOriginHost())) {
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
        uv7.e().b(this, uv7.s4);
        uv7.e().b(this, uv7.h5);
        uv7.e().b(this, uv7.i5);
        setTag(2131296353, new dz(this, (byte) 2));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e("detached");
        uv7.e().n(this, uv7.s4);
        uv7.e().n(this, uv7.h5);
        uv7.e().n(this, uv7.i5);
        setTag(2131296353, null);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = this.B0;
        if (i3 >= 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        }
        super.onMeasure(i, i2);
        this.n.f = getMeasuredWidth();
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (!this.b0) {
            l(true, false);
        }
    }

    public final void p(int i, long j) {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        TL_bots.BotInfo botInfo;
        TL_bots.botAppSettings botappsettings;
        TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon;
        TLRPC.User X1 = oj7.s1(i).X1(Long.valueOf(j));
        TLRPC.UserFull Y1 = oj7.s1(i).Y1(j);
        String p = wlc.p(X1);
        vc0 vc0Var = this.s;
        if (p != null && p.equals("DurgerKingBot")) {
            vc0Var.setVisibility(0);
            vc0Var.setAlpha(1.0f);
            vc0Var.p(null, null, oqb.g(2131624006, Integer.valueOf(h(gyb.U6))));
            setupFlickerParams(false);
            return;
        }
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = sy6.d0(i).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
                i2++;
                tL_attachMenuBot = tL_attachMenuBot2;
                if (tL_attachMenuBot.bot_id == j) {
                    break;
                }
            } else {
                tL_attachMenuBot = null;
                break;
            }
        }
        boolean z = true;
        if (tL_attachMenuBot != null) {
            ArrayList<TLRPC.TL_attachMenuBotIcon> arrayList2 = tL_attachMenuBot.icons;
            int size2 = arrayList2.size();
            int i3 = 0;
            while (true) {
                if (i3 < size2) {
                    TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon2 = arrayList2.get(i3);
                    i3++;
                    tL_attachMenuBotIcon = tL_attachMenuBotIcon2;
                    if (tL_attachMenuBotIcon.name.equals("placeholder_static")) {
                        break;
                    }
                } else {
                    tL_attachMenuBotIcon = null;
                    break;
                }
            }
            if (tL_attachMenuBotIcon == null) {
                tL_attachMenuBotIcon = sy6.l0(tL_attachMenuBot);
            } else {
                z = false;
            }
            if (tL_attachMenuBotIcon != null) {
                vc0Var.setVisibility(0);
                vc0Var.setAlpha(1.0f);
                vc0Var.n(vt5.b(tL_attachMenuBotIcon.icon), null, null, tL_attachMenuBot);
                setupFlickerParams(z);
                return;
            }
            return;
        }
        cyb cybVar = this.e;
        if (Y1 != null && (botInfo = Y1.bot_info) != null && (botappsettings = botInfo.app_settings) != null && botappsettings.placeholder_svg_path != null) {
            vc0Var.setVisibility(0);
            vc0Var.setAlpha(1.0f);
            nqb i4 = oqb.i(512, 512, Y1.bot_info.app_settings.placeholder_svg_path);
            this.r = i4;
            if (i4 != null) {
                i4.n = Integer.valueOf(this.q0);
                this.r.e(gyb.tj, cybVar, 1.0f, false);
            }
            vc0Var.p(null, null, this.r);
            setupFlickerParams(true);
            return;
        }
        Path path = new Path();
        RectF rectF = bm.P;
        rectF.set(106.66499f, 106.66499f, 240.355f, 240.355f);
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(271.645f, 106.66499f, 405.335f, 240.355f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(106.66499f, 271.645f, 240.355f, 405.335f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(271.645f, 271.645f, 405.335f, 405.335f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        vc0Var.setVisibility(0);
        vc0Var.setAlpha(1.0f);
        nqb i5 = oqb.i(512, 512, path);
        this.r = i5;
        if (i5 != null) {
            i5.n = Integer.valueOf(this.q0);
            this.r.e(gyb.tj, cybVar, 1.0f, false);
        }
        vc0Var.p(null, null, this.r);
        setupFlickerParams(true);
    }

    public final void q(int i, String str, boolean z) {
        String str2;
        this.N = i;
        if (this.p0) {
            this.t0++;
            this.u0 = z;
            if (z) {
                str2 = i(str);
            } else {
                str2 = null;
            }
            this.H0 = str2;
            if (this.a != null) {
                U();
            }
        }
        uv7.f(i).d(new sv0(this, str, (byte) 1));
    }

    public final void s(ww0 ww0Var) {
        if (this.V != null) {
            c();
            dq0 dq0Var = this.k0;
            if (dq0Var == null) {
                return;
            }
            try {
                u(ww0Var, "biometry_info_received", dq0Var.e());
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    public void setBotUser(TLRPC.User user) {
        this.V = user;
    }

    public void setDelegate(cw0 cw0Var) {
        this.c = cw0Var;
    }

    public void setFlickerViewColor(int i) {
        int a;
        if (bm.B(i) > 0.7f) {
            a = gyb.a(0.0f, -0.15f, i);
        } else {
            a = gyb.a(0.025f, 0.15f, i);
        }
        if (this.q0 == a) {
            return;
        }
        this.q0 = a;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(a, PorterDuff.Mode.SRC_IN);
        vc0 vc0Var = this.s;
        vc0Var.setColorFilter(porterDuffColorFilter);
        nqb nqbVar = this.r;
        if (nqbVar != null) {
            nqbVar.n = Integer.valueOf(this.q0);
            this.r.e(gyb.tj, this.e, 1.0f, false);
        }
        this.r0 = true;
        vc0Var.invalidate();
        invalidate();
    }

    public void setForceHeight(int i) {
        if (this.B0 == i) {
            return;
        }
        this.B0 = i;
        requestLayout();
    }

    public void setIsBackButtonVisible(boolean z) {
        this.S = z;
    }

    public void setOnCloseRequestedListener(Runnable runnable) {
        this.E0 = runnable;
        uw0 uw0Var = this.a;
        if (uw0Var != null) {
            uw0Var.setCloseListener(runnable);
        }
    }

    public void setOnVerifiedAge(zmc zmcVar) {
        this.Q0 = zmcVar;
    }

    public void setOpener(uw0 uw0Var) {
        uw0 uw0Var2;
        this.w0 = uw0Var;
        if (!this.p0 && (uw0Var2 = this.a) != null) {
            uw0Var2.f = uw0Var;
        }
    }

    public void setParentActivity(Activity activity) {
        this.a0 = activity;
    }

    public void setViewPortByMeasureSuppressed(boolean z) {
        this.b0 = z;
    }

    public void setViewPortHeightOffset(float f) {
        this.A0 = f;
    }

    public void setWasOpenedByBot(mad madVar) {
        this.G0 = madVar;
    }

    public void setWasOpenedByLinkIntent(boolean z) {
        this.F0 = z;
    }

    public void setWebViewProgressListener(fw2 fw2Var) {
        this.x = fw2Var;
    }

    public void setWebViewScrollListener(yw0 yw0Var) {
        this.d = yw0Var;
        uw0 uw0Var = this.a;
        if (uw0Var != null) {
            uw0Var.f(this, yw0Var);
        }
    }

    public final void u(ww0 ww0Var, String str, JSONObject jSONObject) {
        if (!m(ww0Var)) {
            e("notifyEvent " + str + " dropped after document change");
            return;
        }
        v(str, jSONObject);
    }

    @Override
    public final void updateColors() {
        vc0 vc0Var;
        int h;
        try {
            if (this.a != null && (h = h(gyb.X5)) != this.D0) {
                this.D0 = h;
                this.a.setBackgroundColor(h);
            }
            if (!this.r0 && (vc0Var = this.s) != null) {
                int i = this.q0;
                int i2 = gyb.tj;
                if (i != h(i2)) {
                    int h2 = h(i2);
                    this.q0 = h2;
                    vc0Var.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
                    nqb nqbVar = this.r;
                    if (nqbVar != null) {
                        nqbVar.n = Integer.valueOf(this.q0);
                    }
                    vc0Var.invalidate();
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void v(String str, JSONObject jSONObject) {
        if (this.p0 && !o()) {
            e("notifyEvent " + str + " dropped for untrusted document");
            return;
        }
        e("notifyEvent " + str);
        uv7.f(this.N).d(new sv0(this, "window.Telegram.WebView.receiveEvent('" + str + "', " + jSONObject + ");", (byte) 0));
    }

    public final void w() {
        JSONObject jSONObject;
        JSONObject u;
        try {
            u = fy0.u(this.e, true);
        } catch (Exception e) {
            cg4.g(e, true);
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

    public void I(uw0 uw0Var) {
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
