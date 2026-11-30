package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.text.Editable;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import java.io.Serializable;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.xml.sax.Attributes;
public final class zj2 implements ux2, c2d, cr2, e7e, p5c, d30, az1, i30, zy8, yb2, tq5, sw8, bl0, lea, m23 {
    public final byte a;
    public static final zj2 b = new zj2((byte) 1);
    public static final String[] c = new String[0];
    public static final zj2 d = new zj2((byte) 3);
    public static final zj2 e = new zj2((byte) 4);
    public static final zj2 f = new zj2((byte) 5);
    public static final zj2 h = new zj2((byte) 6);
    public static final zj2 n = new zj2((byte) 7);
    public static final zj2 r = new zj2((byte) 8);
    public static final zj2 s = new zj2((byte) 9);
    public static final zj2 w = new zj2((byte) 10);
    public static final zj2 x = new zj2((byte) 11);
    public static final zj2 y = new zj2((byte) 12);
    public static final zj2 E = new zj2((byte) 13);

    public zj2() {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    public static px2 X1(Editable editable, int i) {
        Object[] objArr = (px2[]) editable.getSpans(0, editable.length(), px2.class);
        if (objArr.length != 0) {
            for (int length = objArr.length; length > 0; length--) {
                int i2 = length - 1;
                if (editable.getSpanFlags(objArr[i2]) == 17) {
                    px2 px2Var = objArr[i2];
                    if (px2Var.a == i) {
                        return px2Var;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static boolean Y1(boolean z, String str, Editable editable, Attributes attributes) {
        byte b2;
        Object obj = null;
        boolean z2 = false;
        if (str.startsWith("animated-emoji")) {
            if (z) {
                String a = ox2.a("data-document-id", attributes);
                if (a != null) {
                    editable.setSpan(new gm(Long.parseLong(a), (Paint.FontMetricsInt) null), editable.length(), editable.length(), 17);
                    return true;
                }
            } else {
                Object[] spans = editable.getSpans(0, editable.length(), gm.class);
                if (spans.length != 0) {
                    int length = spans.length;
                    while (true) {
                        if (length <= 0) {
                            break;
                        }
                        int i = length - 1;
                        if (editable.getSpanFlags(spans[i]) == 17) {
                            obj = spans[i];
                            break;
                        }
                        length--;
                    }
                }
                Object obj2 = (gm) obj;
                if (obj2 != null) {
                    int spanStart = editable.getSpanStart(obj2);
                    editable.removeSpan(obj2);
                    if (spanStart != editable.length()) {
                        editable.setSpan(obj2, spanStart, editable.length(), 33);
                        return true;
                    }
                    return true;
                }
            }
            return false;
        } else if (str.equals("spoiler")) {
            if (z) {
                editable.setSpan(new px2(0), editable.length(), editable.length(), 17);
                return true;
            }
            Object X1 = X1(editable, 0);
            if (X1 != null) {
                int spanStart2 = editable.getSpanStart(X1);
                editable.removeSpan(X1);
                if (spanStart2 != editable.length()) {
                    editable.setSpan(X1, spanStart2, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        } else if (str.equals("pre")) {
            if (z) {
                String a2 = ox2.a("language", attributes);
                if (a2 == null) {
                    a2 = ox2.a("lang", attributes);
                }
                if (a2 == null) {
                    a2 = ox2.a("lng", attributes);
                }
                editable.setSpan(new px2(a2), editable.length(), editable.length(), 17);
                return true;
            }
            Object X12 = X1(editable, 1);
            if (X12 != null) {
                int spanStart3 = editable.getSpanStart(X12);
                editable.removeSpan(X12);
                if (spanStart3 != editable.length()) {
                    editable.setSpan(X12, spanStart3, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        } else {
            int i2 = 3;
            if (str.equals("blockquote")) {
                if (z) {
                    String a3 = ox2.a("class", attributes);
                    if (ox2.a("data-collapsed", attributes) != null || (a3 != null && a3.contains("telegram-collapsed-quote"))) {
                        z2 = true;
                    }
                    if (!z2) {
                        i2 = 2;
                    }
                    editable.setSpan(new px2(i2), editable.length(), editable.length(), 17);
                    return true;
                }
                px2[] px2VarArr = (px2[]) editable.getSpans(0, editable.length(), px2.class);
                for (int length2 = px2VarArr.length - 1; length2 >= 0; length2--) {
                    px2 px2Var = px2VarArr[length2];
                    if (editable.getSpanFlags(px2Var) == 17 && ((b2 = px2Var.a) == 2 || b2 == 3)) {
                        obj = px2Var;
                        break;
                    }
                }
                if (obj != null) {
                    int spanStart4 = editable.getSpanStart(obj);
                    editable.removeSpan(obj);
                    if (spanStart4 != editable.length()) {
                        editable.setSpan(obj, spanStart4, editable.length(), 33);
                        return true;
                    }
                    return true;
                }
                return false;
            }
            if (str.equals("details")) {
                if (z) {
                    editable.setSpan(new px2(3), editable.length(), editable.length(), 17);
                    return true;
                }
                Object X13 = X1(editable, 3);
                if (X13 != null) {
                    int spanStart5 = editable.getSpanStart(X13);
                    editable.removeSpan(X13);
                    if (spanStart5 != editable.length()) {
                        editable.setSpan(X13, spanStart5, editable.length(), 33);
                    }
                    return true;
                }
            }
            return false;
        }
    }

    @Override
    public final boolean A1(gm gmVar) {
        return false;
    }

    @Override
    public final float B0() {
        return -1.0f;
    }

    @Override
    public final float D0() {
        return -1.0f;
    }

    @Override
    public final boolean E(ec2 ec2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final int E0() {
        return 0;
    }

    @Override
    public final TL_stories.StoryItem F0() {
        return null;
    }

    @Override
    public final boolean G0(ec2 ec2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final boolean H0(long j) {
        return false;
    }

    @Override
    public final void I() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override
    public final fg8 J1() {
        return null;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean L0() {
        return false;
    }

    @Override
    public final boolean L1(long j) {
        return false;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final String M0(ec2 ec2Var) {
        return null;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final String[] O0() {
        return c;
    }

    @Override
    public final int P(ec2 ec2Var) {
        return 0;
    }

    @Override
    public final boolean P0(ec2 ec2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final int Q1() {
        return 1711276032;
    }

    @Override
    public final ru1 R() {
        return null;
    }

    @Override
    public final boolean R1(y57 y57Var) {
        return true;
    }

    @Override
    public final lv1 S() {
        return null;
    }

    @Override
    public final boolean T0() {
        return false;
    }

    @Override
    public final boolean V1(ec2 ec2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean W1(ec2 ec2Var) {
        return false;
    }

    @Override
    public final int X() {
        return 872415231;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final CharacterStyle a0(ec2 ec2Var) {
        return null;
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final Object b0(jm2 jm2Var) {
        return new uod((y0e) jm2Var.a(y0e.class), (z54) jm2Var.a(z54.class));
    }

    @Override
    public final boolean c0() {
        return false;
    }

    @Override
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override
    public final boolean e0() {
        return true;
    }

    @Override
    public final boolean e1() {
        return false;
    }

    @Override
    public final void f(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i != 6 && i != 7 && i != 8) {
            Log.d("ProfileInstaller", str);
        } else {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        }
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final Object mo24get() {
        return mfc.a;
    }

    @Override
    public final StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final boolean i1() {
        return false;
    }

    @Override
    public final boolean i2(int i) {
        return false;
    }

    @Override
    public final int j() {
        return 0;
    }

    @Override
    public final boolean j1(y57 y57Var) {
        return dp1.a(y57Var);
    }

    @Override
    public final boolean j2(ec2 ec2Var, y57 y57Var) {
        return false;
    }

    @Override
    public final TLRPC.Peer k() {
        return null;
    }

    @Override
    public final boolean k0(ec2 ec2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(ec2 ec2Var, int i) {
        return false;
    }

    @Override
    public final rob l2() {
        return null;
    }

    @Override
    public final int m0() {
        return 0;
    }

    @Override
    public final float m1() {
        return 0.0f;
    }

    @Override
    public final boolean o0(ec2 ec2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final int o1() {
        return 0;
    }

    @Override
    public final void p0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        i30 i30Var;
        switch (this.a) {
            case 17:
                if (i == 6) {
                    i30Var = i30.l;
                } else if (i > i2) {
                    i30Var = i30.i;
                } else if (i < i2) {
                    i30Var = i30.j;
                } else {
                    i30Var = i30.k;
                }
                i30Var.p0(shortBuffer, i, shortBuffer2, i2);
                return;
            default:
                if (i2 != 1 && i2 != 2) {
                    kr5.i("Output must be 2 or 1 channels");
                    return;
                }
                int min = Math.min(shortBuffer.remaining() / i, shortBuffer2.remaining() / i2);
                for (int i3 = 0; i3 < min; i3++) {
                    short s2 = shortBuffer.get();
                    short s3 = shortBuffer.get();
                    shortBuffer.position(shortBuffer.position() + 4);
                    if (i2 == 2) {
                        shortBuffer2.put(s2);
                        shortBuffer2.put(s3);
                    } else if (i2 == 1) {
                        shortBuffer2.put(w9f.z3(s2, s3));
                    }
                }
                return;
        }
    }

    @Override
    public final sq5 q(rn4 rn4Var) {
        return new uq5(rn4Var);
    }

    @Override
    public final boolean s0(ec2 ec2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final int s1(int i, int i2, int i3) {
        i30 i30Var;
        switch (this.a) {
            case 17:
                if (i2 == 6) {
                    i30Var = i30.l;
                } else if (i2 > i3) {
                    i30Var = i30.i;
                } else if (i2 < i3) {
                    i30Var = i30.j;
                } else {
                    i30Var = i30.k;
                }
                return i30Var.s1(i, i2, i3);
            default:
                return (i / i2) * i3;
        }
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final void u1(ec2 ec2Var, TLRPC.WebPage webPage, String str, boolean z) {
        n01.u(ec2Var.getContext(), str);
    }

    @Override
    public final uda v0(w6f w6fVar, JSONObject jSONObject) {
        g30 g30Var;
        long currentTimeMillis;
        jSONObject.optInt("settings_version", 0);
        int optInt = jSONObject.optInt("cache_duration", 3600);
        double optDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double optDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int optInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        if (jSONObject.has("session")) {
            g30Var = new g30(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8));
        } else {
            g30Var = new g30(new JSONObject().optInt("max_custom_exception_events", 8));
        }
        g30 g30Var2 = g30Var;
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        j00 j00Var = new j00(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false));
        long j = optInt;
        if (jSONObject.has("expires_at")) {
            currentTimeMillis = jSONObject.optLong("expires_at");
        } else {
            currentTimeMillis = (j * 1000) + System.currentTimeMillis();
        }
        return new uda(currentTimeMillis, g30Var2, j00Var, optDouble, optDouble2, optInt2);
    }

    @Override
    public final boolean w0(ec2 ec2Var) {
        return false;
    }

    @Override
    public final boolean w1() {
        return false;
    }

    @Override
    public final int x0() {
        return 352321535;
    }

    @Override
    public final int x1() {
        return 0;
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers y() {
        return null;
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final Object zza() {
        throw new IllegalStateException();
    }

    public zj2(byte b2) {
        this.a = b2;
    }

    @Override
    public final void B1() {
    }

    @Override
    public final void C() {
    }

    @Override
    public final void D1() {
    }

    @Override
    public final void J() {
    }

    @Override
    public final void O1() {
    }

    @Override
    public final void P1() {
    }

    @Override
    public final void Q0() {
    }

    @Override
    public final void S0() {
    }

    @Override
    public final void S1() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void W0() {
    }

    @Override
    public final void X0() {
    }

    @Override
    public final void Z0() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f0() {
    }

    @Override
    public final void g1() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void i0() {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void p1() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void t0() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void z1() {
    }

    @Override
    public final void A(ec2 ec2Var) {
    }

    @Override
    public final void C0(ec2 ec2Var) {
    }

    @Override
    public final void C1(int i) {
    }

    @Override
    public final void D(boolean z) {
    }

    @Override
    public final void E1(boolean z) {
    }

    @Override
    public final void G(ec2 ec2Var) {
    }

    @Override
    public final void G1(ec2 ec2Var) {
    }

    @Override
    public final void I1(ec2 ec2Var) {
    }

    @Override
    public final void J0(ec2 ec2Var) {
    }

    @Override
    public final void N0(ec2 ec2Var) {
    }

    @Override
    public final void N1(ec2 ec2Var) {
    }

    @Override
    public final void O(ec2 ec2Var) {
    }

    @Override
    public final void Q(ec2 ec2Var) {
    }

    @Override
    public final void T(y57 y57Var) {
    }

    @Override
    public final void U0(ec2 ec2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Y0(ec2 ec2Var) {
    }

    @Override
    public final void a1(ec2 ec2Var) {
    }

    @Override
    public final void c(String str) {
    }

    @Override
    public final void d0(y57 y57Var) {
    }

    @Override
    public final void d1(CharSequence charSequence) {
    }

    @Override
    public final void e2(ec2 ec2Var) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void h1(ec2 ec2Var) {
    }

    @Override
    public final void j0(ec2 ec2Var) {
    }

    @Override
    public final void l(ec2 ec2Var) {
    }

    @Override
    public final void m2(ec2 ec2Var) {
    }

    @Override
    public final void n1(v57 v57Var) {
    }

    @Override
    public final void o(float f2) {
    }

    @Override
    public final void p(boolean z) {
    }

    @Override
    public final void v1(ec2 ec2Var) {
    }

    @Override
    public final void z0(int i) {
    }

    @Override
    public final void A0(ec2 ec2Var, boolean z) {
    }

    @Override
    public final void B(float f2, int i) {
    }

    @Override
    public final void I0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(ec2 ec2Var, q58 q58Var) {
    }

    @Override
    public final void U(ec2 ec2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(ec2 ec2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void h0(ec2 ec2Var, int i) {
    }

    @Override
    public final void l0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(ec2 ec2Var, boolean z) {
    }

    @Override
    public final void q1(ec2 ec2Var, int i) {
    }

    @Override
    public final void t(String str, Throwable th) {
    }

    @Override
    public final void u0(ec2 ec2Var, long j) {
    }

    @Override
    public final void y1(ec2 ec2Var, iq0 iq0Var) {
    }

    @Override
    public final void F(ec2 ec2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(ec2 ec2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K0(ec2 ec2Var, float f2, float f3) {
    }

    @Override
    public final void L(ec2 ec2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void R0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override
    public final void a2(ec2 ec2Var, float f2, float f3) {
    }

    @Override
    public final void b1(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void f1(ec2 ec2Var, float f2, float f3) {
    }

    @Override
    public final void h2(ec2 ec2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(ec2 ec2Var, int i, int i2) {
    }

    @Override
    public final void r1(ec2 ec2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(ec2 ec2Var, float f2, float f3) {
    }

    @Override
    public final void W(ec2 ec2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void m(ec2 ec2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void q0(ec2 ec2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void z(ec2 ec2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(ec2 ec2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void V0(ec2 ec2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void c1(ec2 ec2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void x(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
    }

    @Override
    public final void T1(ec2 ec2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void t1(y57 y57Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
