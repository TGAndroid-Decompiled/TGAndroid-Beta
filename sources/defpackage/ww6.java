package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class ww6 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ww6(int i, ArrayList arrayList, HashMap hashMap, ubf ubfVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = ubfVar;
    }

    private final void a() {
        bf4 bf4Var = (bf4) this.c;
        qe4 qe4Var = (qe4) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = bf4Var.k;
        int i2 = this.b;
        if (i2 == i && bf4Var.f && qe4Var != null) {
            qe4Var.run();
        }
        bf4Var.a(i2, -5, arrayList);
    }

    private final void b() {
        js4 js4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        ubf ubfVar = (ubf) this.d;
        if (eVar.getParentActivity() == null) {
            return;
        }
        boolean z = tLObject instanceof Vector;
        int i = this.b;
        if (z) {
            Vector vector = (Vector) tLObject;
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < vector.objects.size(); i2++) {
                try {
                    arrayList.add(Long.valueOf(gj3.n((ukc) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            js4Var = new js4(eVar, i, arrayList);
        } else {
            js4Var = new js4(eVar, i, null);
        }
        js4Var.v2 = ubfVar;
        eVar.showDialog(js4Var);
    }

    private final void c() {
        pb5 pb5Var = (pb5) this.c;
        String str = (String) this.e;
        int i = this.b;
        if (pb5Var.c((e0g) this.d, i)) {
            pb5Var.f(str);
            return;
        }
        pb5Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void d() {
        String str;
        JSONArray optJSONArray;
        JSONObject jSONObject = (JSONObject) this.e;
        pb5 pb5Var = ((ob5) this.c).c;
        if (pb5Var.c((e0g) this.d, this.b)) {
            c cVar = pb5Var.c;
            String str2 = pb5Var.b;
            ru3 ru3Var = pb5Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                nu8.A(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                pb5Var.d(sb.toString());
                pb5Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                pb5Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(pb5Var.f, jSONObject.optString("id"))) {
                    pb5Var.e = true;
                    pb5Var.j = 0;
                    pb5Var.l = SystemClock.elapsedRealtime();
                    nm.r(pb5Var.o);
                    nm.r(ru3Var);
                    nm.i3(ru3Var, 15000L);
                    pb5Var.d("subscription acknowledged; requested transactions and account state");
                }
            } else if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                pb5Var.d("received pong");
                pb5Var.l = SystemClock.elapsedRealtime();
            } else if (!pb5Var.e) {
                pb5Var.d("ignoring message before subscription; type=" + jSONObject.optString("type") + ", status=" + optString);
            } else {
                String optString2 = jSONObject.optString("type");
                if (!"account_state_change".equals(optString2) || c.b(str2, jSONObject.optString("account"))) {
                    if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                        pb5Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                        return;
                    }
                    JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                    JSONObject optJSONObject = jSONObject.optJSONObject("state");
                    StringBuilder p = nu8.p("event type=", optString2, ", finality=");
                    p.append(jSONObject.optString("finality"));
                    p.append(", trace=");
                    p.append(jSONObject.optString("trace_external_hash_norm"));
                    String str3 = "";
                    if (optJSONArray2 == null) {
                        str = "";
                    } else {
                        str = ", transactions=" + optJSONArray2.length();
                    }
                    p.append(str);
                    if (optJSONObject != null) {
                        str3 = ", balance=" + optJSONObject.optString("balance");
                    }
                    p.append(str3);
                    pb5Var.d(p.toString());
                    if ("transactions".equals(optString2)) {
                        if (str2 != null && (optJSONArray = jSONObject.optJSONArray("transactions")) != null) {
                            JSONArray jSONArray = new JSONArray();
                            for (int i = 0; i < optJSONArray.length(); i++) {
                                JSONObject optJSONObject2 = optJSONArray.optJSONObject(i);
                                if (optJSONObject2 != null && c.b(str2, optJSONObject2.optString("account"))) {
                                    jSONArray.put(optJSONObject2);
                                }
                            }
                            if (jSONArray.length() != 0) {
                                try {
                                    JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
                                    jSONObject2.put("transactions", jSONArray);
                                    cVar.a0(jSONObject2);
                                    return;
                                } catch (JSONException unused) {
                                    pb5Var.d("could not filter streaming transactions");
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    cVar.a0(jSONObject);
                }
            }
        }
    }

    private final void e() {
        int i;
        long G1;
        hk5 hk5Var = (hk5) this.c;
        ArrayList arrayList = (ArrayList) this.e;
        hk5Var.getClass();
        String lowerCase = ((String) this.d).trim().toLowerCase();
        int length = lowerCase.length();
        int i2 = this.b;
        if (length == 0) {
            nm.h3(new nb5(hk5Var, i2, new ArrayList(), (byte) 2));
            return;
        }
        boolean z = true;
        boolean z2 = 0;
        String S0 = fj6.D0().S0(lowerCase, true, false);
        S0 = (lowerCase.equals(S0) || S0.length() == 0) ? null : null;
        if (S0 != null) {
            i = 1;
        } else {
            i = 0;
        }
        int i3 = i + 1;
        String[] strArr = new String[i3];
        strArr[0] = lowerCase;
        if (S0 != null) {
            strArr[1] = S0;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            TLObject tLObject = (TLObject) arrayList.get(i4);
            if (tLObject instanceof TLRPC.ChatParticipant) {
                G1 = ((TLRPC.ChatParticipant) tLObject).user_id;
            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                G1 = dc7.G1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i4++;
                z = true;
                z2 = 0;
            }
            k2d b2 = mk7.w1(hk5Var.x.a).b2(Long.valueOf(G1));
            if (!faf.D(b2)) {
                String lowerCase2 = faf.r(b2).toLowerCase();
                String S02 = fj6.D0().S0(lowerCase2, z, z2);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i5 = z2;
                int i6 = i5;
                while (true) {
                    if (i5 < i3) {
                        String str = strArr[i5];
                        if (!lowerCase2.startsWith(str) && !y69.s(" ", str, lowerCase2) && (S02 == null || (!S02.startsWith(str) && !y69.s(" ", str, S02)))) {
                            String p = faf.p(b2);
                            if (p != null && p.startsWith(str)) {
                                i6 = 2;
                            }
                        } else {
                            i6 = 1;
                        }
                        if (i6 != 0) {
                            arrayList2.add(tLObject);
                            break;
                        }
                        i5++;
                    }
                }
            }
            i4++;
            z = true;
            z2 = 0;
        }
        nm.h3(new nb5(hk5Var, i2, arrayList2, (byte) 2));
    }

    private final void f() {
        boolean z;
        ul5 ul5Var = (ul5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = ul5Var.T;
        ArrayList arrayList = ul5Var.U;
        if (this.b == ul5Var.Z) {
            boolean isEmpty = arrayList.isEmpty();
            ul5Var.Y = false;
            if (tLObject instanceof ifd) {
                ifd ifdVar = (ifd) tLObject;
                if (ifdVar instanceof kfd) {
                    ul5Var.c0 = ((kfd) ifdVar).messages.size();
                } else if (ifdVar instanceof mfd) {
                    ul5Var.c0 = ((mfd) ifdVar).count;
                }
                ul5Var.f0 = ifdVar.next_rate;
                mk7.w1(i).o4(ifdVar.users, false);
                mk7.w1(i).h4(ifdVar.chats, false);
                for (int i2 = 0; i2 < ifdVar.messages.size(); i2++) {
                    dc7 dc7Var = new dc7(i, ifdVar.messages.get(i2), false, true);
                    dc7Var.a6(str, true);
                    arrayList.add(dc7Var);
                }
                if (arrayList.size() >= ul5Var.c0) {
                    z = true;
                } else {
                    z = false;
                }
                ul5Var.b0 = z;
                ul5Var.X();
            } else {
                ul5Var.b0 = true;
                ul5Var.c0 = arrayList.size();
            }
            ul5Var.O(true);
            if (isEmpty) {
                ((c7a) ul5Var).i0.z0.g1(0, 0);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ww6.run():void");
    }

    public ww6(bh9 bh9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = bh9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public ww6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public ww6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public ww6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public ww6(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}
