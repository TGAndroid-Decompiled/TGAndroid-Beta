package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.util.Base64;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Collection;
import j$.util.Objects;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class wg5 {
    public final int a;
    public final c b;
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public int e;
    public final ConnectionsManager f;
    public tg5 g;
    public boolean h;

    public wg5(c cVar) {
        this.e = -1;
        int i = cVar.a;
        this.a = i;
        this.b = cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        this.f = connectionsManager;
        if (this.e >= 0) {
            return;
        }
        this.e = connectionsManager.sendRequestTyped(new skd((byte) 0), new oc((byte) 0), new j35(this, (byte) 8));
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return qo6.M0(2131742332, null);
        }
        if (str.length() <= 10) {
            return str;
        }
        return str.substring(0, 4) + "…" + str.substring(str.length() - 4);
    }

    public static defpackage.lz7 D(android.content.Context r30, final int r31, final defpackage.sg5 r32, final org.telegram.tgnet.TLRPC.TL_urlAuthResultRequest r33, final defpackage.krd r34, final defpackage.lg5 r35, final java.lang.Runnable r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wg5.D(android.content.Context, int, sg5, org.telegram.tgnet.TLRPC$TL_urlAuthResultRequest, krd, lg5, java.lang.Runnable):lz7");
    }

    public static LinearLayout F(Context context, String str, krd krdVar) {
        LinearLayout j = de9.j(context, 1);
        int M = an.M(16.0f);
        int i = ord.X5;
        ShapeDrawable Z = ord.Z(M, ord.u0(i, krdVar));
        msd M2 = qsd.M(i);
        j.setBackground(Z);
        qsd.j(j, Z, M2, null, krdVar);
        or5 or5Var = new or5(context, krdVar);
        or5Var.setText(str);
        j.addView(or5Var, tzg.o(-1, -2));
        return j;
    }

    public static void G(String str, JSONObject jSONObject) {
        H(str, jSONObject);
        String x = x("type", jSONObject);
        char c = 65535;
        switch (x.hashCode()) {
            case -1388966911:
                if (x.equals("binary")) {
                    c = 0;
                    break;
                }
                break;
            case 3049826:
                if (x.equals("cell")) {
                    c = 1;
                    break;
                }
                break;
            case 3556653:
                if (x.equals("text")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                String x2 = x("bytes", jSONObject);
                if (x2.matches("[A-Za-z0-9+/]*={0,2}") && Base64.encodeToString(Base64.decode(x2, 2), 2).replace("=", "").equals(x2.replace("=", ""))) {
                    return;
                }
                po6.j("Invalid base64 data");
                return;
            case 1:
                x("schema", jSONObject);
                if (!WalletEngine2.isValidCellBoc(x("cell", jSONObject))) {
                    po6.j("Invalid data cell");
                    return;
                }
                return;
            case 2:
                x("text", jSONObject);
                return;
            default:
                po6.j("Unknown signing data type");
                return;
        }
    }

    public static void H(String str, JSONObject jSONObject) {
        if (jSONObject.has("network") && !"-239".equals(x("network", jSONObject))) {
            po6.j("Wrong network");
        } else if (jSONObject.has("from") && !WalletEngine2.sameTonConnectAddress(x("from", jSONObject), str)) {
            po6.j("Wrong signer");
        }
    }

    public static void I(org.json.JSONObject r10, java.lang.String r11, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wg5.I(org.json.JSONObject, java.lang.String, int):void");
    }

    public static SpannableStringBuilder a(long j) {
        String u = c.u(j, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(u);
        int indexOf = u.indexOf(46);
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.6875f), indexOf, spannableStringBuilder.length(), 33);
        }
        if (spannableStringBuilder.length() == 0 || spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != 'x') {
            spannableStringBuilder.append((CharSequence) " x");
        }
        hr2 hr2Var = new hr2(2131232859, 2);
        hr2Var.d = false;
        hr2Var.c(an.M(16.0f));
        spannableStringBuilder.setSpan(hr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static LinearLayout b(Context context, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, String str, krd krdVar) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(an.M(12.0f), an.M(5.0f), an.M(12.0f), an.M(5.0f));
        ImageView imageView = new ImageView(context);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-14899731, -15431455});
        gradientDrawable.setShape(1);
        imageView.setBackground(gradientDrawable);
        imageView.setImageResource(2131231970);
        imageView.setPadding(an.M(7.0f), an.M(7.0f), an.M(7.0f), an.M(7.0f));
        linearLayout.addView(imageView, tzg.q(46, 46, 0.0f, 16, 0, 0, 12, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(48);
        TextView textView = new TextView(context);
        g19.w(textView, 1, 16.0f);
        int i = ord.A6;
        qsd.X(textView, i, krdVar);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setText(charSequence);
        LinearLayout.LayoutParams o = tzg.o(-1, -2);
        o.weight = 0.0f;
        linearLayout2.addView(textView, o);
        if (!TextUtils.isEmpty(charSequence2)) {
            TextView k = de9.k(context, 1, 14.0f);
            qsd.X(k, ord.t6, krdVar);
            k.setSingleLine(true);
            k.setEllipsize(TextUtils.TruncateAt.END);
            k.setText(charSequence2);
            linearLayout2.addView(k, tzg.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        }
        if (!TextUtils.isEmpty(str)) {
            TextView textView2 = new TextView(context);
            vg7 vg7Var = new vg7(0, false, false, null);
            vg7Var.x = false;
            vg7Var.w = Integer.valueOf(ord.u0(ord.Sl, krdVar));
            textView2.setBackground(vg7Var);
            textView2.setPadding(an.M(19.0f), an.M(9.0f), an.M(15.0f), an.M(8.0f));
            textView2.setTextSize(1, 15.0f);
            qsd.X(textView2, i, krdVar);
            textView2.setMaxLines(2);
            textView2.setText(str);
            linearLayout2.addView(textView2, tzg.k(0.0f, 6.0f, 0.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(linearLayout2, tzg.p(0, -2, 1.0f, 16));
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            TextView textView3 = new TextView(context);
            textView3.setTypeface(an.o());
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(21);
            textView3.setText(spannableStringBuilder);
            if (spannableStringBuilder.toString().startsWith("+")) {
                i = ord.dk;
            }
            qsd.X(textView3, i, krdVar);
            linearLayout.addView(textView3, tzg.q(-2, -2, 0.0f, 16, 8, 0, 0, 0));
        }
        return linearLayout;
    }

    public static JSONObject f(re5 re5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, byte[] bArr2, int i) {
        if (tonconnectsession.client_id != null) {
            JSONObject c = d6h.c(WalletEngine2.tonConnectCrypto(re5Var, tonconnectsession, str, bArr, new JSONObject().put("decrypt", Base64.encodeToString(bArr2, 2))).getString("plaintext"));
            Object obj = c.get("id");
            if ((obj instanceof String) && ((String) obj).matches("[\\x20-\\x7e]{1,100}")) {
                try {
                    String string = c.getString("method");
                    JSONArray jSONArray = c.getJSONArray("params");
                    if ("disconnect".equals(string)) {
                        if (jSONArray.length() != 0) {
                            throw new IllegalArgumentException("Disconnect takes no parameters");
                        }
                    } else if (!"sendTransaction".equals(string) && !"signMessage".equals(string)) {
                        if ("signData".equals(string)) {
                            if (jSONArray.length() == 1 && (jSONArray.get(0) instanceof String)) {
                                JSONObject c2 = d6h.c(jSONArray.getString(0));
                                G(str, c2);
                                c.put("data", c2);
                            } else {
                                throw new IllegalArgumentException("Expected one JSON data parameter");
                            }
                        } else {
                            c.put("errorCode", 400).put("errorMessage", "Method is not supported");
                        }
                    } else if (jSONArray.length() == 1 && (jSONArray.get(0) instanceof String)) {
                        JSONObject c3 = d6h.c(jSONArray.getString(0));
                        I(c3, str, i);
                        c.put("transaction", c3);
                    } else {
                        throw new IllegalArgumentException("Expected one JSON transaction parameter");
                    }
                } catch (Exception e) {
                    c.put("errorCode", 1).put("errorMessage", e.getMessage());
                }
                if (tonconnectsession.closed || tonconnectsession.closing || tonconnectsession.pending || tonconnectsession.manifest == null) {
                    c.put("errorCode", 100).put("errorMessage", "Unknown app");
                }
                return c;
            }
            po6.j("Request ID must contain 1–100 printable ASCII characters");
            return null;
        }
        po6.j("Missing registered session key");
        return null;
    }

    public static TextView g(Context context, String str, krd krdVar) {
        TextView textView = new TextView(context);
        g19.w(textView, 1, 14.0f);
        qsd.X(textView, ord.xi, krdVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        textView.setText(spannableStringBuilder);
        return textView;
    }

    public static String h(String str, Exception exc) {
        mk4.e("[gram-wallet] TON Connect ".concat(str), exc);
        String message = exc.getMessage();
        if (message != null && !message.isEmpty()) {
            return message;
        }
        return exc.getClass().getSimpleName();
    }

    public static SpannableStringBuilder j(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("GRAM");
        spannableString.setSpan(new hr2(2131232858, 0), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) c.u(-j, true)).append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) qo6.M0(2131749175, null));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-9577217), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String k(long j, long j2) {
        StringBuilder o = g19.o(j, "tonconnect_reply.", ".");
        o.append(j2);
        return o.toString();
    }

    public static void m(String str, String str2) {
        if (str2 != null) {
            mk4.d("[gram-wallet] TON Connect " + str + ": " + str2);
        }
    }

    public static String n(String str) {
        URI create = URI.create(str);
        if ("https".equalsIgnoreCase(create.getScheme()) && create.getHost() != null) {
            return create.getHost().toLowerCase(Locale.ROOT);
        }
        po6.j("Manifest URL must use HTTPS and include a host");
        return null;
    }

    public static void q(Context context, int i, long j, int i2, krd krdVar, xi6 xi6Var) {
        c F = c.F(i);
        wg5 wg5Var = F.g;
        dg5 dg5Var = new dg5(context, i, F, krdVar, xi6Var);
        if (!wg5Var.h && wg5Var.g == null) {
            String string = kq7.w1(wg5Var.a).d4.getString(k(j, i2), null);
            if (string != null) {
                wg5Var.h = true;
                ee5 ee5Var = new ee5(wg5Var, dg5Var, (byte) 6);
                try {
                    wg5Var.E(j, i2, new JSONObject(string), ee5Var);
                    return;
                } catch (Exception e) {
                    ee5Var.a(h("restore response", e));
                    return;
                }
            }
            wg5Var.h = true;
            wg5Var.b.H0(new zk7(wg5Var, j, dg5Var, i2, (byte) 6));
            return;
        }
        dg5Var.a(null, "A TON Connect request is already open");
    }

    public static ira r(re5 re5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, String str2, String str3, String str4, zqc zqcVar, int i) {
        JSONObject c = d6h.c(str2);
        if (str3.equals(c.getString("manifestUrl"))) {
            String n = n(str3);
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && n.equals(n(tonconnectmanifest.url))) {
                return s(re5Var, tonconnectsession, str, bArr, c.getJSONArray("items"), n, str4, zqcVar, i);
            }
            po6.j("Manifest domain does not match the connection request");
            return null;
        }
        po6.j("Manifest URL changed");
        return null;
    }

    public static ira s(re5 re5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, String str2, String str3, zqc zqcVar, int i) {
        boolean z;
        JSONObject jSONObject;
        String str4;
        int i2;
        String str5;
        String str6;
        re5 re5Var2 = re5Var;
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2.length() != 0) {
            JSONObject jSONObject2 = new JSONObject();
            if (zqcVar != null) {
                z = true;
            } else {
                z = false;
            }
            String str7 = "account";
            JSONObject put = jSONObject2.put("account", z);
            HashSet hashSet = new HashSet();
            int i3 = 0;
            while (true) {
                String str8 = "ton_proof";
                Object obj = null;
                String str9 = "ton_addr";
                if (i3 < jSONArray2.length()) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i3);
                    int i4 = i3;
                    if (hashSet.add(jSONObject3.getString("name"))) {
                        if ("ton_addr".equals(jSONObject3.getString("name")) && jSONObject3.has("network") && !"-239".equals(jSONObject3.getString("network"))) {
                            po6.j("Requested network does not match the wallet network");
                            return null;
                        }
                        if ("ton_proof".equals(jSONObject3.getString("name"))) {
                            if (!str2.replaceFirst("\\.$", "").equals("telegram.org")) {
                                jSONObject3.getString("payload");
                            } else {
                                po6.j("The telegram.org proof domain is reserved for wallet import");
                                return null;
                            }
                        }
                        i3 = i4 + 1;
                    } else {
                        po6.j("Duplicate connect item");
                        return null;
                    }
                } else if (hashSet.contains("ton_addr")) {
                    if (zqcVar != null) {
                        put.put("challenge", Base64.encodeToString(zqcVar.challenge, 2));
                    }
                    JSONObject jSONObject4 = WalletEngine2.tonConnectCrypto(re5Var2, tonconnectsession, str, bArr, put);
                    if (zqcVar == null) {
                        return new ira(jSONObject4);
                    }
                    if (zqcVar.event_id >= 0) {
                        JSONArray jSONArray3 = new JSONArray();
                        int i5 = 0;
                        while (i5 < jSONArray2.length()) {
                            JSONObject jSONObject5 = jSONArray2.getJSONObject(i5);
                            String string = jSONObject5.getString("name");
                            if (str9.equals(string)) {
                                jSONArray3.put(jSONObject4.getJSONObject(str7));
                                jSONObject = jSONObject4;
                                str4 = str9;
                                i2 = i5;
                                str5 = str7;
                                str6 = str8;
                            } else if (str8.equals(string)) {
                                String string2 = jSONObject5.getString("payload");
                                str4 = str9;
                                i2 = i5;
                                JSONObject jSONObject6 = WalletEngine2.tonConnectCrypto(re5Var2, tonconnectsession, str, bArr, new JSONObject().put("proofDomain", str2).put("proofPayload", string2).put("timestamp", i));
                                str5 = str7;
                                ?? tLObject = new TLObject();
                                tLObject.timestamp = i;
                                str6 = str8;
                                jSONObject = jSONObject4;
                                tLObject.signature = Base64.decode(jSONObject6.getString("signature"), 2);
                                jSONArray3.put(new JSONObject().put("name", string).put("proof", new JSONObject().put("timestamp", i).put("domain", new JSONObject().put("lengthBytes", str2.getBytes(StandardCharsets.UTF_8).length).put("value", str2)).put("payload", string2).put("signature", jSONObject6.getString("signature"))));
                                obj = tLObject;
                            } else {
                                jSONObject = jSONObject4;
                                str4 = str9;
                                i2 = i5;
                                str5 = str7;
                                str6 = str8;
                                jSONArray3.put(new JSONObject().put("name", string).put("error", new JSONObject().put("code", 400).put("message", "Method is not supported")));
                            }
                            i5 = i2 + 1;
                            re5Var2 = re5Var;
                            jSONArray2 = jSONArray;
                            str9 = str4;
                            str7 = str5;
                            str8 = str6;
                            jSONObject4 = jSONObject;
                        }
                        JSONObject jSONObject7 = jSONObject4;
                        JSONObject put2 = new JSONObject().put("event", "connect").put("id", zqcVar.event_id).put("payload", new JSONObject().put("items", jSONArray3).put("device", new JSONObject().put("platform", "android").put("appName", "telegram").put("appVersion", a41.c).put("maxProtocolVersion", 2).put("features", new JSONArray().put(new JSONObject().put("name", "SendTransaction").put("maxMessages", 255)).put(new JSONObject().put("name", "SignMessage").put("maxMessages", 255)).put(new JSONObject().put("name", "SignData").put("types", new JSONArray().put("text").put("binary").put("cell"))))));
                        if (str3 != null) {
                            put2.put("response", new JSONObject().put("error", new JSONObject().put("code", 400).put("message", "Embedded request is not supported")));
                        }
                        JSONObject jSONObject8 = WalletEngine2.tonConnectCrypto(re5Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", put2));
                        jSONObject8.put("challengeAnswer", jSONObject7.getString("challengeAnswer"));
                        ira iraVar = new ira(jSONObject8);
                        iraVar.e = obj;
                        return iraVar;
                    }
                    po6.j("Invalid connect event ID");
                    return null;
                } else {
                    po6.j("Missing ton_addr item");
                    return null;
                }
            }
        } else {
            po6.j("Empty connect request");
            return null;
        }
    }

    public static ira t(re5 re5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, long j) {
        if (j >= 0 && tonconnectsession.client_id != null) {
            return new ira(WalletEngine2.tonConnectCrypto(re5Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", new JSONObject().put("event", "disconnect").put("id", j).put("payload", new JSONObject()))));
        }
        po6.j("Invalid disconnect session or event ID");
        return null;
    }

    public static TextView v(Context context, CharSequence charSequence, int i, krd krdVar) {
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, i);
        qsd.X(textView, ord.A6, krdVar);
        textView.setGravity(17);
        return textView;
    }

    public static boolean w(sg5 sg5Var) {
        if (sg5Var != null) {
            try {
                JSONArray jSONArray = d6h.c(sg5Var.a).getJSONArray("items");
                for (int i = 0; i < jSONArray.length(); i++) {
                    if ("ton_proof".equals(jSONArray.getJSONObject(i).optString("name"))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                h("read proof request", e);
            }
        }
        return false;
    }

    public static String x(String str, JSONObject jSONObject) {
        Object obj = jSONObject.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        po6.j(str.concat(" must be a string"));
        return null;
    }

    public static String z(TLRPC.TL_error tL_error, String str) {
        String str2;
        String j;
        if (tL_error == null) {
            str2 = str.concat(" returned an empty or unsuccessful response");
        } else {
            str2 = tL_error.text;
            if (str2 == null) {
                str2 = "RPC error " + tL_error.code;
            }
        }
        StringBuilder p = g19.p("[gram-wallet] TON Connect ", str, ": ");
        if (tL_error == null) {
            j = "";
        } else {
            j = ayb.j(new StringBuilder("code="), tL_error.code, " ");
        }
        p.append(j);
        p.append(str2);
        mk4.d(p.toString());
        return str2;
    }

    public final boolean A(tg5 tg5Var) {
        if (!tg5Var.q) {
            String str = tg5Var.h;
            c cVar = this.b;
            if (Objects.equals(str, cVar.A()) && Arrays.equals(tg5Var.g, cVar.G())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void B(tg5 tg5Var, re5 re5Var, qhe qheVar) {
        WalletEngine2 walletEngine2 = this.b.b;
        if (walletEngine2 != null) {
            boolean A = A(tg5Var);
            int i = tg5Var.b;
            TL_wallet.tonConnectSession tonconnectsession = tg5Var.a;
            if (A && !i(tg5Var)) {
                String string = kq7.w1(this.a).d4.getString(k(tonconnectsession.id, i).concat(".transfer"), null);
                if (string != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        ?? tLMethod = new TLMethod();
                        tLMethod.user_id = new TLRPC.TL_inputUserEmpty();
                        tLMethod.data_normal = Base64.decode(jSONObject.getString("boc"), 2);
                        tLMethod.random_id = jSONObject.getLong("randomId");
                        this.f.sendRequestTyped(tLMethod, new oc((byte) 0), new kp1(this, qheVar, tg5Var, re5Var, tLMethod, (byte) 5));
                        return;
                    } catch (Exception e) {
                        qheVar.a(h("restore transfer", e));
                        return;
                    }
                }
                vg5 vg5Var = tg5Var.f;
                walletEngine2.prepareTonConnectTransfer(re5Var, vg5Var, "ton-connect:" + tonconnectsession.id + ":" + i, new ex0(this, tg5Var, re5Var, qheVar, (byte) 9));
                return;
            }
        }
        y(tg5Var, re5Var, null, 0, "Wallet unavailable or request expired", qheVar);
    }

    public final void E(long j, int i, JSONObject jSONObject, qhe qheVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.session_id = j;
        tLMethod.msg_id = i;
        tLMethod.trace_id = jSONObject.optString("traceId", null);
        tLMethod.body = Base64.decode(jSONObject.optString("body"), 2);
        this.f.sendRequestTyped(tLMethod, new oc((byte) 0), new hi(this, qheVar, jSONObject, j, i));
    }

    public final boolean c(sg5 sg5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectSession tonconnectsession2 = sg5Var.e;
        if (!tonconnectsession2.closed && !tonconnectsession2.closing && tonconnectsession2.manifest_error == null && (tonconnectmanifest = tonconnectsession2.manifest) != null && Objects.equals(tonconnectmanifest.url, tonconnectsession.manifest.url) && Objects.equals(sg5Var.e.manifest.name, tonconnectsession.manifest.name)) {
            TLRPC.WebDocument webDocument = sg5Var.e.manifest.icon;
            TLRPC.WebDocument webDocument2 = tonconnectsession.manifest.icon;
            if ((webDocument == webDocument2 || (webDocument != null && webDocument2 != null && Objects.equals(webDocument.url, webDocument2.url))) && Arrays.equals(sg5Var.e.nonce, tonconnectsession.nonce)) {
                c cVar = this.b;
                if (str.equals(cVar.A()) && Arrays.equals(bArr, cVar.G())) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void d(int i, long j, qhe qheVar) {
        long j2 = i;
        kq7.w1(this.a).d4.edit().remove(k(j, j2)).remove(k(j, j2).concat(".transfer")).apply();
        tg5 tg5Var = this.g;
        if (tg5Var != null && tg5Var.a.id == j && tg5Var.b == i) {
            tg5Var.n = true;
        }
        qheVar.a(null);
    }

    public final void e(tg5 tg5Var, boolean z, qhe qheVar) {
        boolean z2 = tg5Var.m;
        TL_wallet.tonConnectSession tonconnectsession = tg5Var.a;
        if (z2) {
            return;
        }
        if (!tg5Var.n && !i(tg5Var) && A(tg5Var) && (z || tg5Var.l >= 0 || "disconnect".equals(tg5Var.e) || tg5Var.p)) {
            tg5Var.m = true;
            vo7 vo7Var = new vo7(this, tg5Var, qheVar, (byte) 25);
            String string = kq7.w1(this.a).d4.getString(k(tonconnectsession.id, tg5Var.b), null);
            if (string != null) {
                try {
                    try {
                        E(tonconnectsession.id, tg5Var.b, new JSONObject(string), vo7Var);
                    } catch (Exception e) {
                        e = e;
                        vo7Var = vo7Var;
                        vo7Var.a(h("restore response", e));
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } else {
                this.b.H(true, false, false, new ce5(this, vo7Var, tg5Var, z, (byte) 1));
            }
        } else {
            qheVar.a("Request expired, was processed, or the wallet changed");
        }
    }

    public final boolean i(tg5 tg5Var) {
        long currentTime = this.f.getCurrentTime();
        if (tg5Var.c > currentTime) {
            vg5 vg5Var = tg5Var.f;
            if (vg5Var != null) {
                long j = vg5Var.a;
                if (j == 0 || j > currentTime) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void l(TL_wallet.tonConnectSession tonconnectsession, String str, z92 z92Var) {
        if (!this.c.remove(Long.valueOf(tonconnectsession.id))) {
            return;
        }
        if (str == null) {
            Collection.EL.removeIf(this.d, new yf5(tonconnectsession, (byte) 1));
            this.b.Z();
        }
        z92Var.a(str);
    }

    public final void o(int i, long j) {
        tg5 tg5Var = this.g;
        if (tg5Var != null && tg5Var.a.id == j && tg5Var.b == i && !tg5Var.m) {
            tg5Var.n = true;
            Runnable runnable = tg5Var.r;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void p(TL_wallet.tonConnectSession tonconnectsession) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectManifest tonconnectmanifest2;
        TLRPC.WebDocument webDocument;
        TLRPC.WebDocument webDocument2;
        yf5 yf5Var = new yf5(tonconnectsession, (byte) 0);
        ArrayList arrayList = this.d;
        Collection.EL.removeIf(arrayList, yf5Var);
        if (!tonconnectsession.closed) {
            arrayList.add(tonconnectsession);
        }
        tg5 tg5Var = this.g;
        if (tg5Var != null) {
            TL_wallet.tonConnectSession tonconnectsession2 = tg5Var.a;
            if (tonconnectsession2.id == tonconnectsession.id && (tonconnectsession.closed || tonconnectsession.closing || !Objects.equals(tonconnectsession.client_id, tonconnectsession2.client_id) || !Arrays.equals(tonconnectsession.nonce, tonconnectsession2.nonce) || (tonconnectmanifest = tonconnectsession.manifest) == null || (tonconnectmanifest2 = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectmanifest2.url) || !Objects.equals(tonconnectsession.manifest.name, tonconnectsession2.manifest.name) || ((webDocument = tonconnectsession.manifest.icon) != (webDocument2 = tonconnectsession2.manifest.icon) && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))))) {
                tg5Var.q = true;
                o(tg5Var.b, tonconnectsession.id);
            }
        }
        e38.f(this.a).k(e38.i4, this.b, tonconnectsession);
    }

    public final void u(tg5 tg5Var) {
        tg5Var.r = null;
        if (!tg5Var.m && this.g == tg5Var) {
            this.g = null;
        }
    }

    public final void y(tg5 tg5Var, re5 re5Var, Object obj, int i, String str, qhe qheVar) {
        Utilities.e.b(new pv(this, tg5Var, i, obj, str, re5Var, qheVar, (byte) 6));
    }
}
