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
    public static volatile c[] T = new c[4];
    public static final long[] U = {1500, 2500, 4000, 6000, 10000, 15000, 20000};
    public static final LruCache V = new LruCache(4096);
    public static DecimalFormat W;
    public int A;
    public int E;
    public final ArrayList J;
    public final List K;
    public String L;
    public final s35 M;
    public final HashMap N;
    public final HashMap O;
    public final HashMap P;
    public final HashMap Q;
    public ArrayList R;
    public HashMap S;
    public final int a;
    public WalletEngine2 b;
    public d55 c;
    public String d;
    public TL_wallet.WalletState e;
    public TL_update.TL_updateWalletGaslessInfo f;
    public final s65 g;
    public final z53 h;
    public Boolean i;
    public String j;
    public long k;
    public boolean l;
    public boolean m;
    public b n;
    public q45 o;
    public m55 t;
    public String v;
    public String y;
    public String z;
    public final ArrayList p = new ArrayList();
    public final HashMap q = new HashMap();
    public final HashMap r = new HashMap();
    public final ArrayList s = new ArrayList();
    public final HashMap u = new HashMap();
    public final ArrayList w = new ArrayList();
    public final ArrayList x = new ArrayList();
    public final s35 B = new Runnable(this) {
        public final c b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            q45 q45Var;
            byte b = r2;
            int i = 0;
            c cVar = this.b;
            switch (b) {
                case 0:
                    cVar.g0();
                    cVar.T();
                    return;
                case 1:
                    if ((!TextUtils.isEmpty(cVar.y) || !TextUtils.isEmpty(cVar.z)) && (q45Var = cVar.o) != null && cVar.n != null) {
                        ArrayList arrayList = q45Var.b;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList.get(i2);
                                i2++;
                                if (cVar.N((TL_wallet.nftItem) obj)) {
                                    ArrayList arrayList2 = cVar.n.b;
                                    int size2 = arrayList2.size();
                                    while (i < size2) {
                                        Object obj2 = arrayList2.get(i);
                                        i++;
                                        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                                        if (wallettransaction.incoming && cVar.N(wallettransaction.nft)) {
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    cVar.A().d();
                    cVar.G().g();
                    cVar.J();
                    int i3 = cVar.A;
                    long[] jArr = c.U;
                    if (i3 < 7) {
                        s35 s35Var = cVar.B;
                        cVar.A = i3 + 1;
                        hm.d3(s35Var, jArr[i3]);
                        return;
                    }
                    return;
                case 2:
                    m55 m55Var = cVar.t;
                    if (m55Var != null && m55Var.d) {
                        cVar.J();
                        return;
                    }
                    return;
                default:
                    int i4 = cVar.a;
                    q45 q45Var2 = cVar.o;
                    if (q45Var2 != null) {
                        q45Var2.d();
                    }
                    e0b.v(i4, false).M(aec.h(i4).e());
                    return;
            }
        }
    };
    public int C = -1;
    public int D = -1;
    public int F = 0;
    public final HashSet G = new HashSet();
    public final s35 H = new Runnable(this) {
        public final c b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            q45 q45Var;
            byte b = r2;
            int i = 0;
            c cVar = this.b;
            switch (b) {
                case 0:
                    cVar.g0();
                    cVar.T();
                    return;
                case 1:
                    if ((!TextUtils.isEmpty(cVar.y) || !TextUtils.isEmpty(cVar.z)) && (q45Var = cVar.o) != null && cVar.n != null) {
                        ArrayList arrayList = q45Var.b;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList.get(i2);
                                i2++;
                                if (cVar.N((TL_wallet.nftItem) obj)) {
                                    ArrayList arrayList2 = cVar.n.b;
                                    int size2 = arrayList2.size();
                                    while (i < size2) {
                                        Object obj2 = arrayList2.get(i);
                                        i++;
                                        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                                        if (wallettransaction.incoming && cVar.N(wallettransaction.nft)) {
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    cVar.A().d();
                    cVar.G().g();
                    cVar.J();
                    int i3 = cVar.A;
                    long[] jArr = c.U;
                    if (i3 < 7) {
                        s35 s35Var = cVar.B;
                        cVar.A = i3 + 1;
                        hm.d3(s35Var, jArr[i3]);
                        return;
                    }
                    return;
                case 2:
                    m55 m55Var = cVar.t;
                    if (m55Var != null && m55Var.d) {
                        cVar.J();
                        return;
                    }
                    return;
                default:
                    int i4 = cVar.a;
                    q45 q45Var2 = cVar.o;
                    if (q45Var2 != null) {
                        q45Var2.d();
                    }
                    e0b.v(i4, false).M(aec.h(i4).e());
                    return;
            }
        }
    };
    public final s35 I = new Runnable(this) {
        public final c b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            q45 q45Var;
            byte b = r2;
            int i = 0;
            c cVar = this.b;
            switch (b) {
                case 0:
                    cVar.g0();
                    cVar.T();
                    return;
                case 1:
                    if ((!TextUtils.isEmpty(cVar.y) || !TextUtils.isEmpty(cVar.z)) && (q45Var = cVar.o) != null && cVar.n != null) {
                        ArrayList arrayList = q45Var.b;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList.get(i2);
                                i2++;
                                if (cVar.N((TL_wallet.nftItem) obj)) {
                                    ArrayList arrayList2 = cVar.n.b;
                                    int size2 = arrayList2.size();
                                    while (i < size2) {
                                        Object obj2 = arrayList2.get(i);
                                        i++;
                                        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                                        if (wallettransaction.incoming && cVar.N(wallettransaction.nft)) {
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    cVar.A().d();
                    cVar.G().g();
                    cVar.J();
                    int i3 = cVar.A;
                    long[] jArr = c.U;
                    if (i3 < 7) {
                        s35 s35Var = cVar.B;
                        cVar.A = i3 + 1;
                        hm.d3(s35Var, jArr[i3]);
                        return;
                    }
                    return;
                case 2:
                    m55 m55Var = cVar.t;
                    if (m55Var != null && m55Var.d) {
                        cVar.J();
                        return;
                    }
                    return;
                default:
                    int i4 = cVar.a;
                    q45 q45Var2 = cVar.o;
                    if (q45Var2 != null) {
                        q45Var2.d();
                    }
                    e0b.v(i4, false).M(aec.h(i4).e());
                    return;
            }
        }
    };

    public c(int i) {
        this.E = -1;
        boolean z = false;
        ArrayList arrayList = new ArrayList();
        this.J = arrayList;
        this.K = DesugarCollections.unmodifiableList(arrayList);
        this.M = new Runnable(this) {
            public final c b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                q45 q45Var;
                byte b = r2;
                int i2 = 0;
                c cVar = this.b;
                switch (b) {
                    case 0:
                        cVar.g0();
                        cVar.T();
                        return;
                    case 1:
                        if ((!TextUtils.isEmpty(cVar.y) || !TextUtils.isEmpty(cVar.z)) && (q45Var = cVar.o) != null && cVar.n != null) {
                            ArrayList arrayList2 = q45Var.b;
                            int size = arrayList2.size();
                            int i22 = 0;
                            while (true) {
                                if (i22 < size) {
                                    Object obj = arrayList2.get(i22);
                                    i22++;
                                    if (cVar.N((TL_wallet.nftItem) obj)) {
                                        ArrayList arrayList22 = cVar.n.b;
                                        int size2 = arrayList22.size();
                                        while (i2 < size2) {
                                            Object obj2 = arrayList22.get(i2);
                                            i2++;
                                            TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                                            if (wallettransaction.incoming && cVar.N(wallettransaction.nft)) {
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        cVar.A().d();
                        cVar.G().g();
                        cVar.J();
                        int i3 = cVar.A;
                        long[] jArr = c.U;
                        if (i3 < 7) {
                            s35 s35Var = cVar.B;
                            cVar.A = i3 + 1;
                            hm.d3(s35Var, jArr[i3]);
                            return;
                        }
                        return;
                    case 2:
                        m55 m55Var = cVar.t;
                        if (m55Var != null && m55Var.d) {
                            cVar.J();
                            return;
                        }
                        return;
                    default:
                        int i4 = cVar.a;
                        q45 q45Var2 = cVar.o;
                        if (q45Var2 != null) {
                            q45Var2.d();
                        }
                        e0b.v(i4, false).M(aec.h(i4).e());
                        return;
                }
            }
        };
        this.N = new HashMap();
        this.O = new HashMap();
        this.P = new HashMap();
        this.Q = new HashMap();
        this.a = i;
        try {
            this.m = B().getSharedPreferences("gram_wallet", 0).getBoolean("passcode", true);
        } catch (Exception e) {
            n("failed to load prefs", e);
        }
        this.h = new z53(this);
        i0();
        h0();
        P("requesting has walt balance");
        this.E = ConnectionsManager.getInstance(this.a).sendRequestTyped(new TL_wallet.getExistingWaltBalance(), new lc((byte) 0), new t35(this, (byte) 0));
        this.g = new s65(this);
        s35 s35Var = this.M;
        Object obj = d55.g;
        synchronized (d55.class) {
            Iterator it = d55.j.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                Runnable runnable = (Runnable) weakReference.get();
                if (runnable == null) {
                    d55.j.remove(weakReference);
                } else if (runnable == s35Var) {
                    z = true;
                }
            }
            if (s35Var != null && !z) {
                d55.j.add(new WeakReference(s35Var));
            }
        }
        g0();
    }

    public static Context B() {
        org.telegram.ui.ActionBar.e S = LaunchActivity.S();
        if (S != null && S.getContext() != null) {
            return S.getContext();
        }
        return org.telegram.messenger.a.b;
    }

    public static c C(int i) {
        c cVar;
        c cVar2 = T[i];
        if (cVar2 == null) {
            synchronized (c.class) {
                cVar = T[i];
                if (cVar == null) {
                    c[] cVarArr = T;
                    c cVar3 = new c(i);
                    cVarArr[i] = cVar3;
                    cVar = cVar3;
                }
            }
            return cVar;
        }
        return cVar2;
    }

    public static TL_update.TL_updateSentWalletTransaction F(TLRPC.Updates updates) {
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

    public static void I(IdentityHashMap identityHashMap, HashMap hashMap, int i, TL_wallet.walletTransaction wallettransaction, boolean z) {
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
        ArrayList v0 = v0(wallettransaction);
        int size = v0.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = v0.get(i2);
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

    public static boolean K(String str) {
        if (!"WALLET_SEND_CANCELLED".equals(str) && !"PASSCODE_FAILED".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public static void P(String str) {
        fd4.b("[gram-wallet] ".concat(str));
    }

    public static boolean Q(s67 s67Var, TL_wallet.walletTransaction wallettransaction) {
        if (s67Var != null && s67Var.k != null && wallettransaction != null && s67Var.O3()) {
            TLRPC.Message message = s67Var.k;
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionGramTransfer) {
                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) messageAction;
                long j = wallettransaction.random_id;
                if (j == 0 || message.random_id != j) {
                    if (wallettransaction.localMessageId == 0 || s67Var.e1() != wallettransaction.localMessageId) {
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
        String u0 = u0(str);
        if (u0 != null) {
            str2 = c + "x" + u0;
        } else {
            str2 = c + "r" + str;
        }
        arrayList.add(str2);
    }

    public static boolean b(String str, String str2) {
        String x0 = x0(str);
        String x02 = x0(str2);
        if (x0 != null && x0.equals(x02)) {
            return true;
        }
        return false;
    }

    public static byte[] b0(byte[] bArr) {
        byte[] bArr2 = new byte[215];
        Arrays.fill(bArr2, (byte) 32);
        try {
            boolean z = false;
            int i = 0;
            for (byte b : bArr) {
                if (v45.e(b)) {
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

    public static r65 d0(t45 t45Var) {
        boolean z;
        JSONArray jSONArray = new JSONArray();
        List<t45> list = t45Var.g;
        if (list == null) {
            list = Collections.singletonList(t45Var);
        }
        for (t45 t45Var2 : list) {
            int i = t45Var2.e;
            byte[] bArr = t45Var2.d;
            String str = t45Var2.a;
            if (i == 3) {
                if (str.indexOf(58) >= 0) {
                    if (bArr == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    str = f0(str, z);
                }
                JSONObject put = new JSONObject().put("address", str).put("amount", Long.toString(t45Var2.b));
                byte[] bArr2 = t45Var2.c;
                if (bArr2 != null && bArr2.length > 0) {
                    put.put("payload", Base64.encodeToString(bArr2, 2));
                }
                if (bArr != null && bArr.length > 0) {
                    put.put("stateInit", Base64.encodeToString(bArr, 2));
                }
                jSONArray.put(put);
            } else {
                no5.i("WALLET_UNSUPPORTED_SEND_MODE");
                return null;
            }
        }
        return new r65(new JSONObject().put("messages", jSONArray));
    }

    public static String f0(String str, boolean z) {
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

    public static r65 i(TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        int indexOf = stargiftdepositpayload.nft_address.indexOf(58);
        String str = stargiftdepositpayload.nft_address;
        if (indexOf >= 0) {
            str = f0(str, true);
        }
        return new r65(jSONObject.put("messages", jSONArray.put(jSONObject2.put("address", str).put("amount", Long.toString(stargiftdepositpayload.amount)).put("payload", Base64.encodeToString(stargiftdepositpayload.payload, 2)))));
    }

    public static void m(String str) {
        fd4.d("[gram-wallet] ".concat(str));
    }

    public static boolean m0(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (TextUtils.equals(str, str2)) {
                return true;
            }
            String u0 = u0(str);
            if (u0 != null && u0.equals(u0(str2))) {
                return true;
            }
        }
        return false;
    }

    public static void n(String str, Throwable th) {
        fd4.e("[gram-wallet] ".concat(str), th);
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
        String M0 = nd6.M0(i, null);
        if (replace.indexOf(46) < 0) {
            try {
                long parseLong = Long.parseLong(replace);
                if (parseLong >= -2147483647L && parseLong <= 2147483647L) {
                    abs = Math.abs(parseLong);
                } else {
                    abs = Math.abs(parseLong % 100) + 100;
                }
                M0 = nd6.J0((int) abs, str);
            } catch (NumberFormatException unused) {
            }
        }
        return hm.G2(M0, charSequence, "%1$s");
    }

    public static byte[][] q0(byte[] bArr, SecureRandom secureRandom) {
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
        no5.i("INVALID_MNEMONIC_BACKUP_SIZE");
        return null;
    }

    public static SpannableStringBuilder r(long j, boolean z) {
        return p("GramCapital", s(j, z), 2131749258);
    }

    public static String s(long j, boolean z) {
        if ((j > -10000000 && j < 10000000) || z) {
            return h2b.K0(j);
        }
        DecimalFormat decimalFormat = W;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("0.##", new DecimalFormatSymbols(Locale.US));
            W = decimalFormat;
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

    public static boolean t0(TL_wallet.walletTransaction wallettransaction) {
        if (!wallettransaction.pending) {
            if (wallettransaction.nft != null || (wallettransaction.peer instanceof TL_wallet.walletTransactionPeerOnchainGift)) {
                return true;
            }
            return false;
        }
        return false;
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

    public static java.lang.String u0(java.lang.String r9) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Wallet.c.u0(java.lang.String):java.lang.String");
    }

    public static SpannableStringBuilder v(long j) {
        return w(j, false);
    }

    public static ArrayList v0(TL_wallet.walletTransaction wallettransaction) {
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

    public static SpannableStringBuilder w(long j, boolean z) {
        return p("Grams", s(j, z), 2131749229);
    }

    public static boolean w0(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        if ((TextUtils.isEmpty(wallettransaction.id) || !TextUtils.equals(wallettransaction.id, wallettransaction2.id)) && !m0(wallettransaction.tx_hash, wallettransaction2.tx_hash) && !m0(wallettransaction.messageHash, wallettransaction2.messageHash)) {
            if (!wallettransaction.incoming && !wallettransaction2.incoming) {
                if (!m0(wallettransaction.gaslessMessageBodyHash, wallettransaction2.gaslessMessageBodyHash) && !m0(wallettransaction.normalMessageBodyHash, wallettransaction2.normalMessageBodyHash)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public static String x0(String str) {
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

    public final q45 A() {
        q45 q45Var = this.o;
        if (q45Var == null) {
            q45 q45Var2 = new q45(this);
            this.o = q45Var2;
            return q45Var2;
        }
        return q45Var;
    }

    public final void A0(Runnable runnable) {
        if (M()) {
            runnable.run();
            return;
        }
        this.w.add(new WeakReference(runnable));
    }

    public final byte[] D() {
        TL_wallet.WalletState walletState = this.e;
        if (!(walletState instanceof TL_wallet.TL_walletState)) {
            return null;
        }
        return ((TL_wallet.TL_walletState) walletState).public_key;
    }

    public final void E(boolean z, boolean z2, boolean z3, kfc kfcVar) {
        P("getSecretPhrase: whenReady...");
        A0(new bw2(this, kfcVar, z3, z, z2, (byte) 2));
    }

    public final b G() {
        b bVar = this.n;
        if (bVar == null) {
            b bVar2 = new b(this);
            this.n = bVar2;
            return bVar2;
        }
        return bVar;
    }

    public final void H(boolean z, boolean z2, v45 v45Var, rfc rfcVar) {
        try {
            if (!WalletEngine2.isTgWalletSecretPhrase(v45Var)) {
                rfcVar.a("WRONG_CONTRACT");
                return;
            }
        } catch (Exception unused) {
        }
        try {
            byte[] secretPhraseToPublicKey = WalletEngine2.secretPhraseToPublicKey(v45Var);
            byte[] secretPhraseToAnchorPublicKey = WalletEngine2.secretPhraseToAnchorPublicKey(v45Var);
            v45 b = v45Var.b();
            P("import wallet: requesting proof challenge");
            q38.a(this.a, null, new nv0(this, b, rfcVar, secretPhraseToAnchorPublicKey, (byte) 3), null, null, new ex1(this, rfcVar, secretPhraseToPublicKey, b, (byte) 1), z, z2, new h44(new qi4(b, (byte) 25), (y35) null));
        } catch (Exception unused2) {
            rfcVar.a("INVALID_PHRASE");
        }
    }

    public final void J() {
        b bVar = this.n;
        if (bVar != null) {
            bVar.g();
        }
        if (this.C >= 0) {
            return;
        }
        i0();
    }

    public final boolean L() {
        TL_update.TL_updateWalletGaslessInfo tL_updateWalletGaslessInfo = this.f;
        if (tL_updateWalletGaslessInfo != null && tL_updateWalletGaslessInfo.available && tL_updateWalletGaslessInfo.left > 0 && !TextUtils.isEmpty(tL_updateWalletGaslessInfo.relayer_address)) {
            return true;
        }
        return false;
    }

    public final boolean M() {
        if ((this.e instanceof TL_wallet.TL_walletState) && this.b != null && this.c != null) {
            return true;
        }
        return false;
    }

    public final boolean N(TL_wallet.nftItem nftitem) {
        if (nftitem == null) {
            return false;
        }
        if (!TextUtils.isEmpty(this.y)) {
            return b(nftitem.address, this.y);
        }
        TL_stars.StarGift starGift = nftitem.gift;
        if (!(starGift instanceof TL_stars.TL_starGiftUnique) || !TextUtils.equals(((TL_stars.TL_starGiftUnique) starGift).slug, this.z)) {
            return false;
        }
        return true;
    }

    public final void O() {
        if (this.S == null) {
            this.R = new ArrayList();
            this.S = new HashMap();
            try {
                Context B = B();
                JSONArray jSONArray = new JSONArray(B.getSharedPreferences("gram_wallet_topups" + this.a, 0).getString("list", "[]"));
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    SerializedData serializedData = new SerializedData(Base64.decode(jSONObject.getString("gift"), 2));
                    TL_stars.StarGift TLdeserialize = TL_stars.StarGift.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                    serializedData.cleanup();
                    if (TLdeserialize != null) {
                        String string = jSONObject.getString("comment");
                        this.R.add(string);
                        this.S.put(string, TLdeserialize);
                    }
                }
            } catch (Exception e) {
                n("failed to load top-ups", e);
            }
        }
    }

    public final boolean R() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Wallet.c.R():boolean");
    }

    public final boolean S() {
        if (this.m && !rha.r.isEmpty()) {
            return true;
        }
        return false;
    }

    public final void T() {
        op7.f(this.a).k(op7.d4, this);
    }

    public final void U(org.json.JSONObject r46) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Wallet.c.U(org.json.JSONObject):void");
    }

    public final void V() {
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
        d55 d55Var = this.c;
        if (d55Var != null && !TextUtils.equals(d55Var.c, str)) {
            if (str == null) {
                P("received empty state, leaving wallet storage of " + this.c.c);
            } else {
                StringBuilder p = um8.p("received new state of ", str, ", leaving wallet storage of ");
                p.append(this.c.c);
                P(p.toString());
            }
            this.c = null;
        }
        if (!TextUtils.isEmpty(str) && this.c == null) {
            P("setting up wallet storage of " + str);
            this.c = new d55(this.a, org.telegram.messenger.a.b, str);
            P("storage public keys = " + this.c.n().length);
        }
        q45 q45Var = this.o;
        if (q45Var != null && !TextUtils.equals(q45Var.e, str)) {
            q45Var.e = str;
            q45Var.b();
        }
        if (this.b != null && !TextUtils.equals(this.d, str)) {
            this.b.close();
            this.b = null;
            this.d = null;
        }
        if (!TextUtils.isEmpty(str) && bArr != null && (this.b == null || !TextUtils.equals(this.d, str))) {
            if (this.b != null) {
                P("closing wallet-engine of " + this.d);
                this.b.close();
                this.b = null;
            }
            P("creating wallet-engine for " + str);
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
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                Runnable runnable = (Runnable) ((WeakReference) obj).get();
                if (runnable != null) {
                    hm.c3(runnable);
                }
            }
            this.w.clear();
        }
        if ((this.e instanceof TL_wallet.TL_walletState) && this.b != null && this.f != null) {
            ArrayList arrayList2 = this.x;
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                Runnable runnable2 = (Runnable) ((WeakReference) obj2).get();
                if (runnable2 != null) {
                    hm.c3(runnable2);
                }
            }
            this.x.clear();
        }
        if (!TextUtils.equals(this.L, str)) {
            g0();
        }
        a0();
    }

    public final void W(TL_update.TL_updateSentWalletTransaction tL_updateSentWalletTransaction) {
        String str = tL_updateSentWalletTransaction.msg_hash;
        if (!TextUtils.isEmpty(str) && u0(str) != null) {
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
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && m0(str2, str3)) {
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
                G().k();
                G().i();
            }
        }
    }

    public final void X(TL_update.TL_updateWalletGaslessInfo tL_updateWalletGaslessInfo) {
        this.f = tL_updateWalletGaslessInfo;
        V();
        T();
    }

    public final void Y(TL_update.TL_updateWalletState tL_updateWalletState) {
        z0(tL_updateWalletState.state);
    }

    public final void Z() {
        r0();
        this.p.clear();
        ArrayList arrayList = this.s;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            v45 v45Var = ((a) obj).b;
            if (v45Var != null) {
                v45Var.close();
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
            bVar.g = "";
            bVar.h = false;
            bVar.k();
            this.n.k();
            this.n.i();
        }
        a0();
        this.f = null;
        h0();
    }

    public final void a0() {
        boolean z;
        boolean z2;
        if (!TextUtils.equals(this.v, x())) {
            r0();
            this.v = x();
        }
        if (M() && !TextUtils.isEmpty(x())) {
            HashMap hashMap = this.u;
            ArrayList arrayList = new ArrayList(hashMap.keySet());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (!wallettransaction.pending || !TextUtils.equals(((z45) hashMap.get(wallettransaction)).b, wallettransaction.messageHash)) {
                    ((z45) hashMap.remove(wallettransaction)).c();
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
                    String x = x();
                    z45 z45Var = new z45(this.a, str, x, new u35(this, wallettransaction2), new u35(this, wallettransaction2));
                    hashMap.put(wallettransaction2, z45Var);
                    if (!z45Var.f && !TextUtils.isEmpty(str)) {
                        z45Var.f = true;
                        z45Var.h = 0;
                        z45Var.b();
                        if (!TextUtils.isEmpty(x)) {
                            hm.d3(z45Var.m, 8000L);
                        }
                    }
                }
            }
        } else {
            r0();
        }
        if (M() && !TextUtils.isEmpty(x()) && !this.G.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        m55 m55Var = this.t;
        if (m55Var != null && m55Var.d) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 != z || (z2 && m55Var != null && !TextUtils.equals(m55Var.b, x()))) {
            m55 m55Var2 = this.t;
            if (z) {
                if (m55Var2 != null && !TextUtils.equals(m55Var2.b, x())) {
                    this.t.h();
                    this.t = null;
                }
                m55 m55Var3 = this.t;
                if (m55Var3 == null) {
                    m55Var3 = new m55(this.a, x(), this);
                    this.t = m55Var3;
                }
                boolean z3 = m55Var3.d;
                if (!z3) {
                    String str2 = m55Var3.b;
                    if (!z3 && !TextUtils.isEmpty(str2)) {
                        m55Var3.d("starting; address=" + str2);
                        m55Var3.d = true;
                        m55Var3.j = 0;
                        m55Var3.e();
                        return;
                    }
                    m55Var3.d("start ignored: running=" + m55Var3.d + ", emptyAddress=" + TextUtils.isEmpty(str2));
                    return;
                }
                return;
            }
            if (m55Var2 != null) {
                m55Var2.h();
            }
            hm.r(this.H);
        }
    }

    public final void c(org.telegram.tgnet.tl.TL_wallet.walletTransaction r7, org.telegram.tgnet.tl.TL_wallet.walletTransaction r8) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Wallet.c.c(org.telegram.tgnet.tl.TL_wallet$walletTransaction, org.telegram.tgnet.tl.TL_wallet$walletTransaction):void");
    }

    public final TL_wallet.nftItem c0(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return null;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
        ArrayList arrayList = A().b;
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

    public final void d(TL_wallet.walletTransaction wallettransaction, TL_update.TL_updateSentWalletTransaction tL_updateSentWalletTransaction) {
        wallettransaction.messageHash = tL_updateSentWalletTransaction.msg_hash;
        wallettransaction.gasless = tL_updateSentWalletTransaction.gasless;
        TL_wallet.walletTransaction wallettransaction2 = tL_updateSentWalletTransaction.transaction;
        if (wallettransaction2 != null) {
            c(wallettransaction, wallettransaction2);
        } else {
            a0();
        }
    }

    public final boolean e() {
        TL_wallet.WalletState walletState = this.e;
        if (!(walletState instanceof TL_wallet.TL_walletState)) {
            return false;
        }
        TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
        if (!tL_walletState.backup_enabled) {
            d55 d55Var = this.c;
            if (d55Var == null || !d55Var.f(tL_walletState.public_key)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void e0(v45 v45Var, boolean z, kfc kfcVar) {
        v45 b = v45Var.b();
        P("requesting proof challenge");
        ConnectionsManager.getInstance(this.a).sendRequestTyped(new TL_wallet.getProofChallenge(), new lc((byte) 0), new g45(this, b, kfcVar, z, (byte) 0));
    }

    public final boolean f() {
        d55 d55Var;
        TL_wallet.WalletState walletState = this.e;
        if (!(walletState instanceof TL_wallet.TL_walletState)) {
            return false;
        }
        TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
        if (tL_walletState.backup_enabled || ((d55Var = this.c) != null && d55Var.f(tL_walletState.public_key))) {
            return false;
        }
        return true;
    }

    public final void g(TL_wallet.walletTransaction wallettransaction, boolean z, String str) {
        a aVar;
        if (!wallettransaction.pending) {
            return;
        }
        b G = G();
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
                    v45 v45Var = aVar.b;
                    if (v45Var != null) {
                        v45Var.close();
                    }
                }
                arrayList.remove(aVar);
            }
        }
        rfc rfcVar = (rfc) this.q.remove(wallettransaction);
        if (rfcVar != null) {
            rfcVar.a(Boolean.valueOf(z));
        }
        P("completed pending transaction: msg_hash=" + wallettransaction.messageHash + ", body_hash=" + wallettransaction.gaslessMessageBodyHash + ", transaction_id=" + wallettransaction.id + ", tx_hash=" + wallettransaction.tx_hash + ", success=" + z);
        G.k();
        G.i();
        a0();
    }

    public final void g0() {
        int i;
        this.L = x();
        ArrayList o = d55.o(org.telegram.messenger.a.b, aec.h(this.a).e());
        o.remove(this.L);
        HashMap hashMap = new HashMap();
        ArrayList arrayList = this.J;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            u45 u45Var = (u45) obj;
            hashMap.put(u45Var.a, u45Var);
        }
        this.J.clear();
        int size2 = o.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = o.get(i3);
            i3++;
            String str = (String) obj2;
            u45 u45Var2 = (u45) hashMap.get(str);
            if (u45Var2 == null) {
                u45Var2 = new u45(new d55(this.a, org.telegram.messenger.a.b, str));
            }
            d55 d55Var = u45Var2.f;
            synchronized (d55.g) {
                try {
                    i = d55Var.s().a;
                } catch (Exception e) {
                    d55Var.m(e);
                    i = 0;
                }
            }
            u45Var2.b = i;
            this.J.add(u45Var2);
            y(str, null);
            y0((o45) this.Q.get(str));
        }
        Collections.sort(this.J, new k13((byte) 23));
    }

    public final void h0() {
        P("requesting gasless info");
        this.D = ConnectionsManager.getInstance(this.a).sendRequestTyped(new TL_wallet.getGaslessInfo(), new lc((byte) 0), new t35(this, (byte) 2));
    }

    public final void i0() {
        P("requesting state");
        this.C = ConnectionsManager.getInstance(this.a).sendRequestTyped(new TL_wallet.getState(), new lc((byte) 0), new t35(this, (byte) 1));
    }

    public final Runnable j(TL_stars.starGiftDepositPayload stargiftdepositpayload, kfc kfcVar) {
        try {
            boolean[] zArr = new boolean[1];
            A0(new a45(this, zArr, kfcVar, i(stargiftdepositpayload), (byte) 1));
            return new on1(zArr, (byte) 4);
        } catch (Exception e) {
            n("emulateDepositNFT: invalid payload", e);
            hm.c3(new z35(kfcVar, e, (byte) 1));
            return new kd((byte) 10);
        }
    }

    public final void j0(kfc kfcVar, String str) {
        if (str == null) {
            kfcVar.a(null, null);
            return;
        }
        HashMap hashMap = this.P;
        if (hashMap.containsKey(str)) {
            kfcVar.a((TL_wallet.walletUserAddress) hashMap.get(str), null);
            return;
        }
        TL_wallet.getUserAddresses getuseraddresses = new TL_wallet.getUserAddresses();
        getuseraddresses.addresses.add(str);
        ConnectionsManager.getInstance(this.a).sendRequestTyped(getuseraddresses, new lc((byte) 0), new p(this, str, kfcVar, (byte) 12));
    }

    public final Runnable k(t45 t45Var, kfc kfcVar) {
        try {
            boolean[] zArr = new boolean[1];
            A0(new a45(this, zArr, kfcVar, d0(t45Var), (byte) 0));
            return new on1(zArr, (byte) 3);
        } catch (Exception e) {
            n("emulatePreparedMessage: invalid message", e);
            hm.c3(new z35(kfcVar, e, (byte) 0));
            return new kd((byte) 10);
        }
    }

    public final void k0(TLRPC.User user, kfc kfcVar) {
        if (user == null) {
            kfcVar.a(null, null);
            return;
        }
        Long valueOf = Long.valueOf(user.id);
        HashMap hashMap = this.O;
        if (hashMap.containsKey(valueOf)) {
            kfcVar.a((TL_wallet.walletUserAddress) hashMap.get(Long.valueOf(user.id)), null);
            return;
        }
        TL_wallet.getUserAddresses getuseraddresses = new TL_wallet.getUserAddresses();
        getuseraddresses.force = true;
        ArrayList<TLRPC.InputUser> arrayList = getuseraddresses.id;
        int i = this.a;
        arrayList.add(ye7.t1(i).r1(user));
        ConnectionsManager.getInstance(i).sendRequestTyped(getuseraddresses, new lc((byte) 0), new p(this, kfcVar, user, (byte) 13));
    }

    public final qi4 l(String str, long j, String str2, byte[] bArr, kfc kfcVar) {
        l45 l45Var = new l45(this, str, j, str2, bArr, kfcVar);
        A0(l45Var);
        return new qi4(l45Var, (byte) 24);
    }

    public final void l0(rfc rfcVar, String str) {
        JSONObject jSONObject;
        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
        performapirequest.post = true;
        performapirequest.endpoint = "/api/v2/runGetMethod";
        JSONArray jSONArray = new JSONArray();
        boolean z = qw0.R0;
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
        ConnectionsManager.getInstance(i).sendRequestTyped(performapirequest, new lc((byte) 0), new wf2(this, str, rfcVar), ye7.t1(i).s3, 0);
    }

    public final void n0(TLRPC.User user, String str, long j, String str2, byte[] bArr, TL_wallet.nftItem nftitem, String str3, rfc rfcVar, rfc rfcVar2) {
        o0(user, str, j, str2, bArr, nftitem, str3, rfcVar, rfcVar2, null, null, null);
    }

    public final void o0(TLRPC.User user, String str, long j, String str2, byte[] bArr, TL_wallet.nftItem nftitem, String str3, rfc rfcVar, rfc rfcVar2, r65 r65Var, r65 r65Var2, t45 t45Var) {
        String x = x();
        P("send to " + str + ", amount " + j + ", when ready...");
        A0(new v35(this, str, rfcVar, nftitem, x, str2, bArr, j, t45Var, r65Var, user, str3, rfcVar2, r65Var2, (byte) 0));
    }

    public final void p0(t45 t45Var, rfc rfcVar, rfc rfcVar2, Runnable runnable) {
        String message;
        r65 d0;
        try {
            r65 d02 = d0(t45Var);
            String str = ((q65) d02.b.get(0)).a;
            t45 t45Var2 = t45Var.f;
            if (t45Var2 != null) {
                try {
                    d0 = d0(t45Var2);
                } catch (Exception e) {
                    n("sendPreparedMessage: invalid gasless message, sending the normal one", e);
                }
                o0(null, str, t45Var.b, null, null, null, null, rfcVar, new gu(this, rfcVar2, runnable, (byte) 19), d02, d0, t45Var);
            }
            d0 = null;
            o0(null, str, t45Var.b, null, null, null, null, rfcVar, new gu(this, rfcVar2, runnable, (byte) 19), d02, d0, t45Var);
        } catch (Exception e2) {
            n("sendPreparedMessage: invalid message", e2);
            if (e2.getMessage() == null) {
                message = "NULL_ERROR";
            } else {
                message = e2.getMessage();
            }
            rfcVar.a(message);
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
                double d2 = d * ye7.t1(this.a).m4.k.i;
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
                    p = te4.p(g, str, format);
                } else {
                    p = te4.p(format, str, g);
                }
                if (z5) {
                    p = "-".concat(p);
                }
                int indexOf = p.indexOf(8387);
                if (indexOf >= 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(p);
                    spannableStringBuilder.setSpan(new bbc(hm.n1("fonts/gram.ttf")), indexOf, indexOf + 1, 33);
                    return spannableStringBuilder;
                }
                return p;
            }
        }
        return "";
    }

    public final void r0() {
        HashMap hashMap = this.u;
        for (z45 z45Var : hashMap.values()) {
            z45Var.c();
        }
        hashMap.clear();
    }

    public final void s0(ArrayList arrayList) {
        TL_stars.StarGift starGift;
        if (!arrayList.isEmpty()) {
            O();
            if (!this.S.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) arrayList.get(i);
                    if (wallettransaction != null && !wallettransaction.incoming && !TextUtils.isEmpty(wallettransaction.comment) && (wallettransaction.peer instanceof TL_wallet.walletTransactionPeerAddress) && (starGift = (TL_stars.StarGift) this.S.get(wallettransaction.comment)) != null) {
                        TL_wallet.walletTransactionPeerOnchainGift wallettransactionpeeronchaingift = new TL_wallet.walletTransactionPeerOnchainGift();
                        wallettransactionpeeronchaingift.action = new TL_wallet.walletOnchainGiftActionBuy();
                        wallettransaction.peer = wallettransactionpeeronchaingift;
                        wallettransaction.nft = c0(starGift);
                        wallettransaction.amount = -Math.abs(wallettransaction.amount);
                    }
                }
            }
        }
    }

    public final String x() {
        TL_wallet.WalletState walletState = this.e;
        if (!(walletState instanceof TL_wallet.TL_walletState)) {
            return null;
        }
        return ((TL_wallet.TL_walletState) walletState).address;
    }

    public final o45 y(final String str, kv0 kv0Var) {
        HashMap hashMap = this.Q;
        o45 o45Var = (o45) hashMap.get(str);
        int i = this.a;
        if (o45Var != null) {
            boolean z = o45Var.e;
            if (!z) {
                if (kv0Var != null) {
                    o45Var.f.add(kv0Var);
                }
                return null;
            } else if (z && ConnectionsManager.getInstance(i).getCurrentTime() < o45Var.d + 300) {
                if (kv0Var != null) {
                    kv0Var.a(o45Var);
                }
                return o45Var;
            }
        }
        final ?? obj = new Object();
        obj.b = -1L;
        ArrayList arrayList = new ArrayList();
        obj.f = arrayList;
        obj.a = str;
        obj.d = ConnectionsManager.getInstance(i).getCurrentTime();
        if (kv0Var != null) {
            arrayList.add(kv0Var);
        }
        hashMap.put(str, obj);
        Utilities.B(new wf4(this, str, (Object) obj, (byte) 12), new rfc(this) {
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
                        ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new lc((byte) 0), new nv0(cVar, obj, str2, runnable, (byte) 2), ye7.t1(i2).s3, 0);
                        return;
                    default:
                        c cVar2 = this.b;
                        o45 o45Var2 = obj;
                        String str3 = str;
                        cVar2.l0(new kv0(cVar2, o45Var2, str3, (Runnable) obj2, (byte) 12), str3);
                        return;
                }
            }
        }, new rfc(this) {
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
                        ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new lc((byte) 0), new nv0(cVar, obj, str2, runnable, (byte) 2), ye7.t1(i2).s3, 0);
                        return;
                    default:
                        c cVar2 = this.b;
                        o45 o45Var2 = obj;
                        String str3 = str;
                        cVar2.l0(new kv0(cVar2, o45Var2, str3, (Runnable) obj2, (byte) 12), str3);
                        return;
                }
            }
        });
        return null;
    }

    public final void y0(o45 o45Var) {
        if (o45Var != null) {
            ArrayList arrayList = this.J;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                u45 u45Var = (u45) obj;
                if (TextUtils.equals(u45Var.a, o45Var.a)) {
                    u45Var.c = o45Var.b;
                    boolean z = true;
                    u45Var.d = !o45Var.e;
                    byte[] bArr = o45Var.c;
                    if (bArr == null || bArr.length <= 0 || u45Var.f.f(bArr)) {
                        z = false;
                    }
                    u45Var.e = z;
                }
            }
        }
    }

    public final long z() {
        TL_wallet.WalletState walletState = this.e;
        if (!(walletState instanceof TL_wallet.TL_walletState)) {
            return 0L;
        }
        return ((TL_wallet.TL_walletState) walletState).balance;
    }

    public final void z0(TL_wallet.WalletState walletState) {
        boolean z;
        b bVar;
        if (walletState != null) {
            if (walletState instanceof TL_wallet.TL_walletState) {
                TL_wallet.WalletState walletState2 = this.e;
                if (!(walletState2 instanceof TL_wallet.TL_walletState) || ((TL_wallet.TL_walletState) walletState2).balance != ((TL_wallet.TL_walletState) walletState).balance) {
                    z = true;
                    this.e = walletState;
                    V();
                    T();
                    if (!z && (bVar = this.n) != null) {
                        bVar.g();
                        return;
                    }
                }
            }
            z = false;
            this.e = walletState;
            V();
            T();
            if (!z) {
            }
        }
    }
}
