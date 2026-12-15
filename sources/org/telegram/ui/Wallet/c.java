package org.telegram.ui.Wallet;

import android.content.Context;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.util.Base64;
import android.util.LruCache;
import j$.util.DesugarCollections;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.math.RoundingMode;
import java.security.SecureRandom;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class c {
    public static volatile c[] U = new c[4];
    public static final long[] V = {1500, 2500, 4000, 6000, 10000, 15000, 20000};
    public static final LruCache W = new LruCache(4096);
    public static DecimalFormat X;
    public String A;
    public int B;
    public int F;
    public final ArrayList K;
    public final List L;
    public String M;
    public final t75 N;
    public final HashMap O;
    public final HashMap P;
    public final HashMap Q;
    public final HashMap R;
    public ArrayList S;
    public HashMap T;
    public final int a;
    public WalletEngine2 b;
    public n95 c;
    public String d;
    public TL_wallet.WalletState e;
    public TL_update.TL_updateWalletGaslessInfo f;
    public final cb5 g;
    public final n73 h;
    public Boolean i;
    public String j;
    public long k;
    public boolean l;
    public boolean m;
    public b n;
    public r85 o;
    public w95 t;
    public String v;
    public String z;
    public final ArrayList p = new ArrayList();
    public final HashMap q = new HashMap();
    public final HashMap r = new HashMap();
    public final ArrayList s = new ArrayList();
    public final HashMap u = new HashMap();
    public final ArrayList w = new ArrayList();
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final t75 C = new Runnable(this) {
        public final c b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            r85 r85Var;
            byte b = r2;
            int i = 0;
            c cVar = this.b;
            switch (b) {
                case 0:
                    cVar.j0();
                    cVar.W();
                    return;
                case 1:
                    if ((!TextUtils.isEmpty(cVar.z) || !TextUtils.isEmpty(cVar.A)) && (r85Var = cVar.o) != null && cVar.n != null) {
                        ArrayList arrayList = r85Var.b;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList.get(i2);
                                i2++;
                                if (cVar.Q((TL_wallet.nftItem) obj)) {
                                    ArrayList arrayList2 = cVar.n.b;
                                    int size2 = arrayList2.size();
                                    while (i < size2) {
                                        Object obj2 = arrayList2.get(i);
                                        i++;
                                        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                                        if (wallettransaction.incoming && cVar.Q(wallettransaction.nft)) {
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    cVar.B().d();
                    cVar.H().h();
                    cVar.M();
                    int i3 = cVar.B;
                    long[] jArr = c.V;
                    if (i3 < 7) {
                        t75 t75Var = cVar.C;
                        cVar.B = i3 + 1;
                        bm.g3(t75Var, jArr[i3]);
                        return;
                    }
                    return;
                case 2:
                    w95 w95Var = cVar.t;
                    if (w95Var != null && w95Var.d) {
                        cVar.M();
                        return;
                    }
                    return;
                default:
                    int i4 = cVar.a;
                    r85 r85Var2 = cVar.o;
                    if (r85Var2 != null) {
                        r85Var2.d();
                    }
                    a7b.v(i4, false).M(wkc.h(i4).e());
                    return;
            }
        }
    };
    public int D = -1;
    public int E = -1;
    public int G = 0;
    public final HashSet H = new HashSet();
    public final t75 I = new Runnable(this) {
        public final c b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            r85 r85Var;
            byte b = r2;
            int i = 0;
            c cVar = this.b;
            switch (b) {
                case 0:
                    cVar.j0();
                    cVar.W();
                    return;
                case 1:
                    if ((!TextUtils.isEmpty(cVar.z) || !TextUtils.isEmpty(cVar.A)) && (r85Var = cVar.o) != null && cVar.n != null) {
                        ArrayList arrayList = r85Var.b;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList.get(i2);
                                i2++;
                                if (cVar.Q((TL_wallet.nftItem) obj)) {
                                    ArrayList arrayList2 = cVar.n.b;
                                    int size2 = arrayList2.size();
                                    while (i < size2) {
                                        Object obj2 = arrayList2.get(i);
                                        i++;
                                        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                                        if (wallettransaction.incoming && cVar.Q(wallettransaction.nft)) {
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    cVar.B().d();
                    cVar.H().h();
                    cVar.M();
                    int i3 = cVar.B;
                    long[] jArr = c.V;
                    if (i3 < 7) {
                        t75 t75Var = cVar.C;
                        cVar.B = i3 + 1;
                        bm.g3(t75Var, jArr[i3]);
                        return;
                    }
                    return;
                case 2:
                    w95 w95Var = cVar.t;
                    if (w95Var != null && w95Var.d) {
                        cVar.M();
                        return;
                    }
                    return;
                default:
                    int i4 = cVar.a;
                    r85 r85Var2 = cVar.o;
                    if (r85Var2 != null) {
                        r85Var2.d();
                    }
                    a7b.v(i4, false).M(wkc.h(i4).e());
                    return;
            }
        }
    };
    public final t75 J = new Runnable(this) {
        public final c b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            r85 r85Var;
            byte b = r2;
            int i = 0;
            c cVar = this.b;
            switch (b) {
                case 0:
                    cVar.j0();
                    cVar.W();
                    return;
                case 1:
                    if ((!TextUtils.isEmpty(cVar.z) || !TextUtils.isEmpty(cVar.A)) && (r85Var = cVar.o) != null && cVar.n != null) {
                        ArrayList arrayList = r85Var.b;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList.get(i2);
                                i2++;
                                if (cVar.Q((TL_wallet.nftItem) obj)) {
                                    ArrayList arrayList2 = cVar.n.b;
                                    int size2 = arrayList2.size();
                                    while (i < size2) {
                                        Object obj2 = arrayList2.get(i);
                                        i++;
                                        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                                        if (wallettransaction.incoming && cVar.Q(wallettransaction.nft)) {
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    cVar.B().d();
                    cVar.H().h();
                    cVar.M();
                    int i3 = cVar.B;
                    long[] jArr = c.V;
                    if (i3 < 7) {
                        t75 t75Var = cVar.C;
                        cVar.B = i3 + 1;
                        bm.g3(t75Var, jArr[i3]);
                        return;
                    }
                    return;
                case 2:
                    w95 w95Var = cVar.t;
                    if (w95Var != null && w95Var.d) {
                        cVar.M();
                        return;
                    }
                    return;
                default:
                    int i4 = cVar.a;
                    r85 r85Var2 = cVar.o;
                    if (r85Var2 != null) {
                        r85Var2.d();
                    }
                    a7b.v(i4, false).M(wkc.h(i4).e());
                    return;
            }
        }
    };

    public c(int i) {
        this.F = -1;
        boolean z = false;
        ArrayList arrayList = new ArrayList();
        this.K = arrayList;
        this.L = DesugarCollections.unmodifiableList(arrayList);
        this.N = new Runnable(this) {
            public final c b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                r85 r85Var;
                byte b = r2;
                int i2 = 0;
                c cVar = this.b;
                switch (b) {
                    case 0:
                        cVar.j0();
                        cVar.W();
                        return;
                    case 1:
                        if ((!TextUtils.isEmpty(cVar.z) || !TextUtils.isEmpty(cVar.A)) && (r85Var = cVar.o) != null && cVar.n != null) {
                            ArrayList arrayList2 = r85Var.b;
                            int size = arrayList2.size();
                            int i22 = 0;
                            while (true) {
                                if (i22 < size) {
                                    Object obj = arrayList2.get(i22);
                                    i22++;
                                    if (cVar.Q((TL_wallet.nftItem) obj)) {
                                        ArrayList arrayList22 = cVar.n.b;
                                        int size2 = arrayList22.size();
                                        while (i2 < size2) {
                                            Object obj2 = arrayList22.get(i2);
                                            i2++;
                                            TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                                            if (wallettransaction.incoming && cVar.Q(wallettransaction.nft)) {
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        cVar.B().d();
                        cVar.H().h();
                        cVar.M();
                        int i3 = cVar.B;
                        long[] jArr = c.V;
                        if (i3 < 7) {
                            t75 t75Var = cVar.C;
                            cVar.B = i3 + 1;
                            bm.g3(t75Var, jArr[i3]);
                            return;
                        }
                        return;
                    case 2:
                        w95 w95Var = cVar.t;
                        if (w95Var != null && w95Var.d) {
                            cVar.M();
                            return;
                        }
                        return;
                    default:
                        int i4 = cVar.a;
                        r85 r85Var2 = cVar.o;
                        if (r85Var2 != null) {
                            r85Var2.d();
                        }
                        a7b.v(i4, false).M(wkc.h(i4).e());
                        return;
                }
            }
        };
        this.O = new HashMap();
        this.P = new HashMap();
        this.Q = new HashMap();
        this.R = new HashMap();
        this.a = i;
        try {
            this.m = C().getSharedPreferences("gram_wallet", 0).getBoolean("passcode", true);
        } catch (Exception e) {
            n("failed to load prefs", e);
        }
        this.h = new n73(this);
        l0();
        k0();
        S("requesting has walt balance");
        this.F = ConnectionsManager.getInstance(this.a).sendRequestTyped(new TL_wallet.getExistingWaltBalance(), new tc((byte) 0), new u75(this, (byte) 0));
        this.g = new cb5(this);
        t75 t75Var = this.N;
        Object obj = n95.g;
        synchronized (n95.class) {
            Iterator it = n95.j.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                Runnable runnable = (Runnable) weakReference.get();
                if (runnable == null) {
                    n95.j.remove(weakReference);
                } else if (runnable == t75Var) {
                    z = true;
                }
            }
            if (t75Var != null && !z) {
                n95.j.add(new WeakReference(t75Var));
            }
        }
        j0();
    }

    public static boolean A0(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        if ((TextUtils.isEmpty(wallettransaction.id) || !TextUtils.equals(wallettransaction.id, wallettransaction2.id)) && !q0(wallettransaction.tx_hash, wallettransaction2.tx_hash) && !q0(wallettransaction.messageHash, wallettransaction2.messageHash)) {
            if (!wallettransaction.incoming && !wallettransaction2.incoming) {
                if (!q0(wallettransaction.gaslessMessageBodyHash, wallettransaction2.gaslessMessageBodyHash) && !q0(wallettransaction.normalMessageBodyHash, wallettransaction2.normalMessageBodyHash)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public static String B0(String str) {
        if (str == null) {
            return null;
        }
        if (str.matches("-?[0-9]+:[0-9a-fA-F]{64}")) {
            return str.toLowerCase(Locale.ROOT);
        }
        try {
            byte[] decode = Base64.decode(str.replace('-', '+').replace('_', '/'), 0);
            if (decode.length != 36) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            sb.append((int) decode[1]);
            sb.append(':');
            for (int i = 2; i < 34; i++) {
                sb.append(Character.forDigit((decode[i] >> 4) & 15, 16));
                sb.append(Character.forDigit(decode[i] & 15, 16));
            }
            return sb.toString();
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static Context C() {
        org.telegram.ui.ActionBar.e S = LaunchActivity.S();
        if (S != null && S.getContext() != null) {
            return S.getContext();
        }
        return org.telegram.messenger.a.b;
    }

    public static c D(int i) {
        c cVar;
        c cVar2 = U[i];
        if (cVar2 == null) {
            synchronized (c.class) {
                cVar = U[i];
                if (cVar == null) {
                    c[] cVarArr = U;
                    c cVar3 = new c(i);
                    cVarArr[i] = cVar3;
                    cVar = cVar3;
                }
            }
            return cVar;
        }
        return cVar2;
    }

    public static TL_update.TL_updateSentWalletTransaction G(TLRPC.Updates updates) {
        if (updates != null) {
            TLRPC.Update update = updates.update;
            if (update instanceof TL_update.TL_updateSentWalletTransaction) {
                return (TL_update.TL_updateSentWalletTransaction) update;
            }
            ArrayList<TLRPC.Update> arrayList = updates.updates;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.Update update2 = arrayList.get(i);
                i++;
                TLRPC.Update update3 = update2;
                if (update3 instanceof TL_update.TL_updateSentWalletTransaction) {
                    return (TL_update.TL_updateSentWalletTransaction) update3;
                }
            }
            return null;
        }
        return null;
    }

    public static void L(IdentityHashMap identityHashMap, HashMap hashMap, int i, TL_wallet.walletTransaction wallettransaction, boolean z) {
        TreeSet treeSet = (TreeSet) identityHashMap.get(wallettransaction);
        if (z) {
            if (treeSet == null) {
                treeSet = new TreeSet();
                identityHashMap.put(wallettransaction, treeSet);
            }
            treeSet.add(Integer.valueOf(i));
        } else if (treeSet != null) {
            treeSet.remove(Integer.valueOf(i));
        }
        ArrayList z0 = z0(wallettransaction);
        int size = z0.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = z0.get(i2);
            i2++;
            String str = (String) obj;
            TreeSet treeSet2 = (TreeSet) hashMap.get(str);
            if (z) {
                if (treeSet2 == null) {
                    treeSet2 = new TreeSet();
                    hashMap.put(str, treeSet2);
                }
                treeSet2.add(Integer.valueOf(i));
            } else if (treeSet2 != null) {
                treeSet2.remove(Integer.valueOf(i));
            }
        }
    }

    public static boolean N(String str) {
        if (!"WALLET_SEND_CANCELLED".equals(str) && !"PASSCODE_FAILED".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public static void S(String str) {
        zf4.b("[gram-wallet] ".concat(str));
    }

    public static boolean T(xa7 xa7Var, TL_wallet.walletTransaction wallettransaction) {
        if (xa7Var != null && xa7Var.k != null && wallettransaction != null && xa7Var.Q3()) {
            TLRPC.Message message = xa7Var.k;
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionGramTransfer) {
                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) messageAction;
                long j = wallettransaction.random_id;
                if (j == 0 || message.random_id != j) {
                    if (wallettransaction.localMessageId == 0 || xa7Var.f1() != wallettransaction.localMessageId) {
                        if (!TextUtils.isEmpty(wallettransaction.id) && TextUtils.equals(wallettransaction.id, tL_messageActionGramTransfer.transaction_id)) {
                            return true;
                        }
                    } else {
                        return true;
                    }
                } else {
                    return true;
                }
            }
        }
        return false;
    }

    public static void a(ArrayList arrayList, char c, String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String y0 = y0(str);
        if (y0 != null) {
            str2 = c + "x" + y0;
        } else {
            str2 = c + "r" + str;
        }
        arrayList.add(str2);
    }

    public static boolean b(String str, String str2) {
        String B0 = B0(str);
        String B02 = B0(str2);
        if (B0 != null && B0.equals(B02)) {
            return true;
        }
        return false;
    }

    public static byte[] e0(byte[] bArr) {
        byte[] bArr2 = new byte[215];
        Arrays.fill(bArr2, (byte) 32);
        try {
            boolean z = false;
            int i = 0;
            for (byte b : bArr) {
                if (w85.e(b)) {
                    if (i > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    if (z) {
                        if (i != 215) {
                            int i2 = i + 1;
                            bArr2[i] = 32;
                            i = i2;
                            z = false;
                        } else {
                            throw new IllegalArgumentException("MNEMONIC_BACKUP_TOO_LONG");
                        }
                    }
                    if (i != 215) {
                        bArr2[i] = b;
                        i++;
                    } else {
                        throw new IllegalArgumentException("MNEMONIC_BACKUP_TOO_LONG");
                    }
                }
            }
            return bArr2;
        } catch (RuntimeException e) {
            Arrays.fill(bArr2, (byte) 0);
            throw e;
        }
    }

    public static bb5 g0(u85 u85Var) {
        boolean z;
        JSONArray jSONArray = new JSONArray();
        List<u85> list = u85Var.g;
        if (list == null) {
            list = Collections.singletonList(u85Var);
        }
        for (u85 u85Var2 : list) {
            int i = u85Var2.e;
            byte[] bArr = u85Var2.d;
            String str = u85Var2.a;
            if (i == 3) {
                if (str.indexOf(58) >= 0) {
                    if (bArr == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    str = i0(str, z);
                }
                JSONObject put = new JSONObject().put("address", str).put("amount", Long.toString(u85Var2.b));
                byte[] bArr2 = u85Var2.c;
                if (bArr2 != null && bArr2.length > 0) {
                    put.put("payload", Base64.encodeToString(bArr2, 2));
                }
                if (bArr != null && bArr.length > 0) {
                    put.put("stateInit", Base64.encodeToString(bArr, 2));
                }
                jSONArray.put(put);
            } else {
                ei6.j("WALLET_UNSUPPORTED_SEND_MODE");
                return null;
            }
        }
        return new bb5(new JSONObject().put("messages", jSONArray));
    }

    public static TL_wallet.WalletTransactionPeer h(TLRPC.User user, String str, String str2) {
        TL_wallet.WalletTransactionPeer wallettransactionpeeraddress;
        if (user != null) {
            wallettransactionpeeraddress = new TL_wallet.walletTransactionPeerUser();
            wallettransactionpeeraddress.user_id = user.id;
        } else {
            wallettransactionpeeraddress = new TL_wallet.walletTransactionPeerAddress();
        }
        wallettransactionpeeraddress.address = str;
        wallettransactionpeeraddress.domain = (TextUtils.isEmpty(str2) || "null".equals(str2)) ? null : null;
        return wallettransactionpeeraddress;
    }

    public static bb5 i(TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        int indexOf = stargiftdepositpayload.nft_address.indexOf(58);
        String str = stargiftdepositpayload.nft_address;
        if (indexOf >= 0) {
            str = i0(str, true);
        }
        return new bb5(jSONObject.put("messages", jSONArray.put(jSONObject2.put("address", str).put("amount", Long.toString(stargiftdepositpayload.amount)).put("payload", Base64.encodeToString(stargiftdepositpayload.payload, 2)))));
    }

    public static String i0(String str, boolean z) {
        byte b;
        try {
            int indexOf = str.indexOf(58);
            if (indexOf >= 0) {
                int parseInt = Integer.parseInt(str.substring(0, indexOf));
                String substring = str.substring(indexOf + 1);
                if (substring.length() == 64) {
                    byte[] bArr = new byte[36];
                    if (z) {
                        b = 17;
                    } else {
                        b = 81;
                    }
                    bArr[0] = b;
                    bArr[1] = (byte) parseInt;
                    for (int i = 0; i < 32; i++) {
                        int i2 = i << 1;
                        bArr[i + 2] = (byte) Integer.parseInt(substring.substring(i2, i2 + 2), 16);
                    }
                    int i3 = 0;
                    for (int i4 = 0; i4 < 34; i4++) {
                        i3 ^= (bArr[i4] & 255) << 8;
                        for (int i5 = 0; i5 < 8; i5++) {
                            int i6 = 32768 & i3;
                            int i7 = i3 << 1;
                            if (i6 != 0) {
                                i7 ^= 4129;
                            }
                            i3 = i7 & 65535;
                        }
                    }
                    bArr[34] = (byte) (i3 >>> 8);
                    bArr[35] = (byte) i3;
                    return Base64.encodeToString(bArr, 11);
                }
            }
            return str;
        } catch (Exception unused) {
            return str;
        }
    }

    public static void m(String str) {
        zf4.d("[gram-wallet] ".concat(str));
    }

    public static void n(String str, Throwable th) {
        zf4.e("[gram-wallet] ".concat(str), th);
    }

    public static void o(ArrayList arrayList) {
        if (arrayList != null && arrayList.size() >= 2) {
            for (int i = 0; i < arrayList.size(); i++) {
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) arrayList.get(i);
                if (wallettransaction != null && !TextUtils.isEmpty(wallettransaction.id)) {
                    int i2 = i + 1;
                    while (i2 < arrayList.size()) {
                        TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) arrayList.get(i2);
                        if (wallettransaction2 != null && TextUtils.equals(wallettransaction2.id, wallettransaction.id)) {
                            int i3 = i2 - 1;
                            arrayList.remove(i2);
                            if (wallettransaction.nft == null && wallettransaction2.nft != null) {
                                wallettransaction2.amount += wallettransaction.amount;
                                arrayList.set(i, wallettransaction2);
                            } else {
                                wallettransaction.amount += wallettransaction2.amount;
                                wallettransaction2 = wallettransaction;
                                wallettransaction = wallettransaction2;
                            }
                            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
                            if ((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift) && !(wallettransaction2.peer instanceof TL_wallet.walletTransactionPeerOnchainGift)) {
                                wallettransaction2.peer = walletTransactionPeer;
                            }
                            wallettransaction = wallettransaction2;
                            i2 = i3;
                        }
                        i2++;
                    }
                }
            }
        }
    }

    public static SpannableStringBuilder p(String str, CharSequence charSequence, int i) {
        long abs;
        String replace = charSequence.toString().replace((char) 8211, '-');
        String M0 = fi6.M0(i, null);
        if (replace.indexOf(46) < 0) {
            try {
                long parseLong = Long.parseLong(replace);
                if (parseLong >= -2147483647L && parseLong <= 2147483647L) {
                    abs = Math.abs(parseLong);
                } else {
                    abs = Math.abs(parseLong % 100) + 100;
                }
                M0 = fi6.J0((int) abs, str);
            } catch (NumberFormatException unused) {
            }
        }
        return bm.J2(M0, charSequence, "%1$s");
    }

    public static boolean q0(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (TextUtils.equals(str, str2)) {
                return true;
            }
            String y0 = y0(str);
            if (y0 != null && y0.equals(y0(str2))) {
                return true;
            }
        }
        return false;
    }

    public static SpannableStringBuilder r(long j, boolean z) {
        return p("GramCapital", s(j, z), 2131749257);
    }

    public static String s(long j, boolean z) {
        if ((j > -10000000 && j < 10000000) || z) {
            return g9b.L0(j);
        }
        DecimalFormat decimalFormat = X;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("0.##", new DecimalFormatSymbols(Locale.US));
            X = decimalFormat;
        }
        return decimalFormat.format(j / 1.0E9d);
    }

    public static String t(long j, boolean z) {
        boolean z2;
        int i;
        BigDecimal stripTrailingZeros;
        if (j > -1000000000 && j < 1000000000) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z) {
            if (z2) {
                return s(j, true);
            }
            i = 4;
        } else if (z2) {
            i = 2;
        } else {
            i = 3;
        }
        BigDecimal scale = BigDecimal.valueOf(j, 9).setScale(i, RoundingMode.DOWN);
        if (scale.signum() == 0) {
            stripTrailingZeros = new BigDecimal(BigInteger.ZERO, 0);
        } else {
            stripTrailingZeros = scale.stripTrailingZeros();
        }
        return stripTrailingZeros.toPlainString();
    }

    public static SpannableStringBuilder u(String str, float f) {
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int indexOf = str.indexOf(46);
        if (indexOf >= 0 && (i = indexOf + 1) < str.length()) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(f), i, str.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static byte[][] u0(byte[] bArr, SecureRandom secureRandom) {
        if (bArr.length == 215) {
            byte[][] bArr2 = (byte[][]) Array.newInstance(Byte.TYPE, 3, 215);
            try {
                secureRandom.nextBytes(bArr2[0]);
                secureRandom.nextBytes(bArr2[1]);
                for (int i = 0; i < bArr.length; i++) {
                    bArr2[2][i] = (byte) ((bArr[i] ^ bArr2[0][i]) ^ bArr2[1][i]);
                }
                return bArr2;
            } catch (RuntimeException e) {
                for (byte[] bArr3 : bArr2) {
                    Arrays.fill(bArr3, (byte) 0);
                }
                throw e;
            }
        }
        ei6.j("INVALID_MNEMONIC_BACKUP_SIZE");
        return null;
    }

    public static SpannableStringBuilder v(long j) {
        return w(j, false);
    }

    public static SpannableStringBuilder w(long j, boolean z) {
        return x(s(j, z));
    }

    public static SpannableStringBuilder x(String str) {
        return p("Grams", str, 2131749228);
    }

    public static boolean x0(TL_wallet.walletTransaction wallettransaction) {
        if (!wallettransaction.pending) {
            if (wallettransaction.nft != null || (wallettransaction.peer instanceof TL_wallet.walletTransactionPeerOnchainGift)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static java.lang.String y0(java.lang.String r9) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Wallet.c.y0(java.lang.String):java.lang.String");
    }

    public static ArrayList z0(TL_wallet.walletTransaction wallettransaction) {
        ArrayList arrayList = new ArrayList(5);
        if (wallettransaction != null) {
            if (!TextUtils.isEmpty(wallettransaction.id)) {
                arrayList.add("i" + wallettransaction.id);
            }
            a(arrayList, 't', wallettransaction.tx_hash);
            a(arrayList, 'm', wallettransaction.messageHash);
            if (!wallettransaction.incoming) {
                a(arrayList, 'g', wallettransaction.gaslessMessageBodyHash);
                a(arrayList, 'n', wallettransaction.normalMessageBodyHash);
            }
        }
        return arrayList;
    }

    public final long A() {
        TL_wallet.WalletState walletState = this.e;
        if (!(walletState instanceof TL_wallet.TL_walletState)) {
            return 0L;
        }
        return ((TL_wallet.TL_walletState) walletState).balance;
    }

    public final r85 B() {
        r85 r85Var = this.o;
        if (r85Var == null) {
            r85 r85Var2 = new r85(this);
            this.o = r85Var2;
            return r85Var2;
        }
        return r85Var;
    }

    public final void C0(p85 p85Var) {
        if (p85Var != null) {
            ArrayList arrayList = this.K;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                v85 v85Var = (v85) obj;
                if (TextUtils.equals(v85Var.a, p85Var.a)) {
                    v85Var.c = p85Var.b;
                    boolean z = true;
                    v85Var.d = !p85Var.e;
                    byte[] bArr = p85Var.c;
                    if (bArr == null || bArr.length <= 0 || v85Var.f.f(bArr)) {
                        z = false;
                    }
                    v85Var.e = z;
                }
            }
        }
    }

    public final void D0(TL_wallet.WalletState walletState) {
        boolean z;
        b bVar;
        if (walletState != null) {
            if (walletState instanceof TL_wallet.TL_walletState) {
                TL_wallet.WalletState walletState2 = this.e;
                if (!(walletState2 instanceof TL_wallet.TL_walletState) || ((TL_wallet.TL_walletState) walletState2).balance != ((TL_wallet.TL_walletState) walletState).balance) {
                    z = true;
                    this.e = walletState;
                    Y();
                    W();
                    p0();
                    if (!z && (bVar = this.n) != null) {
                        bVar.h();
                        return;
                    }
                }
            }
            z = false;
            this.e = walletState;
            Y();
            W();
            p0();
            if (!z) {
            }
        }
    }

    public final byte[] E() {
        TL_wallet.WalletState walletState = this.e;
        if (!(walletState instanceof TL_wallet.TL_walletState)) {
            return null;
        }
        return ((TL_wallet.TL_walletState) walletState).public_key;
    }

    public final void E0(Runnable runnable) {
        if (P()) {
            runnable.run();
            return;
        }
        this.x.add(new WeakReference(runnable));
    }

    public final void F(boolean z, boolean z2, boolean z3, jmc jmcVar) {
        S("getSecretPhrase: whenReady...");
        E0(new nx2(this, jmcVar, z3, z, z2, (byte) 2));
    }

    public final b H() {
        b bVar = this.n;
        if (bVar == null) {
            b bVar2 = new b(this);
            this.n = bVar2;
            return bVar2;
        }
        return bVar;
    }

    public final boolean I() {
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
            if (wallettransaction.pending && !wallettransaction.incoming) {
                return true;
            }
        }
        return false;
    }

    public final boolean J() {
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
            if (wallettransaction.pending && (wallettransaction.peer instanceof TL_wallet.walletTransactionPeerStaking)) {
                return true;
            }
        }
        return false;
    }

    public final void K(boolean z, boolean z2, w85 w85Var, qmc qmcVar) {
        try {
            if (!WalletEngine2.isTgWalletSecretPhrase(w85Var)) {
                qmcVar.a("WRONG_CONTRACT");
                return;
            }
        } catch (Exception unused) {
        }
        try {
            byte[] secretPhraseToPublicKey = WalletEngine2.secretPhraseToPublicKey(w85Var);
            byte[] secretPhraseToAnchorPublicKey = WalletEngine2.secretPhraseToAnchorPublicKey(w85Var);
            w85 b = w85Var.b();
            S("import wallet: requesting proof challenge");
            v98.a(this.a, null, new wv0(this, b, qmcVar, secretPhraseToAnchorPublicKey, (byte) 3), null, null, new ix1(this, qmcVar, secretPhraseToPublicKey, b, (byte) 1), z, z2, new a64(new il4(b, (byte) 26), (z75) null));
        } catch (Exception unused2) {
            qmcVar.a("INVALID_PHRASE");
        }
    }

    public final void M() {
        b bVar = this.n;
        if (bVar != null) {
            bVar.h();
        }
        if (this.D >= 0) {
            return;
        }
        l0();
    }

    public final boolean O() {
        TL_update.TL_updateWalletGaslessInfo tL_updateWalletGaslessInfo = this.f;
        if (tL_updateWalletGaslessInfo != null && tL_updateWalletGaslessInfo.available && tL_updateWalletGaslessInfo.left > 0 && !TextUtils.isEmpty(tL_updateWalletGaslessInfo.relayer_address)) {
            return true;
        }
        return false;
    }

    public final boolean P() {
        if ((this.e instanceof TL_wallet.TL_walletState) && this.b != null && this.c != null) {
            return true;
        }
        return false;
    }

    public final boolean Q(TL_wallet.nftItem nftitem) {
        if (nftitem == null) {
            return false;
        }
        if (!TextUtils.isEmpty(this.z)) {
            return b(nftitem.address, this.z);
        }
        TL_stars.StarGift starGift = nftitem.gift;
        if (!(starGift instanceof TL_stars.TL_starGiftUnique) || !TextUtils.equals(((TL_stars.TL_starGiftUnique) starGift).slug, this.A)) {
            return false;
        }
        return true;
    }

    public final void R() {
        if (this.T == null) {
            this.S = new ArrayList();
            this.T = new HashMap();
            try {
                Context C = C();
                JSONArray jSONArray = new JSONArray(C.getSharedPreferences("gram_wallet_topups" + this.a, 0).getString("list", "[]"));
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    SerializedData serializedData = new SerializedData(Base64.decode(jSONObject.getString("gift"), 2));
                    TL_stars.StarGift TLdeserialize = TL_stars.StarGift.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                    serializedData.cleanup();
                    if (TLdeserialize != null) {
                        String string = jSONObject.getString("comment");
                        this.S.add(string);
                        this.T.put(string, TLdeserialize);
                    }
                }
            } catch (Exception e) {
                n("failed to load top-ups", e);
            }
        }
    }

    public final boolean U() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Wallet.c.U():boolean");
    }

    public final boolean V() {
        if (this.m && !doa.r.isEmpty()) {
            return true;
        }
        return false;
    }

    public final void W() {
        ov7.f(this.a).k(ov7.e4, this);
    }

    public final void X(JSONObject jSONObject) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String optString;
        boolean equals;
        JSONArray optJSONArray;
        String str6;
        String str7;
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletTransaction wallettransaction2;
        JSONArray jSONArray;
        int i;
        String str8;
        boolean z;
        ArrayList arrayList;
        String str9;
        HashMap hashMap;
        HashSet hashSet;
        c cVar;
        String k;
        int i2;
        TL_wallet.walletTransaction wallettransaction3;
        TL_wallet.nftItem nftitem;
        TL_wallet.walletTransaction wallettransaction4;
        String str10;
        ArrayList arrayList2;
        boolean z2;
        int i3;
        String str11;
        HashSet hashSet2;
        JSONObject optJSONObject;
        JSONObject jSONObject2 = jSONObject;
        w95 w95Var = this.t;
        if (w95Var != null && TextUtils.equals(w95Var.b, y())) {
            String optString2 = jSONObject2.optString("type");
            String str12 = "finality";
            String optString3 = jSONObject2.optString("finality");
            S("streaming " + optString2 + ", finality: " + optString3);
            if ("account_state_change".equals(optString2) && "finalized".equals(optString3) && (this.e instanceof TL_wallet.TL_walletState) && (optJSONObject = jSONObject2.optJSONObject("state")) != null) {
                try {
                    long parseLong = Long.parseLong(optJSONObject.getString("balance"));
                    if (parseLong >= 0 && ((TL_wallet.TL_walletState) this.e).balance != parseLong) {
                        S("streaming updates balance to " + parseLong);
                        this.k = System.currentTimeMillis();
                        this.l = true;
                        ((TL_wallet.TL_walletState) this.e).balance = parseLong;
                        Y();
                        W();
                        b bVar = this.n;
                        if (bVar != null) {
                            bVar.h();
                        }
                    }
                } catch (Exception unused) {
                    m("Invalid streaming balance");
                }
            }
            b bVar2 = this.n;
            if (bVar2 != null) {
                ArrayList arrayList3 = bVar2.b;
                HashMap hashMap2 = bVar2.g;
                HashSet hashSet3 = bVar2.d;
                HashMap hashMap3 = bVar2.e;
                c cVar2 = bVar2.n;
                ArrayList arrayList4 = cVar2.p;
                HashMap hashMap4 = bVar2.f;
                String optString4 = jSONObject2.optString("type");
                str = optString2;
                String str13 = "trace_external_hash_norm";
                str2 = "trace_invalidated";
                if ("trace_invalidated".equals(optString4)) {
                    String optString5 = jSONObject2.optString("trace_external_hash_norm");
                    if (!TextUtils.isEmpty(optString5)) {
                        ArrayList arrayList5 = new ArrayList(hashMap3.keySet());
                        int size = arrayList5.size();
                        int i4 = 0;
                        boolean z3 = false;
                        while (i4 < size) {
                            Object obj = arrayList5.get(i4);
                            i4++;
                            String str14 = (String) obj;
                            if (q0((String) hashMap3.get(str14), optString5)) {
                                hashMap3.remove(str14);
                                hashSet3.remove(str14);
                                TL_wallet.walletTransaction wallettransaction5 = (TL_wallet.walletTransaction) hashMap4.remove(str14);
                                int size2 = arrayList3.size() - 1;
                                while (size2 >= 0) {
                                    String str15 = optString5;
                                    if (arrayList3.get(size2) == wallettransaction5 || TextUtils.equals(((TL_wallet.walletTransaction) arrayList3.get(size2)).id, str14)) {
                                        arrayList3.remove(size2);
                                        z3 = true;
                                    }
                                    size2--;
                                    optString5 = str15;
                                }
                            }
                        }
                        if (z3) {
                            bVar2.l();
                            bVar2.j();
                        }
                    }
                } else if ("transactions".equals(optString4) && (((equals = "finalized".equals((optString = jSONObject2.optString("finality")))) || "confirmed".equals(optString)) && (optJSONArray = jSONObject2.optJSONArray("transactions")) != null)) {
                    ArrayList arrayList6 = new ArrayList();
                    str3 = "finalized";
                    String optString6 = jSONObject2.optString("trace_external_hash_norm");
                    str6 = "confirmed";
                    str7 = optString3;
                    int i5 = 0;
                    while (true) {
                        TL_wallet.walletTransaction wallettransaction6 = null;
                        if (i5 >= optJSONArray.length()) {
                            break;
                        }
                        JSONObject optJSONObject2 = optJSONArray.optJSONObject(i5);
                        if (optJSONObject2 != null && !TextUtils.isEmpty(optString6) && !hashMap2.containsKey(optString6)) {
                            TL_wallet.walletTransaction f = bVar2.f(optJSONObject2, jSONObject2);
                            i3 = i5;
                            if (f != null && !f.incoming) {
                                int size3 = arrayList4.size();
                                str11 = str13;
                                int i6 = 0;
                                while (i6 < size3) {
                                    Object obj2 = arrayList4.get(i6);
                                    int i7 = i6 + 1;
                                    int i8 = size3;
                                    TL_wallet.walletTransaction wallettransaction7 = (TL_wallet.walletTransaction) obj2;
                                    if (!wallettransaction7.incoming && (wallettransaction7.peer instanceof TL_wallet.walletTransactionPeerStaking)) {
                                        hashSet2 = hashSet3;
                                        if (!q0(wallettransaction7.gaslessMessageBodyHash, f.gaslessMessageBodyHash) && !q0(wallettransaction7.normalMessageBodyHash, f.normalMessageBodyHash)) {
                                            i6 = i7;
                                            size3 = i8;
                                            hashSet3 = hashSet2;
                                        } else {
                                            wallettransaction6 = wallettransaction7;
                                            break;
                                        }
                                    } else {
                                        i6 = i7;
                                        size3 = i8;
                                    }
                                }
                            } else {
                                str11 = str13;
                            }
                            hashSet2 = hashSet3;
                            TL_wallet.walletTransaction wallettransaction8 = wallettransaction6;
                            if (wallettransaction8 != null) {
                                hashMap2.put(optString6, wallettransaction8);
                            }
                        } else {
                            i3 = i5;
                            str11 = str13;
                            hashSet2 = hashSet3;
                        }
                        i5 = i3 + 1;
                        str13 = str11;
                        hashSet3 = hashSet2;
                    }
                    String str16 = str13;
                    HashSet hashSet4 = hashSet3;
                    if (TextUtils.isEmpty(optString6)) {
                        wallettransaction = null;
                    } else {
                        wallettransaction = (TL_wallet.walletTransaction) hashMap2.get(optString6);
                    }
                    TL_wallet.walletTransaction wallettransaction9 = null;
                    int i9 = 0;
                    boolean z4 = false;
                    while (i9 < optJSONArray.length()) {
                        JSONObject optJSONObject3 = optJSONArray.optJSONObject(i9);
                        if (optJSONObject3 != null && !optJSONObject3.optBoolean("emulated")) {
                            jSONArray = optJSONArray;
                            if (!"pending".equals(optJSONObject3.optString(str12)) && (k = b.k(optJSONObject3)) != null) {
                                TL_wallet.walletTransaction f2 = bVar2.f(optJSONObject3, jSONObject2);
                                if (f2 == null) {
                                    arrayList6.add(k);
                                } else if (wallettransaction != null && f2.incoming) {
                                    if (!hashMap4.containsKey(k)) {
                                        hashMap4.put(k, wallettransaction);
                                    }
                                } else {
                                    if (f2.incoming) {
                                        wallettransaction2 = wallettransaction;
                                        i = i9;
                                        str8 = str12;
                                        z = z4;
                                        wallettransaction3 = null;
                                        i2 = 0;
                                    } else {
                                        ArrayList arrayList7 = new ArrayList(arrayList4);
                                        wallettransaction2 = wallettransaction;
                                        int size4 = arrayList7.size();
                                        i = i9;
                                        int i10 = 0;
                                        while (i10 < size4) {
                                            Object obj3 = arrayList7.get(i10);
                                            int i11 = i10 + 1;
                                            int i12 = size4;
                                            wallettransaction3 = (TL_wallet.walletTransaction) obj3;
                                            str8 = str12;
                                            boolean q0 = q0(wallettransaction3.gaslessMessageBodyHash, f2.gaslessMessageBodyHash);
                                            z = z4;
                                            boolean q02 = q0(wallettransaction3.normalMessageBodyHash, f2.normalMessageBodyHash);
                                            if (!wallettransaction3.incoming && (q0 || q02)) {
                                                f2.gasless = q0;
                                                if (f2.nft == null && (nftitem = wallettransaction3.nft) != null) {
                                                    TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction3.peer;
                                                    if (!(walletTransactionPeer instanceof TL_wallet.walletTransactionPeerStaking)) {
                                                        f2.nft = nftitem;
                                                        f2.peer = walletTransactionPeer;
                                                        f2.amount = wallettransaction3.amount;
                                                        f2.comment = wallettransaction3.comment;
                                                    }
                                                }
                                                if (!wallettransaction3.pending && !wallettransaction3.failed && !TextUtils.isEmpty(wallettransaction3.id)) {
                                                    wallettransaction3.gasless = f2.gasless;
                                                } else {
                                                    cVar2.c(wallettransaction3, f2);
                                                }
                                                i2 = 0;
                                                wallettransaction3.pending = false;
                                                wallettransaction3.failed = false;
                                                wallettransaction3.phase = f2.phase;
                                                arrayList4.remove(wallettransaction3);
                                                a95 a95Var = (a95) cVar2.u.remove(wallettransaction3);
                                                if (a95Var != null) {
                                                    a95Var.c();
                                                }
                                            } else {
                                                i10 = i11;
                                                size4 = i12;
                                                str12 = str8;
                                                z4 = z;
                                            }
                                        }
                                        str8 = str12;
                                        z = z4;
                                        i2 = 0;
                                        wallettransaction3 = null;
                                    }
                                    if (wallettransaction3 != null) {
                                        wallettransaction9 = wallettransaction3;
                                    }
                                    TL_wallet.walletTransaction wallettransaction10 = (TL_wallet.walletTransaction) hashMap4.get(k);
                                    if ((wallettransaction10 == null || (!bVar2.b(wallettransaction10) && (wallettransaction10 = b.d(wallettransaction10.id, arrayList3)) == null)) && (wallettransaction10 = b.d(k, arrayList3)) == null) {
                                        int size5 = arrayList3.size();
                                        int i13 = i2;
                                        while (true) {
                                            if (i13 < size5) {
                                                Object obj4 = arrayList3.get(i13);
                                                i13++;
                                                TL_wallet.walletTransaction wallettransaction11 = (TL_wallet.walletTransaction) obj4;
                                                if (A0(wallettransaction11, f2)) {
                                                    wallettransaction10 = wallettransaction11;
                                                    break;
                                                }
                                            } else {
                                                wallettransaction10 = null;
                                                break;
                                            }
                                        }
                                    }
                                    if (wallettransaction10 != null) {
                                        hashMap4.put(k, wallettransaction10);
                                        if (wallettransaction3 != null) {
                                            wallettransaction10.gasless = f2.gasless;
                                            wallettransaction10.gaslessMessageBodyHash = f2.gaslessMessageBodyHash;
                                            wallettransaction10.normalMessageBodyHash = f2.normalMessageBodyHash;
                                            TL_wallet.nftItem nftitem2 = f2.nft;
                                            if (nftitem2 != null) {
                                                wallettransaction10.nft = nftitem2;
                                                wallettransaction10.peer = f2.peer;
                                                arrayList2 = arrayList3;
                                                wallettransaction10.amount = f2.amount;
                                                wallettransaction10.comment = f2.comment;
                                            } else {
                                                arrayList2 = arrayList3;
                                            }
                                            z2 = true;
                                        } else {
                                            arrayList2 = arrayList3;
                                            z2 = z;
                                        }
                                        if (equals) {
                                            hashMap3.remove(k);
                                        }
                                        z = z2;
                                        arrayList = arrayList2;
                                        hashMap = hashMap3;
                                        cVar = cVar2;
                                        str9 = str16;
                                        hashSet = hashSet4;
                                        i9 = i + 1;
                                        cVar2 = cVar;
                                        hashSet4 = hashSet;
                                        hashMap3 = hashMap;
                                        str16 = str9;
                                        arrayList3 = arrayList;
                                        optJSONArray = jSONArray;
                                        wallettransaction = wallettransaction2;
                                        str12 = str8;
                                        z4 = z;
                                        jSONObject2 = jSONObject;
                                    } else {
                                        ArrayList arrayList8 = arrayList3;
                                        if (wallettransaction3 == null) {
                                            int size6 = arrayList4.size();
                                            int i14 = i2;
                                            while (i14 < size6) {
                                                Object obj5 = arrayList4.get(i14);
                                                i14++;
                                                TL_wallet.walletTransaction wallettransaction12 = (TL_wallet.walletTransaction) obj5;
                                                TL_wallet.walletTransaction wallettransaction13 = wallettransaction3;
                                                if (wallettransaction12.incoming != f2.incoming || ((TextUtils.isEmpty(wallettransaction12.id) || !TextUtils.equals(wallettransaction12.id, f2.id)) && !q0(wallettransaction12.tx_hash, f2.tx_hash) && !q0(wallettransaction12.messageHash, f2.messageHash))) {
                                                    wallettransaction3 = wallettransaction13;
                                                } else {
                                                    hashSet = hashSet4;
                                                    hashSet.remove(k);
                                                    hashMap3.remove(k);
                                                    arrayList = arrayList8;
                                                    hashMap = hashMap3;
                                                    cVar = cVar2;
                                                    str9 = str16;
                                                    break;
                                                }
                                            }
                                        }
                                        TL_wallet.walletTransaction wallettransaction14 = wallettransaction3;
                                        hashSet = hashSet4;
                                        if (wallettransaction14 != null) {
                                            wallettransaction4 = wallettransaction14;
                                        } else {
                                            wallettransaction4 = f2;
                                        }
                                        bVar2.g(wallettransaction4);
                                        hashMap4.put(k, wallettransaction4);
                                        hashSet.add(k);
                                        if (equals) {
                                            hashMap3.remove(k);
                                            str9 = str16;
                                        } else {
                                            str9 = str16;
                                            hashMap3.put(k, jSONObject2.optString(str9));
                                        }
                                        StringBuilder m = o40.m("stream inserted ", k);
                                        String str17 = wallettransaction4.id;
                                        if (str17 != null && !TextUtils.equals(str17, k)) {
                                            str10 = " as " + wallettransaction4.id;
                                        } else {
                                            str10 = "";
                                        }
                                        m.append(str10);
                                        S(m.toString());
                                        TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction4.peer;
                                        if (!(walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerAddress)) {
                                            arrayList = arrayList8;
                                            hashMap = hashMap3;
                                            cVar = cVar2;
                                        } else {
                                            arrayList = arrayList8;
                                            String str18 = walletTransactionPeer2.address;
                                            String str19 = walletTransactionPeer2.domain;
                                            hashMap = hashMap3;
                                            cVar = cVar2;
                                            cVar.m0(new wv0((Object) bVar2, wallettransaction4.id, (Object) str18, (Object) str19, (byte) 7), str18);
                                        }
                                        if (wallettransaction14 == null && x0(wallettransaction4)) {
                                            t75 t75Var = cVar.J;
                                            bm.r(t75Var);
                                            bm.g3(t75Var, 300L);
                                        }
                                        z = true;
                                        i9 = i + 1;
                                        cVar2 = cVar;
                                        hashSet4 = hashSet;
                                        hashMap3 = hashMap;
                                        str16 = str9;
                                        arrayList3 = arrayList;
                                        optJSONArray = jSONArray;
                                        wallettransaction = wallettransaction2;
                                        str12 = str8;
                                        z4 = z;
                                        jSONObject2 = jSONObject;
                                    }
                                }
                            }
                            wallettransaction2 = wallettransaction;
                        } else {
                            wallettransaction2 = wallettransaction;
                            jSONArray = optJSONArray;
                        }
                        i = i9;
                        str8 = str12;
                        z = z4;
                        arrayList = arrayList3;
                        hashMap = hashMap3;
                        cVar = cVar2;
                        str9 = str16;
                        hashSet = hashSet4;
                        i9 = i + 1;
                        cVar2 = cVar;
                        hashSet4 = hashSet;
                        hashMap3 = hashMap;
                        str16 = str9;
                        arrayList3 = arrayList;
                        optJSONArray = jSONArray;
                        wallettransaction = wallettransaction2;
                        str12 = str8;
                        z4 = z;
                        jSONObject2 = jSONObject;
                    }
                    boolean z5 = z4;
                    if (wallettransaction9 != null) {
                        int size7 = arrayList6.size();
                        int i15 = 0;
                        while (i15 < size7) {
                            Object obj6 = arrayList6.get(i15);
                            i15++;
                            String str20 = (String) obj6;
                            if (!hashMap4.containsKey(str20)) {
                                hashMap4.put(str20, wallettransaction9);
                            }
                        }
                    }
                    if (z5) {
                        bVar2.l();
                        bVar2.j();
                    }
                    str4 = str6;
                    str5 = str7;
                }
                str6 = "confirmed";
                str7 = optString3;
                str3 = "finalized";
                str4 = str6;
                str5 = str7;
            } else {
                str = optString2;
                str2 = "trace_invalidated";
                str3 = "finalized";
                str4 = "confirmed";
                str5 = optString3;
            }
            if (!str4.equals(str5) && !str3.equals(str5)) {
                if (!str2.equals(str)) {
                    return;
                }
            }
            t75 t75Var2 = this.I;
            bm.r(t75Var2);
            bm.g3(t75Var2, 250L);
        }
    }

    public final void Y() {
        byte[] bArr;
        String str;
        TL_wallet.WalletState walletState = this.e;
        if (walletState instanceof TL_wallet.TL_walletState) {
            TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
            str = tL_walletState.address;
            bArr = tL_walletState.public_key;
        } else {
            bArr = null;
            str = null;
        }
        n95 n95Var = this.c;
        if (n95Var != null && !TextUtils.equals(n95Var.c, str)) {
            if (str == null) {
                S("received empty state, leaving wallet storage of " + this.c.c);
            } else {
                StringBuilder p = zs8.p("received new state of ", str, ", leaving wallet storage of ");
                p.append(this.c.c);
                S(p.toString());
            }
            this.c = null;
        }
        if (!TextUtils.isEmpty(str) && this.c == null) {
            S("setting up wallet storage of " + str);
            this.c = new n95(this.a, org.telegram.messenger.a.b, str);
            S("storage public keys = " + this.c.n().length);
        }
        r85 r85Var = this.o;
        if (r85Var != null && !TextUtils.equals(r85Var.e, str)) {
            r85Var.e = str;
            r85Var.b();
        }
        if (this.b != null && !TextUtils.equals(this.d, str)) {
            this.b.close();
            this.b = null;
            this.d = null;
        }
        if (!TextUtils.isEmpty(str) && bArr != null && (this.b == null || !TextUtils.equals(this.d, str))) {
            if (this.b != null) {
                S("closing wallet-engine of " + this.d);
                this.b.close();
                this.b = null;
            }
            S("creating wallet-engine for " + str);
            try {
                int i = this.a;
                this.d = str;
                this.b = new WalletEngine2(i, str, bArr);
            } catch (Exception e) {
                n("failed to create engine!", e);
                this.d = null;
            }
        }
        int i2 = 0;
        if ((this.e instanceof TL_wallet.TL_walletState) && this.b != null) {
            ArrayList arrayList = this.x;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                Runnable runnable = (Runnable) ((WeakReference) obj).get();
                if (runnable != null) {
                    bm.f3(runnable);
                }
            }
            this.x.clear();
        }
        if ((this.e instanceof TL_wallet.TL_walletState) && this.b != null && this.f != null) {
            ArrayList arrayList2 = this.y;
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                Runnable runnable2 = (Runnable) ((WeakReference) obj2).get();
                if (runnable2 != null) {
                    bm.f3(runnable2);
                }
            }
            this.y.clear();
        }
        if (!TextUtils.equals(this.M, str)) {
            j0();
        }
        d0();
    }

    public final void Z(TL_update.TL_updateSentWalletTransaction tL_updateSentWalletTransaction) {
        String str = tL_updateSentWalletTransaction.msg_hash;
        if (!TextUtils.isEmpty(str) && y0(str) != null) {
            ArrayList arrayList = this.p;
            ArrayList arrayList2 = new ArrayList(arrayList);
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = wallettransaction.messageHash;
                String str3 = tL_updateSentWalletTransaction.msg_hash;
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && q0(str2, str3)) {
                    d(wallettransaction, tL_updateSentWalletTransaction);
                    return;
                }
            }
            TL_wallet.walletTransaction wallettransaction2 = tL_updateSentWalletTransaction.transaction;
            if (wallettransaction2 != null) {
                wallettransaction2.messageHash = tL_updateSentWalletTransaction.msg_hash;
                wallettransaction2.gasless = tL_updateSentWalletTransaction.gasless;
                wallettransaction2.pending = false;
                arrayList.add(0, wallettransaction2);
                H().l();
                H().j();
            }
        }
    }

    public final void a0(TL_update.TL_updateWalletGaslessInfo tL_updateWalletGaslessInfo) {
        this.f = tL_updateWalletGaslessInfo;
        Y();
        W();
    }

    public final void b0(TL_update.TL_updateWalletState tL_updateWalletState) {
        D0(tL_updateWalletState.state);
    }

    public final void c(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        boolean z;
        r85 r85Var;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        boolean z2 = false;
        if ((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerStaking) && !(wallettransaction2.peer instanceof TL_wallet.walletTransactionPeerStaking)) {
            z = true;
        } else {
            z = false;
        }
        wallettransaction.id = wallettransaction2.id;
        wallettransaction.incoming = wallettransaction2.incoming;
        wallettransaction.gasless = wallettransaction2.gasless;
        wallettransaction.failed = wallettransaction2.failed;
        wallettransaction.key_change = wallettransaction2.key_change;
        wallettransaction.comment_encrypted = wallettransaction2.comment_encrypted;
        wallettransaction.comment_encrypted_preparing = false;
        if (!z) {
            wallettransaction.amount = wallettransaction2.amount;
        }
        wallettransaction.fee = wallettransaction2.fee;
        wallettransaction.date = wallettransaction2.date;
        if ((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift) && !(wallettransaction2.peer instanceof TL_wallet.walletTransactionPeerOnchainGift)) {
            z2 = true;
        }
        if (!z) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer2 = wallettransaction2.peer;
            if (walletTransactionPeer2 != null && walletTransactionPeer != null && b(walletTransactionPeer.address, walletTransactionPeer2.address)) {
                if (TextUtils.isEmpty(walletTransactionPeer2.domain) || "null".equals(walletTransactionPeer2.domain)) {
                    walletTransactionPeer2.domain = walletTransactionPeer.domain;
                }
                if ((walletTransactionPeer2 instanceof TL_wallet.walletTransactionPeerAddress) && (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerUser)) {
                    walletTransactionPeer.domain = walletTransactionPeer2.domain;
                    wallettransaction.peer = walletTransactionPeer;
                }
            }
            walletTransactionPeer = walletTransactionPeer2;
            wallettransaction.peer = walletTransactionPeer;
        }
        wallettransaction.comment = wallettransaction2.comment;
        wallettransaction.tx_hash = wallettransaction2.tx_hash;
        TL_wallet.nftItem nftitem = wallettransaction2.nft;
        if (nftitem != null) {
            wallettransaction.nft = nftitem;
        } else if (z2) {
            wallettransaction.nft = null;
        }
        ArrayList arrayList = this.p;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) arrayList.get(size);
            if (wallettransaction3 != wallettransaction && !wallettransaction3.pending && !TextUtils.isEmpty(wallettransaction2.id) && TextUtils.equals(wallettransaction3.id, wallettransaction2.id)) {
                arrayList.remove(size);
            }
        }
        g(wallettransaction, !wallettransaction2.failed, wallettransaction2.tx_hash);
        if (wallettransaction.nft != null && (r85Var = this.o) != null) {
            r85Var.h(wallettransaction);
            this.o.d();
        }
    }

    public final void c0() {
        v0();
        this.p.clear();
        ArrayList arrayList = this.s;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            w85 w85Var = ((a) obj).b;
            if (w85Var != null) {
                w85Var.close();
            }
        }
        arrayList.clear();
        b bVar = this.n;
        if (bVar != null) {
            bVar.a();
            bVar.b.clear();
            bVar.d.clear();
            bVar.e.clear();
            bVar.f.clear();
            bVar.h = "";
            bVar.i = false;
            bVar.l();
            this.n.l();
            this.n.j();
        }
        d0();
        this.f = null;
        k0();
    }

    public final void d(TL_wallet.walletTransaction wallettransaction, TL_update.TL_updateSentWalletTransaction tL_updateSentWalletTransaction) {
        wallettransaction.messageHash = tL_updateSentWalletTransaction.msg_hash;
        wallettransaction.gasless = tL_updateSentWalletTransaction.gasless;
        TL_wallet.walletTransaction wallettransaction2 = tL_updateSentWalletTransaction.transaction;
        if (wallettransaction2 != null) {
            c(wallettransaction, wallettransaction2);
        } else {
            d0();
        }
    }

    public final void d0() {
        boolean z;
        boolean z2;
        if (!TextUtils.equals(this.v, y())) {
            v0();
            this.v = y();
        }
        if (P() && !TextUtils.isEmpty(y())) {
            HashMap hashMap = this.u;
            ArrayList arrayList = new ArrayList(hashMap.keySet());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (!wallettransaction.pending || !TextUtils.equals(((a95) hashMap.get(wallettransaction)).b, wallettransaction.messageHash)) {
                    ((a95) hashMap.remove(wallettransaction)).c();
                }
            }
            ArrayList arrayList2 = this.p;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj2;
                if (wallettransaction2.pending && !TextUtils.isEmpty(wallettransaction2.messageHash) && !hashMap.containsKey(wallettransaction2)) {
                    String str = wallettransaction2.messageHash;
                    String y = y();
                    a95 a95Var = new a95(this.a, str, y, new v75(this, wallettransaction2), new v75(this, wallettransaction2));
                    hashMap.put(wallettransaction2, a95Var);
                    if (!a95Var.f && !TextUtils.isEmpty(str)) {
                        a95Var.f = true;
                        a95Var.h = 0;
                        a95Var.b();
                        if (!TextUtils.isEmpty(y)) {
                            bm.g3(a95Var.m, 8000L);
                        }
                    }
                }
            }
        } else {
            v0();
        }
        if (P() && !TextUtils.isEmpty(y()) && !this.H.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        w95 w95Var = this.t;
        if (w95Var != null && w95Var.d) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 != z || (z2 && w95Var != null && !TextUtils.equals(w95Var.b, y()))) {
            w95 w95Var2 = this.t;
            if (z) {
                if (w95Var2 != null && !TextUtils.equals(w95Var2.b, y())) {
                    this.t.h();
                    this.t = null;
                }
                w95 w95Var3 = this.t;
                if (w95Var3 == null) {
                    w95Var3 = new w95(this.a, y(), this);
                    this.t = w95Var3;
                }
                boolean z3 = w95Var3.d;
                if (!z3) {
                    String str2 = w95Var3.b;
                    if (!z3 && !TextUtils.isEmpty(str2)) {
                        w95Var3.d("starting; address=" + str2);
                        w95Var3.d = true;
                        w95Var3.j = 0;
                        w95Var3.e();
                        return;
                    }
                    w95Var3.d("start ignored: running=" + w95Var3.d + ", emptyAddress=" + TextUtils.isEmpty(str2));
                    return;
                }
                return;
            }
            if (w95Var2 != null) {
                w95Var2.h();
            }
            bm.r(this.I);
        }
    }

    public final boolean e() {
        TL_wallet.WalletState walletState = this.e;
        if (!(walletState instanceof TL_wallet.TL_walletState)) {
            return false;
        }
        TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
        if (!tL_walletState.backup_enabled) {
            n95 n95Var = this.c;
            if (n95Var == null || !n95Var.f(tL_walletState.public_key)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean f() {
        n95 n95Var;
        TL_wallet.WalletState walletState = this.e;
        if (!(walletState instanceof TL_wallet.TL_walletState)) {
            return false;
        }
        TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
        if (tL_walletState.backup_enabled || ((n95Var = this.c) != null && n95Var.f(tL_walletState.public_key))) {
            return false;
        }
        return true;
    }

    public final TL_wallet.nftItem f0(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return null;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
        ArrayList arrayList = B().b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj;
            if ((nftitem.gift instanceof TL_stars.TL_starGiftUnique) && b(nftitem.address, tL_starGiftUnique.gift_address)) {
                return nftitem;
            }
        }
        TL_wallet.nftItem nftitem2 = new TL_wallet.nftItem();
        String str = tL_starGiftUnique.gift_address;
        if (str == null) {
            str = "";
        }
        nftitem2.address = str;
        nftitem2.owner_address = "";
        nftitem2.index = "";
        nftitem2.name = tL_starGiftUnique.title + " #" + tL_starGiftUnique.num;
        nftitem2.gift = tL_starGiftUnique;
        return nftitem2;
    }

    public final void g(TL_wallet.walletTransaction wallettransaction, boolean z, String str) {
        a aVar;
        if (!wallettransaction.pending) {
            return;
        }
        b H = H();
        wallettransaction.failed = !z;
        int i = 0;
        wallettransaction.pending = false;
        if (!TextUtils.isEmpty(str)) {
            wallettransaction.tx_hash = str;
        }
        if (wallettransaction.key_change) {
            ArrayList arrayList = this.s;
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    aVar = (a) obj;
                    if (TextUtils.equals(aVar.a, wallettransaction.messageHash)) {
                        break;
                    }
                } else {
                    aVar = null;
                    break;
                }
            }
            if (aVar != null) {
                if (z) {
                    aVar.a();
                } else {
                    w85 w85Var = aVar.b;
                    if (w85Var != null) {
                        w85Var.close();
                    }
                }
                arrayList.remove(aVar);
            }
        }
        qmc qmcVar = (qmc) this.q.remove(wallettransaction);
        if (qmcVar != null) {
            qmcVar.a(Boolean.valueOf(z));
        }
        S("completed pending transaction: msg_hash=" + wallettransaction.messageHash + ", body_hash=" + wallettransaction.gaslessMessageBodyHash + ", transaction_id=" + wallettransaction.id + ", tx_hash=" + wallettransaction.tx_hash + ", success=" + z);
        H.l();
        H.j();
        d0();
    }

    public final void h0(w85 w85Var, boolean z, jmc jmcVar) {
        w85 b = w85Var.b();
        S("requesting proof challenge");
        ConnectionsManager.getInstance(this.a).sendRequestTyped(new TL_wallet.getProofChallenge(), new tc((byte) 0), new h85(this, b, jmcVar, z, (byte) 0));
    }

    public final Runnable j(TL_stars.starGiftDepositPayload stargiftdepositpayload, jmc jmcVar) {
        try {
            boolean[] zArr = new boolean[1];
            E0(new b85(this, zArr, jmcVar, i(stargiftdepositpayload), (byte) 1));
            return new wn1(zArr, (byte) 4);
        } catch (Exception e) {
            n("emulateDepositNFT: invalid payload", e);
            bm.f3(new a85(jmcVar, e, (byte) 1));
            return new vc((byte) 10);
        }
    }

    public final void j0() {
        int i;
        this.M = y();
        ArrayList o = n95.o(org.telegram.messenger.a.b, wkc.h(this.a).e());
        o.remove(this.M);
        HashMap hashMap = new HashMap();
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            v85 v85Var = (v85) obj;
            hashMap.put(v85Var.a, v85Var);
        }
        this.K.clear();
        int size2 = o.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = o.get(i3);
            i3++;
            String str = (String) obj2;
            v85 v85Var2 = (v85) hashMap.get(str);
            if (v85Var2 == null) {
                v85Var2 = new v85(new n95(this.a, org.telegram.messenger.a.b, str));
            }
            n95 n95Var = v85Var2.f;
            synchronized (n95.g) {
                try {
                    i = n95Var.s().a;
                } catch (Exception e) {
                    n95Var.m(e);
                    i = 0;
                }
            }
            v85Var2.b = i;
            this.K.add(v85Var2);
            z(str, null);
            C0((p85) this.R.get(str));
        }
        Collections.sort(this.K, new v23((byte) 24));
    }

    public final Runnable k(u85 u85Var, jmc jmcVar) {
        try {
            boolean[] zArr = new boolean[1];
            E0(new b85(this, zArr, jmcVar, g0(u85Var), (byte) 0));
            return new wn1(zArr, (byte) 3);
        } catch (Exception e) {
            n("emulatePreparedMessage: invalid message", e);
            bm.f3(new a85(jmcVar, e, (byte) 0));
            return new vc((byte) 10);
        }
    }

    public final void k0() {
        S("requesting gasless info");
        this.E = ConnectionsManager.getInstance(this.a).sendRequestTyped(new TL_wallet.getGaslessInfo(), new tc((byte) 0), new u75(this, (byte) 2));
    }

    public final il4 l(String str, long j, String str2, byte[] bArr, jmc jmcVar) {
        m85 m85Var = new m85(this, str, j, str2, bArr, jmcVar);
        E0(m85Var);
        return new il4(m85Var, (byte) 25);
    }

    public final void l0() {
        S("requesting state");
        this.D = ConnectionsManager.getInstance(this.a).sendRequestTyped(new TL_wallet.getState(), new tc((byte) 0), new u75(this, (byte) 1));
    }

    public final void m0(jmc jmcVar, String str) {
        if (str == null) {
            jmcVar.a(null, null);
            return;
        }
        HashMap hashMap = this.Q;
        if (hashMap.containsKey(str)) {
            jmcVar.a((TL_wallet.walletUserAddress) hashMap.get(str), null);
            return;
        }
        TL_wallet.getUserAddresses getuseraddresses = new TL_wallet.getUserAddresses();
        getuseraddresses.addresses.add(str);
        ConnectionsManager.getInstance(this.a).sendRequestTyped(getuseraddresses, new tc((byte) 0), new p(this, str, jmcVar, (byte) 12));
    }

    public final void n0(TLRPC.User user, jmc jmcVar) {
        if (user == null) {
            jmcVar.a(null, null);
            return;
        }
        Long valueOf = Long.valueOf(user.id);
        HashMap hashMap = this.P;
        if (hashMap.containsKey(valueOf)) {
            jmcVar.a((TL_wallet.walletUserAddress) hashMap.get(Long.valueOf(user.id)), null);
            return;
        }
        TL_wallet.getUserAddresses getuseraddresses = new TL_wallet.getUserAddresses();
        getuseraddresses.force = true;
        ArrayList<TLRPC.InputUser> arrayList = getuseraddresses.id;
        int i = this.a;
        arrayList.add(ij7.s1(i).q1(user));
        ConnectionsManager.getInstance(i).sendRequestTyped(getuseraddresses, new tc((byte) 0), new p(this, jmcVar, user, (byte) 13));
    }

    public final void o0(qmc qmcVar, String str) {
        JSONObject jSONObject;
        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
        performapirequest.post = true;
        performapirequest.endpoint = "/api/v2/runGetMethod";
        JSONArray jSONArray = new JSONArray();
        boolean z = zw0.R0;
        try {
            jSONObject = new JSONObject();
            jSONObject.put("address", str);
            jSONObject.put("method", "get_public_key");
            jSONObject.put("stack", jSONArray);
        } catch (Exception unused) {
            jSONObject = null;
        }
        performapirequest.payload = jSONObject.toString();
        int i = this.a;
        ConnectionsManager.getInstance(i).sendRequestTyped(performapirequest, new tc((byte) 0), new xg2(this, str, qmcVar), ij7.s1(i).u3, 0);
    }

    public final void p0() {
        ArrayList arrayList = this.w;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((Runnable) obj).run();
        }
    }

    public final CharSequence q(long j, boolean z) {
        RoundingMode roundingMode;
        BigDecimal scale;
        int i;
        char charAt;
        String p;
        String g = this.h.g();
        TL_wallet.currencyRate j2 = this.h.j();
        String str = "";
        if (j2 != null) {
            String str2 = j2.symbol;
            String str3 = j2.thousandsSeparator;
            String str4 = j2.decimalSeparator;
            boolean z2 = j2.symbolLeft;
            boolean z3 = j2.spaceBetween;
            boolean z4 = j2.dropZeros;
            int i2 = j2.exp;
            double d = j2.rate;
            if (d > 0.0d && !Double.isNaN(d) && !Double.isInfinite(d)) {
                double d2 = d * ij7.s1(this.a).n4.k.i;
                int min = Math.min(i2, 20);
                boolean z5 = false;
                int max = Math.max(0, min);
                BigDecimal movePointLeft = BigDecimal.valueOf(j).multiply(BigDecimal.valueOf(d2)).movePointLeft(9);
                if (z && movePointLeft.signum() != 0) {
                    roundingMode = RoundingMode.HALF_UP;
                    BigDecimal round = movePointLeft.round(new MathContext(3, roundingMode));
                    if (round.signum() == 0) {
                        scale = new BigDecimal(BigInteger.ZERO, 0);
                    } else {
                        scale = round.stripTrailingZeros();
                    }
                    i = Math.max(max, Math.min(20, Math.max(0, scale.scale())));
                } else {
                    roundingMode = RoundingMode.HALF_UP;
                    scale = movePointLeft.setScale(max, roundingMode);
                    i = max;
                }
                DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                boolean isEmpty = TextUtils.isEmpty(str3);
                boolean z6 = !isEmpty;
                if (!isEmpty) {
                    decimalFormatSymbols.setGroupingSeparator(str3.charAt(0));
                }
                if (TextUtils.isEmpty(str4)) {
                    charAt = '.';
                } else {
                    charAt = str4.charAt(0);
                }
                decimalFormatSymbols.setDecimalSeparator(charAt);
                DecimalFormat decimalFormat = new DecimalFormat("#,##0", decimalFormatSymbols);
                decimalFormat.setGroupingUsed(z6);
                if (z4) {
                    max = 0;
                }
                decimalFormat.setMinimumFractionDigits(max);
                decimalFormat.setMaximumFractionDigits(i);
                decimalFormat.setRoundingMode(roundingMode);
                if (scale.signum() < 0) {
                    z5 = true;
                }
                String format = decimalFormat.format(scale.abs());
                if (!TextUtils.isEmpty(str2)) {
                    g = str2;
                }
                if (z3) {
                    str = " ";
                }
                if (z2) {
                    p = go4.p(g, str, format);
                } else {
                    p = go4.p(format, str, g);
                }
                if (z5) {
                    p = "-".concat(p);
                }
                int indexOf = p.indexOf(8387);
                if (indexOf >= 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(p);
                    spannableStringBuilder.setSpan(new whc(bm.q1("fonts/gram.ttf")), indexOf, indexOf + 1, 33);
                    return spannableStringBuilder;
                }
                return p;
            }
        }
        return "";
    }

    public final void r0(TLRPC.User user, String str, long j, String str2, byte[] bArr, TL_wallet.nftItem nftitem, String str3, qmc qmcVar, qmc qmcVar2) {
        s0(user, str, j, str2, bArr, nftitem, str3, qmcVar, qmcVar2, null, null, null);
    }

    public final void s0(TLRPC.User user, String str, long j, String str2, byte[] bArr, TL_wallet.nftItem nftitem, String str3, qmc qmcVar, qmc qmcVar2, bb5 bb5Var, bb5 bb5Var2, u85 u85Var) {
        String y = y();
        S("send to " + str + ", amount " + j + ", when ready...");
        E0(new w75(this, str, qmcVar, nftitem, y, str2, bArr, j, u85Var, bb5Var, user, str3, qmcVar2, bb5Var2, (byte) 0));
    }

    public final void t0(u85 u85Var, qmc qmcVar, qmc qmcVar2, Runnable runnable) {
        String message;
        bb5 g0;
        try {
            bb5 g02 = g0(u85Var);
            String str = ((ab5) g02.b.get(0)).a;
            u85 u85Var2 = u85Var.f;
            if (u85Var2 != null) {
                try {
                    g0 = g0(u85Var2);
                } catch (Exception e) {
                    n("sendPreparedMessage: invalid gasless message, sending the normal one", e);
                }
                s0(null, str, u85Var.b, null, null, null, null, qmcVar, new rd(this, qmcVar2, runnable, (byte) 20), g02, g0, u85Var);
            }
            g0 = null;
            s0(null, str, u85Var.b, null, null, null, null, qmcVar, new rd(this, qmcVar2, runnable, (byte) 20), g02, g0, u85Var);
        } catch (Exception e2) {
            n("sendPreparedMessage: invalid message", e2);
            if (e2.getMessage() == null) {
                message = "NULL_ERROR";
            } else {
                message = e2.getMessage();
            }
            qmcVar.a(message);
        }
    }

    public final void v0() {
        HashMap hashMap = this.u;
        for (a95 a95Var : hashMap.values()) {
            a95Var.c();
        }
        hashMap.clear();
    }

    public final void w0(ArrayList arrayList) {
        TL_stars.StarGift starGift;
        if (!arrayList.isEmpty()) {
            R();
            if (!this.T.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) arrayList.get(i);
                    if (wallettransaction != null && !wallettransaction.incoming && !TextUtils.isEmpty(wallettransaction.comment) && (wallettransaction.peer instanceof TL_wallet.walletTransactionPeerAddress) && (starGift = (TL_stars.StarGift) this.T.get(wallettransaction.comment)) != null) {
                        TL_wallet.walletTransactionPeerOnchainGift wallettransactionpeeronchaingift = new TL_wallet.walletTransactionPeerOnchainGift();
                        wallettransactionpeeronchaingift.action = new TL_wallet.walletOnchainGiftActionBuy();
                        wallettransaction.peer = wallettransactionpeeronchaingift;
                        wallettransaction.nft = f0(starGift);
                        wallettransaction.amount = -Math.abs(wallettransaction.amount);
                    }
                }
            }
        }
    }

    public final String y() {
        TL_wallet.WalletState walletState = this.e;
        if (!(walletState instanceof TL_wallet.TL_walletState)) {
            return null;
        }
        return ((TL_wallet.TL_walletState) walletState).address;
    }

    public final p85 z(final String str, tv0 tv0Var) {
        HashMap hashMap = this.R;
        p85 p85Var = (p85) hashMap.get(str);
        int i = this.a;
        if (p85Var != null) {
            boolean z = p85Var.e;
            if (!z) {
                if (tv0Var != null) {
                    p85Var.f.add(tv0Var);
                }
                return null;
            } else if (z && ConnectionsManager.getInstance(i).getCurrentTime() < p85Var.d + 300) {
                if (tv0Var != null) {
                    tv0Var.a(p85Var);
                }
                return p85Var;
            }
        }
        final ?? obj = new Object();
        obj.b = -1L;
        ArrayList arrayList = new ArrayList();
        obj.f = arrayList;
        obj.a = str;
        obj.d = ConnectionsManager.getInstance(i).getCurrentTime();
        if (tv0Var != null) {
            arrayList.add(tv0Var);
        }
        hashMap.put(str, obj);
        Utilities.B(new mj4(this, str, (Object) obj, (byte) 9), new qmc(this) {
            public final c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj2) {
                switch (r4) {
                    case 0:
                        Runnable runnable = (Runnable) obj2;
                        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                        performapirequest.endpoint = "/api/v3/walletInformation";
                        StringBuilder sb = new StringBuilder("address=");
                        String str2 = str;
                        sb.append(Uri.encode(str2));
                        sb.append("&use_v2=false");
                        performapirequest.query = sb.toString();
                        c cVar = this.b;
                        int i2 = cVar.a;
                        ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new tc((byte) 0), new wv0(cVar, obj, str2, runnable, (byte) 2), ij7.s1(i2).u3, 0);
                        return;
                    default:
                        c cVar2 = this.b;
                        p85 p85Var2 = obj;
                        String str3 = str;
                        cVar2.o0(new tv0(cVar2, p85Var2, str3, (Runnable) obj2, (byte) 12), str3);
                        return;
                }
            }
        }, new qmc(this) {
            public final c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj2) {
                switch (r4) {
                    case 0:
                        Runnable runnable = (Runnable) obj2;
                        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
                        performapirequest.endpoint = "/api/v3/walletInformation";
                        StringBuilder sb = new StringBuilder("address=");
                        String str2 = str;
                        sb.append(Uri.encode(str2));
                        sb.append("&use_v2=false");
                        performapirequest.query = sb.toString();
                        c cVar = this.b;
                        int i2 = cVar.a;
                        ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new tc((byte) 0), new wv0(cVar, obj, str2, runnable, (byte) 2), ij7.s1(i2).u3, 0);
                        return;
                    default:
                        c cVar2 = this.b;
                        p85 p85Var2 = obj;
                        String str3 = str;
                        cVar2.o0(new tv0(cVar2, p85Var2, str3, (Runnable) obj2, (byte) 12), str3);
                        return;
                }
            }
        });
        return null;
    }
}
