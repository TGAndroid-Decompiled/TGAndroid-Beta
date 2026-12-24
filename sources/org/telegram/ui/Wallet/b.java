package org.telegram.ui.Wallet;

import android.text.TextUtils;
import j$.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_wallet_getTransactions;
import org.telegram.ui.Wallet.WalletEngine2;
public final class b {
    public boolean i;
    public boolean j;
    public boolean l;
    public final c n;
    public final ifc a = new ifc();
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final HashSet d = new HashSet();
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final HashMap g = new HashMap();
    public String h = "";
    public int k = -1;
    public int m = -1;

    public b(c cVar) {
        this.n = cVar;
    }

    public static TL_wallet.walletTransaction d(String str, ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            if (TextUtils.equals(((TL_wallet.walletTransaction) arrayList.get(i)).id, str)) {
                return (TL_wallet.walletTransaction) arrayList.get(i);
            }
        }
        return null;
    }

    public static String k(JSONObject jSONObject) {
        String optString = jSONObject.optString("lt", "");
        String optString2 = jSONObject.optString("hash", "");
        if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
            return ho4.p(optString, ":", optString2);
        }
        return null;
    }

    public final void a() {
        int i = this.n.a;
        if (this.m >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.m, true);
            this.m = -1;
        }
        if (this.k >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.k, true);
            this.k = -1;
        }
        this.l = false;
        this.j = false;
    }

    public final boolean b(TL_wallet.walletTransaction wallettransaction) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (arrayList.get(i) == wallettransaction) {
                return true;
            }
            i++;
        }
    }

    public final TL_wallet.walletTransaction c(TL_wallet.walletTransaction wallettransaction) {
        TL_wallet.walletTransaction d = d(wallettransaction.id, this.b);
        if (d != null) {
            return d;
        }
        String str = wallettransaction.id;
        HashMap hashMap = this.f;
        TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) hashMap.get(str);
        if (wallettransaction2 != null && b(wallettransaction2)) {
            return wallettransaction2;
        }
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) hashMap.get((String) it.next());
            if (wallettransaction3 != null && b(wallettransaction3) && c.D0(wallettransaction3, wallettransaction)) {
                return wallettransaction3;
            }
        }
        return null;
    }

    public final void e(TL_wallet.walletTransaction wallettransaction) {
        String str = wallettransaction.id;
        HashMap hashMap = this.e;
        hashMap.remove(str);
        String str2 = wallettransaction.id;
        HashMap hashMap2 = this.f;
        TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) hashMap2.get(str2);
        HashSet hashSet = this.d;
        ArrayList arrayList = new ArrayList(hashSet);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str3 = (String) obj;
            TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) hashMap2.get(str3);
            if (TextUtils.equals(str3, wallettransaction.id) || (wallettransaction3 != null && (wallettransaction3 == wallettransaction2 || c.D0(wallettransaction3, wallettransaction)))) {
                hashSet.remove(str3);
                hashMap.remove(str3);
            }
        }
    }

    public final TL_wallet.walletTransaction f(JSONObject jSONObject, JSONObject jSONObject2) {
        boolean z;
        boolean z2;
        boolean z3;
        JSONObject jSONObject3;
        String optString;
        JSONObject optJSONObject;
        String string;
        JSONObject jSONObject4;
        String optString2;
        String str;
        JSONObject optJSONObject2;
        JSONObject optJSONObject3;
        int i;
        c cVar = this.n;
        try {
            if (c.b(jSONObject.getString("account"), cVar.A())) {
                JSONObject jSONObject5 = jSONObject.getJSONObject("description");
                if (!jSONObject5.optBoolean("destroyed")) {
                    boolean optBoolean = jSONObject5.optBoolean("aborted");
                    JSONObject optJSONObject4 = jSONObject5.optJSONObject("compute_ph");
                    if (optJSONObject4 == null || optJSONObject4.optBoolean("skipped") || (optJSONObject4.optBoolean("success") && optJSONObject4.optInt("exit_code") == 0)) {
                        String A = cVar.A();
                        JSONObject optJSONObject5 = jSONObject.optJSONObject("in_msg");
                        ArrayList arrayList = new ArrayList();
                        JSONArray optJSONArray = jSONObject.optJSONArray("out_msgs");
                        if (optJSONArray != null) {
                            int i2 = 0;
                            z = false;
                            while (i2 < optJSONArray.length()) {
                                JSONObject optJSONObject6 = optJSONArray.optJSONObject(i2);
                                if (optJSONObject6 != null) {
                                    if (optJSONObject6.optBoolean("bounced")) {
                                        i = i2;
                                        z = true;
                                    } else if (!optJSONObject6.isNull("value") && Long.parseLong(optJSONObject6.getString("value")) > 0) {
                                        i = i2;
                                        if (!c.b(optJSONObject6.getString("destination"), A)) {
                                            arrayList.add(optJSONObject6);
                                        }
                                    }
                                    i2 = i + 1;
                                }
                                i = i2;
                                i2 = i + 1;
                            }
                        } else {
                            z = false;
                        }
                        if (!z && optJSONObject5 != null && !optJSONObject5.isNull("source") && !optJSONObject5.isNull("value") && c.b(optJSONObject5.getString("destination"), A) && !c.b(optJSONObject5.getString("source"), A) && !optJSONObject5.optBoolean("bounced") && Long.parseLong(optJSONObject5.getString("value")) > 0 && arrayList.isEmpty()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2 && !z && !optBoolean && arrayList.size() == 1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z2 || z3) {
                            if (!z3 || ((optJSONObject3 = jSONObject5.optJSONObject("action")) != null && optJSONObject3.optBoolean("success") && !optJSONObject3.optBoolean("no_funds") && optJSONObject3.optInt("result_code") == 0)) {
                                if (z2) {
                                    jSONObject3 = optJSONObject5;
                                } else {
                                    jSONObject3 = (JSONObject) arrayList.get(0);
                                }
                                long parseLong = Long.parseLong(jSONObject3.getString("value"));
                                if (!z2 || parseLong >= pk7.u1(cVar.a).n4.D0.f()) {
                                    TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                                    String k = k(jSONObject);
                                    wallettransaction.id = k;
                                    if (k != null) {
                                        wallettransaction.tx_hash = jSONObject.getString("hash");
                                        wallettransaction.messageHash = jSONObject3.optString("hash", null);
                                        if (z3 && optJSONObject5 != null && (optJSONObject2 = optJSONObject5.optJSONObject("message_content")) != null) {
                                            if (optJSONObject5.isNull("source")) {
                                                wallettransaction.normalMessageBodyHash = optJSONObject2.optString("hash", null);
                                            } else {
                                                wallettransaction.gaslessMessageBodyHash = optJSONObject2.optString("hash", null);
                                            }
                                        }
                                        wallettransaction.incoming = z2;
                                        if (!z2) {
                                            parseLong = -parseLong;
                                        }
                                        wallettransaction.amount = parseLong;
                                        wallettransaction.date = jSONObject.getInt("now");
                                        wallettransaction.fee = Long.parseLong(jSONObject.getString("total_fees"));
                                        wallettransaction.feeUnknown = false;
                                        wallettransaction.failed = false;
                                        wallettransaction.pending = false;
                                        wallettransaction.phase = WalletEngine2.SendPhase.CONFIRMED;
                                        wallettransaction.comment_encrypted = WalletEngine2.isEncryptedComment(jSONObject3);
                                        JSONObject optJSONObject7 = jSONObject3.optJSONObject("message_content");
                                        if (optJSONObject7 == null) {
                                            optString = null;
                                        } else {
                                            optString = optJSONObject7.optString("body", null);
                                        }
                                        if (optJSONObject7 == null) {
                                            optJSONObject = null;
                                        } else {
                                            optJSONObject = optJSONObject7.optJSONObject("decoded");
                                        }
                                        if (wallettransaction.comment_encrypted) {
                                            try {
                                                wallettransaction.comment = WalletEngine2.encryptedCommentPayload(optString);
                                            } catch (Exception unused) {
                                                wallettransaction.comment_encrypted = false;
                                            }
                                        } else if (optJSONObject != null && "text_comment".equals(optJSONObject.optString("type"))) {
                                            wallettransaction.comment = optJSONObject.optString("comment", null);
                                        } else {
                                            wallettransaction.comment = WalletEngine2.textCommentFromBody(optString);
                                        }
                                        String str2 = wallettransaction.comment;
                                        if (str2 != null && str2.isEmpty()) {
                                            wallettransaction.comment = null;
                                        }
                                        if (z2) {
                                            string = optJSONObject5.getString("source");
                                        } else {
                                            string = jSONObject3.getString("destination");
                                        }
                                        JSONObject optJSONObject8 = jSONObject2.optJSONObject("address_book");
                                        if (optJSONObject8 != null && string != null) {
                                            Iterator<String> keys = optJSONObject8.keys();
                                            while (keys.hasNext()) {
                                                String next = keys.next();
                                                if (c.b(next, string)) {
                                                    jSONObject4 = optJSONObject8.optJSONObject(next);
                                                    break;
                                                }
                                            }
                                        }
                                        jSONObject4 = null;
                                        TL_wallet.walletTransactionPeerAddress wallettransactionpeeraddress = new TL_wallet.walletTransactionPeerAddress();
                                        if (jSONObject4 == null) {
                                            optString2 = c.l0(string, false);
                                        } else {
                                            optString2 = jSONObject4.optString("user_friendly", string);
                                        }
                                        wallettransactionpeeraddress.address = optString2;
                                        if (jSONObject4 != null && !jSONObject4.isNull("domain")) {
                                            str = jSONObject4.optString("domain", null);
                                        } else {
                                            str = null;
                                        }
                                        wallettransactionpeeraddress.domain = str;
                                        if (!c.b(wallettransactionpeeraddress.address, string)) {
                                            return null;
                                        }
                                        wallettransaction.peer = wallettransactionpeeraddress;
                                        return wallettransaction;
                                    }
                                    return null;
                                }
                                return null;
                            }
                            return null;
                        }
                        return null;
                    }
                    return null;
                }
                return null;
            }
            return null;
        } catch (Exception e) {
            c.p("stream transaction parse failed", e);
            return null;
        }
    }

    public final void g(TL_wallet.walletTransaction wallettransaction) {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.b;
            if (i >= arrayList.size() || ((TL_wallet.walletTransaction) arrayList.get(i)).date < wallettransaction.date) {
                break;
            }
            i++;
        }
        arrayList.add(i, wallettransaction);
    }

    public final void h() {
        if (this.j) {
            return;
        }
        TLMethod_wallet_getTransactions tLMethod_wallet_getTransactions = new TLMethod_wallet_getTransactions();
        tLMethod_wallet_getTransactions.inbound = true;
        tLMethod_wallet_getTransactions.outbound = true;
        tLMethod_wallet_getTransactions.limit = 10;
        tLMethod_wallet_getTransactions.offset = "";
        this.j = true;
        this.k = ConnectionsManager.getInstance(this.n.a).sendRequestTyped(tLMethod_wallet_getTransactions, new tc((byte) 0), new k95(this, tLMethod_wallet_getTransactions, (byte) 1));
    }

    public final void i() {
        if (this.l || this.i) {
            return;
        }
        TLMethod_wallet_getTransactions tLMethod_wallet_getTransactions = new TLMethod_wallet_getTransactions();
        tLMethod_wallet_getTransactions.inbound = true;
        tLMethod_wallet_getTransactions.outbound = true;
        tLMethod_wallet_getTransactions.limit = 10;
        tLMethod_wallet_getTransactions.offset = this.h;
        this.l = true;
        this.m = ConnectionsManager.getInstance(this.n.a).sendRequestTyped(tLMethod_wallet_getTransactions, new tc((byte) 0), new k95(this, tLMethod_wallet_getTransactions, (byte) 0));
    }

    public final void j() {
        c cVar = this.n;
        xw7.f(cVar.a).k(xw7.i4, this, cVar);
    }

    public final void l() {
        int i;
        TL_wallet.WalletTransactionPeer walletTransactionPeer;
        String str;
        ifc ifcVar = this.a;
        HashMap hashMap = ifcVar.b;
        HashSet hashSet = ifcVar.a;
        c cVar = this.n;
        ArrayList arrayList = cVar.p;
        cVar.z0(arrayList);
        ArrayList arrayList2 = this.b;
        cVar.z0(arrayList2);
        int size = arrayList.size();
        while (true) {
            size--;
            i = 0;
            if (size < 0) {
                break;
            }
            TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) arrayList.get(size);
            if (!TextUtils.isEmpty(wallettransaction.id) || !TextUtils.isEmpty(wallettransaction.tx_hash) || !TextUtils.isEmpty(wallettransaction.messageHash)) {
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                    if ((!TextUtils.isEmpty(wallettransaction.id) && TextUtils.equals(wallettransaction.id, wallettransaction2.id)) || (wallettransaction.incoming == wallettransaction2.incoming && (c.t0(wallettransaction.tx_hash, wallettransaction2.tx_hash) || c.t0(wallettransaction.messageHash, wallettransaction2.messageHash)))) {
                        if (TextUtils.isEmpty(wallettransaction2.gaslessMessageBodyHash)) {
                            wallettransaction2.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
                        }
                        if (TextUtils.isEmpty(wallettransaction2.normalMessageBodyHash)) {
                            wallettransaction2.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
                        }
                        arrayList.remove(size);
                        n95 n95Var = (n95) cVar.u.remove(wallettransaction);
                        if (n95Var != null) {
                            n95Var.c();
                        }
                    }
                }
            }
        }
        HashSet hashSet2 = new HashSet();
        int i2 = 0;
        while (i2 < arrayList2.size()) {
            String str2 = ((TL_wallet.walletTransaction) arrayList2.get(i2)).id;
            if (!TextUtils.isEmpty(str2) && !hashSet2.add(str2)) {
                arrayList2.remove(i2);
                i2--;
            }
            i2++;
        }
        ArrayList arrayList3 = this.c;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
        arrayList3.addAll(arrayList2);
        List.EL.sort(arrayList3, new t23((byte) 25));
        hashSet.clear();
        hashMap.clear();
        int size3 = arrayList3.size();
        while (i < size3) {
            Object obj2 = arrayList3.get(i);
            i++;
            TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj2;
            if (wallettransaction3 != null && (walletTransactionPeer = wallettransaction3.peer) != null && (str = walletTransactionPeer.address) != null && !str.isEmpty()) {
                hashSet.add(str);
            }
        }
        hashMap.clear();
        ifcVar.b(4, new ArrayList(hashSet));
    }
}
