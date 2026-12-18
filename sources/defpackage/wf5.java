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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class wf5 {
    public final int a;
    public final c b;
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public int e;
    public final ConnectionsManager f;
    public sf5 g;
    public boolean h;

    public wf5(c cVar) {
        this.e = -1;
        int i = cVar.a;
        this.a = i;
        this.b = cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        this.f = connectionsManager;
        if (this.e >= 0) {
            return;
        }
        this.e = connectionsManager.sendRequestTyped(new TL_wallet.tonConnectGetSessions(), new tc((byte) 0), new k25(this, (byte) 8));
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return on6.M0(2131742405, null);
        }
        if (str.length() <= 10) {
            return str;
        }
        return str.substring(0, 4) + "…" + str.substring(str.length() - 4);
    }

    public static defpackage.dy7 D(android.content.Context r30, final int r31, final defpackage.rf5 r32, final org.telegram.tgnet.TLRPC.TL_urlAuthResultRequest r33, final defpackage.f6c r34, final defpackage.kf5 r35, final java.lang.Runnable r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf5.D(android.content.Context, int, rf5, org.telegram.tgnet.TLRPC$TL_urlAuthResultRequest, f6c, kf5, java.lang.Runnable):dy7");
    }

    public static LinearLayout F(Context context, String str, f6c f6cVar) {
        LinearLayout k = le9.k(context, 1);
        int M = cm.M(16.0f);
        int i = j6c.X5;
        ShapeDrawable Y = j6c.Y(M, j6c.u0(i, f6cVar));
        i7c M2 = m7c.M(i);
        k.setBackground(Y);
        m7c.j(k, Y, M2, null, f6cVar);
        qq5 qq5Var = new qq5(context, f6cVar);
        qq5Var.setText(str);
        k.addView(qq5Var, zdf.o(-1, -2));
        return k;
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
                nn6.k("Invalid base64 data");
                return;
            case 1:
                x("schema", jSONObject);
                if (!WalletEngine2.isValidCellBoc(x("cell", jSONObject))) {
                    nn6.k("Invalid data cell");
                    return;
                }
                return;
            case 2:
                x("text", jSONObject);
                return;
            default:
                nn6.k("Unknown signing data type");
                return;
        }
    }

    public static void H(String str, JSONObject jSONObject) {
        if (jSONObject.has("network") && !"-239".equals(x("network", jSONObject))) {
            nn6.k("Wrong network");
        } else if (jSONObject.has("from") && !WalletEngine2.sameTonConnectAddress(x("from", jSONObject), str)) {
            nn6.k("Wrong signer");
        }
    }

    public static void I(org.json.JSONObject r10, java.lang.String r11, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf5.I(org.json.JSONObject, java.lang.String, int):void");
    }

    public static SpannableStringBuilder a(long j) {
        String s = c.s(j, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(s);
        int indexOf = s.indexOf(46);
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.6875f), indexOf, spannableStringBuilder.length(), 33);
        }
        if (spannableStringBuilder.length() == 0 || spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != 'x') {
            spannableStringBuilder.append((CharSequence) " x");
        }
        mq2 mq2Var = new mq2(2131232858, 2);
        mq2Var.d = false;
        mq2Var.c(cm.M(16.0f));
        spannableStringBuilder.setSpan(mq2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static LinearLayout b(Context context, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, String str, f6c f6cVar) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(cm.M(12.0f), cm.M(5.0f), cm.M(12.0f), cm.M(5.0f));
        ImageView imageView = new ImageView(context);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-14899731, -15431455});
        gradientDrawable.setShape(1);
        imageView.setBackground(gradientDrawable);
        imageView.setImageResource(2131231969);
        imageView.setPadding(cm.M(7.0f), cm.M(7.0f), cm.M(7.0f), cm.M(7.0f));
        linearLayout.addView(imageView, zdf.q(46, 46, 0.0f, 16, 0, 0, 12, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(48);
        TextView textView = new TextView(context);
        wz8.w(textView, 1, 16.0f);
        int i = j6c.A6;
        m7c.X(textView, i, f6cVar);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setText(charSequence);
        LinearLayout.LayoutParams o = zdf.o(-1, -2);
        o.weight = 0.0f;
        linearLayout2.addView(textView, o);
        if (!TextUtils.isEmpty(charSequence2)) {
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            m7c.X(textView2, j6c.t6, f6cVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(charSequence2);
            linearLayout2.addView(textView2, zdf.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        }
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(context);
            sf7 sf7Var = new sf7(0, false, false, null);
            sf7Var.x = false;
            sf7Var.w = Integer.valueOf(j6c.u0(j6c.Sl, f6cVar));
            textView3.setBackground(sf7Var);
            textView3.setPadding(cm.M(19.0f), cm.M(9.0f), cm.M(15.0f), cm.M(8.0f));
            textView3.setTextSize(1, 15.0f);
            m7c.X(textView3, i, f6cVar);
            textView3.setMaxLines(2);
            textView3.setText(str);
            linearLayout2.addView(textView3, zdf.k(0.0f, 6.0f, 0.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(linearLayout2, zdf.p(0, -2, 1.0f, 16));
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            TextView textView4 = new TextView(context);
            textView4.setTypeface(cm.o());
            textView4.setTextSize(1, 14.0f);
            textView4.setGravity(21);
            textView4.setText(spannableStringBuilder);
            if (spannableStringBuilder.toString().startsWith("+")) {
                i = j6c.dk;
            }
            m7c.X(textView4, i, f6cVar);
            linearLayout.addView(textView4, zdf.q(-2, -2, 0.0f, 16, 8, 0, 0, 0));
        }
        return linearLayout;
    }

    public static JSONObject f(pd5 pd5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, byte[] bArr2, int i) {
        if (tonconnectsession.client_id != null) {
            JSONObject jSONObject = new JSONObject(WalletEngine2.tonConnectCrypto(pd5Var, tonconnectsession, str, bArr, new JSONObject().put("decrypt", Base64.encodeToString(bArr2, 2))).getString("plaintext"));
            Object obj = jSONObject.get("id");
            if ((obj instanceof String) && ((String) obj).matches("[\\x20-\\x7e]{1,100}")) {
                try {
                    String string = jSONObject.getString("method");
                    JSONArray jSONArray = jSONObject.getJSONArray("params");
                    if ("disconnect".equals(string)) {
                        if (jSONArray.length() != 0) {
                            throw new IllegalArgumentException("Disconnect takes no parameters");
                        }
                    } else if (!"sendTransaction".equals(string) && !"signMessage".equals(string)) {
                        if ("signData".equals(string)) {
                            if (jSONArray.length() == 1 && (jSONArray.get(0) instanceof String)) {
                                JSONObject jSONObject2 = new JSONObject(jSONArray.getString(0));
                                G(str, jSONObject2);
                                jSONObject.put("data", jSONObject2);
                            } else {
                                throw new IllegalArgumentException("Expected one JSON data parameter");
                            }
                        } else {
                            jSONObject.put("errorCode", 400).put("errorMessage", "Method is not supported");
                        }
                    } else if (jSONArray.length() == 1 && (jSONArray.get(0) instanceof String)) {
                        JSONObject jSONObject3 = new JSONObject(jSONArray.getString(0));
                        I(jSONObject3, str, i);
                        jSONObject.put("transaction", jSONObject3);
                    } else {
                        throw new IllegalArgumentException("Expected one JSON transaction parameter");
                    }
                } catch (Exception e) {
                    jSONObject.put("errorCode", 1).put("errorMessage", e.getMessage());
                }
                if (tonconnectsession.closed || tonconnectsession.closing || tonconnectsession.pending || tonconnectsession.manifest == null) {
                    jSONObject.put("errorCode", 100).put("errorMessage", "Unknown app");
                }
                return jSONObject;
            }
            nn6.k("Request ID must contain 1–100 printable ASCII characters");
            return null;
        }
        nn6.k("Missing registered session key");
        return null;
    }

    public static TextView g(Context context, String str, f6c f6cVar) {
        TextView textView = new TextView(context);
        wz8.w(textView, 1, 14.0f);
        m7c.X(textView, j6c.xi, f6cVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        textView.setText(spannableStringBuilder);
        return textView;
    }

    public static String h(String str, Exception exc) {
        pj4.e("[gram-wallet] TON Connect ".concat(str), exc);
        String message = exc.getMessage();
        if (message != null && !message.isEmpty()) {
            return message;
        }
        return exc.getClass().getSimpleName();
    }

    public static SpannableStringBuilder j(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("GRAM");
        spannableString.setSpan(new mq2(2131232857, 0), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) c.s(-j, true)).append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) on6.M0(2131749218, null));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-9577217), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String k(long j, long j2) {
        StringBuilder o = wz8.o(j, "tonconnect_reply.", ".");
        o.append(j2);
        return o.toString();
    }

    public static void m(String str, String str2) {
        if (str2 != null) {
            pj4.d("[gram-wallet] TON Connect " + str + ": " + str2);
        }
    }

    public static String n(String str) {
        URI create = URI.create(str);
        if ("https".equalsIgnoreCase(create.getScheme()) && create.getHost() != null) {
            return create.getHost().toLowerCase(Locale.ROOT);
        }
        nn6.k("Manifest URL must use HTTPS and include a host");
        return null;
    }

    public static void q(Context context, int i, long j, int i2, f6c f6cVar, uh6 uh6Var) {
        c D = c.D(i);
        wf5 wf5Var = D.g;
        bf5 bf5Var = new bf5(context, i, D, f6cVar, uh6Var);
        if (!wf5Var.h && wf5Var.g == null) {
            String string = ep7.s1(wf5Var.a).d4.getString(k(j, i2), null);
            if (string != null) {
                wf5Var.h = true;
                cd5 cd5Var = new cd5(wf5Var, bf5Var, (byte) 4);
                try {
                    wf5Var.E(j, i2, new JSONObject(string), cd5Var);
                    return;
                } catch (Exception e) {
                    cd5Var.a(h("restore response", e));
                    return;
                }
            }
            wf5Var.h = true;
            wf5Var.b.E0(new zj7(wf5Var, j, bf5Var, i2, (byte) 6));
            return;
        }
        bf5Var.a(null, "A TON Connect request is already open");
    }

    public static tf5 r(pd5 pd5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, String str2, String str3, String str4, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject = new JSONObject(str2);
        if (str3.equals(jSONObject.getString("manifestUrl"))) {
            String n = n(str3);
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && n.equals(n(tonconnectmanifest.url))) {
                return s(pd5Var, tonconnectsession, str, bArr, jSONObject.getJSONArray("items"), n, str4, tonconnectchallenge, i);
            }
            nn6.k("Manifest domain does not match the connection request");
            return null;
        }
        nn6.k("Manifest URL changed");
        return null;
    }

    public static tf5 s(pd5 pd5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, String str2, String str3, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        boolean z;
        JSONObject jSONObject;
        String str4;
        int i2;
        String str5;
        String str6;
        pd5 pd5Var2 = pd5Var;
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2.length() != 0) {
            JSONObject jSONObject2 = new JSONObject();
            if (tonconnectchallenge != null) {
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
                TL_wallet.walletOwnershipProof walletownershipproof = null;
                String str9 = "ton_addr";
                if (i3 < jSONArray2.length()) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i3);
                    int i4 = i3;
                    if (hashSet.add(jSONObject3.getString("name"))) {
                        if ("ton_addr".equals(jSONObject3.getString("name")) && jSONObject3.has("network") && !"-239".equals(jSONObject3.getString("network"))) {
                            nn6.k("Requested network does not match the wallet network");
                            return null;
                        }
                        if ("ton_proof".equals(jSONObject3.getString("name"))) {
                            if (!str2.replaceFirst("\\.$", "").equals("telegram.org")) {
                                jSONObject3.getString("payload");
                            } else {
                                nn6.k("The telegram.org proof domain is reserved for wallet import");
                                return null;
                            }
                        }
                        i3 = i4 + 1;
                    } else {
                        nn6.k("Duplicate connect item");
                        return null;
                    }
                } else if (hashSet.contains("ton_addr")) {
                    if (tonconnectchallenge != null) {
                        put.put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2));
                    }
                    JSONObject jSONObject4 = WalletEngine2.tonConnectCrypto(pd5Var2, tonconnectsession, str, bArr, put);
                    if (tonconnectchallenge == null) {
                        return new tf5(jSONObject4);
                    }
                    if (tonconnectchallenge.event_id >= 0) {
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
                                JSONObject jSONObject6 = WalletEngine2.tonConnectCrypto(pd5Var2, tonconnectsession, str, bArr, new JSONObject().put("proofDomain", str2).put("proofPayload", string2).put("timestamp", i));
                                str5 = str7;
                                TL_wallet.walletOwnershipProof walletownershipproof2 = new TL_wallet.walletOwnershipProof();
                                walletownershipproof2.timestamp = i;
                                str6 = str8;
                                jSONObject = jSONObject4;
                                walletownershipproof2.signature = Base64.decode(jSONObject6.getString("signature"), 2);
                                jSONArray3.put(new JSONObject().put("name", string).put("proof", new JSONObject().put("timestamp", i).put("domain", new JSONObject().put("lengthBytes", str2.getBytes(StandardCharsets.UTF_8).length).put("value", str2)).put("payload", string2).put("signature", jSONObject6.getString("signature"))));
                                walletownershipproof = walletownershipproof2;
                            } else {
                                jSONObject = jSONObject4;
                                str4 = str9;
                                i2 = i5;
                                str5 = str7;
                                str6 = str8;
                                jSONArray3.put(new JSONObject().put("name", string).put("error", new JSONObject().put("code", 400).put("message", "Method is not supported")));
                            }
                            i5 = i2 + 1;
                            pd5Var2 = pd5Var;
                            jSONArray2 = jSONArray;
                            str9 = str4;
                            str7 = str5;
                            str8 = str6;
                            jSONObject4 = jSONObject;
                        }
                        JSONObject jSONObject7 = jSONObject4;
                        JSONObject put2 = new JSONObject().put("event", "connect").put("id", tonconnectchallenge.event_id).put("payload", new JSONObject().put("items", jSONArray3).put("device", new JSONObject().put("platform", "android").put("appName", "telegram").put("appVersion", g31.c).put("maxProtocolVersion", 2).put("features", new JSONArray().put(new JSONObject().put("name", "SendTransaction").put("maxMessages", 255)).put(new JSONObject().put("name", "SignMessage").put("maxMessages", 255)).put(new JSONObject().put("name", "SignData").put("types", new JSONArray().put("text").put("binary").put("cell"))))));
                        if (str3 != null) {
                            put2.put("response", new JSONObject().put("error", new JSONObject().put("code", 400).put("message", "Embedded request is not supported")));
                        }
                        JSONObject jSONObject8 = WalletEngine2.tonConnectCrypto(pd5Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", put2));
                        jSONObject8.put("challengeAnswer", jSONObject7.getString("challengeAnswer"));
                        tf5 tf5Var = new tf5(jSONObject8);
                        tf5Var.d = walletownershipproof;
                        return tf5Var;
                    }
                    nn6.k("Invalid connect event ID");
                    return null;
                } else {
                    nn6.k("Missing ton_addr item");
                    return null;
                }
            }
        } else {
            nn6.k("Empty connect request");
            return null;
        }
    }

    public static tf5 t(pd5 pd5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, long j) {
        if (j >= 0 && tonconnectsession.client_id != null) {
            return new tf5(WalletEngine2.tonConnectCrypto(pd5Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", new JSONObject().put("event", "disconnect").put("id", j).put("payload", new JSONObject()))));
        }
        nn6.k("Invalid disconnect session or event ID");
        return null;
    }

    public static TextView v(Context context, CharSequence charSequence, int i, f6c f6cVar) {
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, i);
        m7c.X(textView, j6c.A6, f6cVar);
        textView.setGravity(17);
        return textView;
    }

    public static boolean w(rf5 rf5Var) {
        if (rf5Var != null) {
            try {
                JSONArray jSONArray = new JSONObject(rf5Var.a).getJSONArray("items");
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
        nn6.k(str.concat(" must be a string"));
        return null;
    }

    public static String z(TLRPC.TL_error tL_error, String str) {
        String str2;
        String h;
        if (tL_error == null) {
            str2 = str.concat(" returned an empty or unsuccessful response");
        } else {
            str2 = tL_error.text;
            if (str2 == null) {
                str2 = "RPC error " + tL_error.code;
            }
        }
        StringBuilder p = wz8.p("[gram-wallet] TON Connect ", str, ": ");
        if (tL_error == null) {
            h = "";
        } else {
            h = cyb.h(new StringBuilder("code="), tL_error.code, " ");
        }
        p.append(h);
        p.append(str2);
        pj4.d(p.toString());
        return str2;
    }

    public final boolean A(sf5 sf5Var) {
        if (!sf5Var.q) {
            String str = sf5Var.h;
            c cVar = this.b;
            if (Objects.equals(str, cVar.y()) && Arrays.equals(sf5Var.g, cVar.E())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void B(sf5 sf5Var, pd5 pd5Var, yvc yvcVar) {
        WalletEngine2 walletEngine2 = this.b.b;
        if (walletEngine2 != null) {
            boolean A = A(sf5Var);
            int i = sf5Var.b;
            TL_wallet.tonConnectSession tonconnectsession = sf5Var.a;
            if (A && !i(sf5Var)) {
                String string = ep7.s1(this.a).d4.getString(k(tonconnectsession.id, i).concat(".transfer"), null);
                if (string != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        TL_wallet.sendTransfer sendtransfer = new TL_wallet.sendTransfer();
                        sendtransfer.user_id = new TLRPC.TL_inputUserEmpty();
                        sendtransfer.data_normal = Base64.decode(jSONObject.getString("boc"), 2);
                        sendtransfer.random_id = jSONObject.getLong("randomId");
                        this.f.sendRequestTyped(sendtransfer, new tc((byte) 0), new so1(this, yvcVar, sf5Var, pd5Var, sendtransfer, (byte) 6));
                        return;
                    } catch (Exception e) {
                        yvcVar.a(h("restore transfer", e));
                        return;
                    }
                }
                vf5 vf5Var = sf5Var.f;
                walletEngine2.prepareTonConnectTransfer(pd5Var, vf5Var, "ton-connect:" + tonconnectsession.id + ":" + i, new kw0(this, sf5Var, pd5Var, yvcVar, (byte) 9));
                return;
            }
        }
        y(sf5Var, pd5Var, null, 0, "Wallet unavailable or request expired", yvcVar);
    }

    public final void E(long j, int i, JSONObject jSONObject, yvc yvcVar) {
        TL_wallet.tonConnectSubmitResponse tonconnectsubmitresponse = new TL_wallet.tonConnectSubmitResponse();
        tonconnectsubmitresponse.session_id = j;
        tonconnectsubmitresponse.msg_id = i;
        tonconnectsubmitresponse.trace_id = jSONObject.optString("traceId", null);
        tonconnectsubmitresponse.body = Base64.decode(jSONObject.optString("body"), 2);
        this.f.sendRequestTyped(tonconnectsubmitresponse, new tc((byte) 0), new ih(this, yvcVar, jSONObject, j, i));
    }

    public final boolean c(rf5 rf5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectSession tonconnectsession2 = rf5Var.e;
        if (!tonconnectsession2.closed && !tonconnectsession2.closing && tonconnectsession2.manifest_error == null && (tonconnectmanifest = tonconnectsession2.manifest) != null && Objects.equals(tonconnectmanifest.url, tonconnectsession.manifest.url) && Objects.equals(rf5Var.e.manifest.name, tonconnectsession.manifest.name)) {
            TLRPC.WebDocument webDocument = rf5Var.e.manifest.icon;
            TLRPC.WebDocument webDocument2 = tonconnectsession.manifest.icon;
            if ((webDocument == webDocument2 || (webDocument != null && webDocument2 != null && Objects.equals(webDocument.url, webDocument2.url))) && Arrays.equals(rf5Var.e.nonce, tonconnectsession.nonce)) {
                c cVar = this.b;
                if (str.equals(cVar.y()) && Arrays.equals(bArr, cVar.E())) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void d(int i, long j, yvc yvcVar) {
        long j2 = i;
        ep7.s1(this.a).d4.edit().remove(k(j, j2)).remove(k(j, j2).concat(".transfer")).apply();
        sf5 sf5Var = this.g;
        if (sf5Var != null && sf5Var.a.id == j && sf5Var.b == i) {
            sf5Var.n = true;
        }
        yvcVar.a(null);
    }

    public final void e(sf5 sf5Var, boolean z, yvc yvcVar) {
        boolean z2 = sf5Var.m;
        TL_wallet.tonConnectSession tonconnectsession = sf5Var.a;
        if (z2) {
            return;
        }
        if (!sf5Var.n && !i(sf5Var) && A(sf5Var) && (z || sf5Var.l >= 0 || "disconnect".equals(sf5Var.e) || sf5Var.p)) {
            sf5Var.m = true;
            sd sdVar = new sd(this, sf5Var, yvcVar, (byte) 24);
            String string = ep7.s1(this.a).d4.getString(k(tonconnectsession.id, sf5Var.b), null);
            if (string != null) {
                try {
                    try {
                        E(tonconnectsession.id, sf5Var.b, new JSONObject(string), sdVar);
                    } catch (Exception e) {
                        e = e;
                        sdVar = sdVar;
                        sdVar.a(h("restore response", e));
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } else {
                this.b.F(true, false, false, new ad5(this, sdVar, sf5Var, z, (byte) 1));
            }
        } else {
            yvcVar.a("Request expired, was processed, or the wallet changed");
        }
    }

    public final boolean i(sf5 sf5Var) {
        long currentTime = this.f.getCurrentTime();
        if (sf5Var.c > currentTime) {
            vf5 vf5Var = sf5Var.f;
            if (vf5Var != null) {
                long j = vf5Var.a;
                if (j == 0 || j > currentTime) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void l(TL_wallet.tonConnectSession tonconnectsession, String str, j92 j92Var) {
        if (!this.c.remove(Long.valueOf(tonconnectsession.id))) {
            return;
        }
        if (str == null) {
            Collection.EL.removeIf(this.d, new we5(tonconnectsession, (byte) 1));
            this.b.W();
        }
        j92Var.a(str);
    }

    public final void o(int i, long j) {
        sf5 sf5Var = this.g;
        if (sf5Var != null && sf5Var.a.id == j && sf5Var.b == i && !sf5Var.m) {
            sf5Var.n = true;
            Runnable runnable = sf5Var.r;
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
        we5 we5Var = new we5(tonconnectsession, (byte) 0);
        ArrayList arrayList = this.d;
        Collection.EL.removeIf(arrayList, we5Var);
        if (!tonconnectsession.closed) {
            arrayList.add(tonconnectsession);
        }
        sf5 sf5Var = this.g;
        if (sf5Var != null) {
            TL_wallet.tonConnectSession tonconnectsession2 = sf5Var.a;
            if (tonconnectsession2.id == tonconnectsession.id && (tonconnectsession.closed || tonconnectsession.closing || !Objects.equals(tonconnectsession.client_id, tonconnectsession2.client_id) || !Arrays.equals(tonconnectsession.nonce, tonconnectsession2.nonce) || (tonconnectmanifest = tonconnectsession.manifest) == null || (tonconnectmanifest2 = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectmanifest2.url) || !Objects.equals(tonconnectsession.manifest.name, tonconnectsession2.manifest.name) || ((webDocument = tonconnectsession.manifest.icon) != (webDocument2 = tonconnectsession2.manifest.icon) && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))))) {
                sf5Var.q = true;
                o(sf5Var.b, tonconnectsession.id);
            }
        }
        v18.f(this.a).k(v18.e4, this.b, tonconnectsession);
    }

    public final void u(sf5 sf5Var) {
        sf5Var.r = null;
        if (!sf5Var.m && this.g == sf5Var) {
            this.g = null;
        }
    }

    public final void y(sf5 sf5Var, pd5 pd5Var, Object obj, int i, String str, yvc yvcVar) {
        Utilities.e.b(new ru(this, sf5Var, i, obj, str, pd5Var, yvcVar, (byte) 6));
    }
}
