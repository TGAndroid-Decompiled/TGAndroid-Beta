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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_toncenter_performApiRequest;
import org.telegram.tlgen.TLMethod_wallet_getExistingWaltBalance;
import org.telegram.tlgen.TLMethod_wallet_getGaslessInfo;
import org.telegram.tlgen.TLMethod_wallet_getProofChallenge;
import org.telegram.tlgen.TLMethod_wallet_getState;
import org.telegram.tlgen.TLMethod_wallet_getUserAddresses;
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
    public final g85 N;
    public final HashMap O;
    public final HashMap P;
    public final HashMap Q;
    public final HashMap R;
    public ArrayList S;
    public HashMap T;
    public final int a;
    public WalletEngine2 b;
    public y95 c;
    public String d;
    public TL_wallet.WalletState e;
    public TL_update.TL_updateWalletGaslessInfo f;
    public final pb5 g;
    public final i73 h;
    public Boolean i;
    public String j;
    public long k;
    public boolean l;
    public boolean m;
    public b n;
    public e95 o;
    public ia5 t;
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
    public final g85 C = new Runnable(this) {
        public final c b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            e95 e95Var;
            byte b = r2;
            int i = 0;
            c cVar = this.b;
            switch (b) {
                case 0:
                    cVar.m0();
                    cVar.Z();
                    return;
                case 1:
                    if ((!TextUtils.isEmpty(cVar.z) || !TextUtils.isEmpty(cVar.A)) && (e95Var = cVar.o) != null && cVar.n != null) {
                        ArrayList arrayList = e95Var.b;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList.get(i2);
                                i2++;
                                if (cVar.S((TL_wallet.nftItem) obj)) {
                                    ArrayList arrayList2 = cVar.n.b;
                                    int size2 = arrayList2.size();
                                    while (i < size2) {
                                        Object obj2 = arrayList2.get(i);
                                        i++;
                                        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                                        if (wallettransaction.incoming && cVar.S(wallettransaction.nft)) {
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    cVar.D().d();
                    cVar.J().h();
                    cVar.O();
                    int i3 = cVar.B;
                    long[] jArr = c.V;
                    if (i3 < 7) {
                        g85 g85Var = cVar.C;
                        cVar.B = i3 + 1;
                        bm.h3(g85Var, jArr[i3]);
                        return;
                    }
                    return;
                case 2:
                    ia5 ia5Var = cVar.t;
                    if (ia5Var != null && ia5Var.d) {
                        cVar.O();
                        return;
                    }
                    return;
                default:
                    int i4 = cVar.a;
                    e95 e95Var2 = cVar.o;
                    if (e95Var2 != null) {
                        e95Var2.d();
                    }
                    a9b.v(i4, false).M(znc.h(i4).e());
                    return;
            }
        }
    };
    public int D = -1;
    public int E = -1;
    public int G = 0;
    public final HashSet H = new HashSet();
    public final g85 I = new Runnable(this) {
        public final c b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            e95 e95Var;
            byte b = r2;
            int i = 0;
            c cVar = this.b;
            switch (b) {
                case 0:
                    cVar.m0();
                    cVar.Z();
                    return;
                case 1:
                    if ((!TextUtils.isEmpty(cVar.z) || !TextUtils.isEmpty(cVar.A)) && (e95Var = cVar.o) != null && cVar.n != null) {
                        ArrayList arrayList = e95Var.b;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList.get(i2);
                                i2++;
                                if (cVar.S((TL_wallet.nftItem) obj)) {
                                    ArrayList arrayList2 = cVar.n.b;
                                    int size2 = arrayList2.size();
                                    while (i < size2) {
                                        Object obj2 = arrayList2.get(i);
                                        i++;
                                        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                                        if (wallettransaction.incoming && cVar.S(wallettransaction.nft)) {
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    cVar.D().d();
                    cVar.J().h();
                    cVar.O();
                    int i3 = cVar.B;
                    long[] jArr = c.V;
                    if (i3 < 7) {
                        g85 g85Var = cVar.C;
                        cVar.B = i3 + 1;
                        bm.h3(g85Var, jArr[i3]);
                        return;
                    }
                    return;
                case 2:
                    ia5 ia5Var = cVar.t;
                    if (ia5Var != null && ia5Var.d) {
                        cVar.O();
                        return;
                    }
                    return;
                default:
                    int i4 = cVar.a;
                    e95 e95Var2 = cVar.o;
                    if (e95Var2 != null) {
                        e95Var2.d();
                    }
                    a9b.v(i4, false).M(znc.h(i4).e());
                    return;
            }
        }
    };
    public final g85 J = new Runnable(this) {
        public final c b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            e95 e95Var;
            byte b = r2;
            int i = 0;
            c cVar = this.b;
            switch (b) {
                case 0:
                    cVar.m0();
                    cVar.Z();
                    return;
                case 1:
                    if ((!TextUtils.isEmpty(cVar.z) || !TextUtils.isEmpty(cVar.A)) && (e95Var = cVar.o) != null && cVar.n != null) {
                        ArrayList arrayList = e95Var.b;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                Object obj = arrayList.get(i2);
                                i2++;
                                if (cVar.S((TL_wallet.nftItem) obj)) {
                                    ArrayList arrayList2 = cVar.n.b;
                                    int size2 = arrayList2.size();
                                    while (i < size2) {
                                        Object obj2 = arrayList2.get(i);
                                        i++;
                                        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                                        if (wallettransaction.incoming && cVar.S(wallettransaction.nft)) {
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    cVar.D().d();
                    cVar.J().h();
                    cVar.O();
                    int i3 = cVar.B;
                    long[] jArr = c.V;
                    if (i3 < 7) {
                        g85 g85Var = cVar.C;
                        cVar.B = i3 + 1;
                        bm.h3(g85Var, jArr[i3]);
                        return;
                    }
                    return;
                case 2:
                    ia5 ia5Var = cVar.t;
                    if (ia5Var != null && ia5Var.d) {
                        cVar.O();
                        return;
                    }
                    return;
                default:
                    int i4 = cVar.a;
                    e95 e95Var2 = cVar.o;
                    if (e95Var2 != null) {
                        e95Var2.d();
                    }
                    a9b.v(i4, false).M(znc.h(i4).e());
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
                e95 e95Var;
                byte b = r2;
                int i2 = 0;
                c cVar = this.b;
                switch (b) {
                    case 0:
                        cVar.m0();
                        cVar.Z();
                        return;
                    case 1:
                        if ((!TextUtils.isEmpty(cVar.z) || !TextUtils.isEmpty(cVar.A)) && (e95Var = cVar.o) != null && cVar.n != null) {
                            ArrayList arrayList2 = e95Var.b;
                            int size = arrayList2.size();
                            int i22 = 0;
                            while (true) {
                                if (i22 < size) {
                                    Object obj = arrayList2.get(i22);
                                    i22++;
                                    if (cVar.S((TL_wallet.nftItem) obj)) {
                                        ArrayList arrayList22 = cVar.n.b;
                                        int size2 = arrayList22.size();
                                        while (i2 < size2) {
                                            Object obj2 = arrayList22.get(i2);
                                            i2++;
                                            TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                                            if (wallettransaction.incoming && cVar.S(wallettransaction.nft)) {
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        cVar.D().d();
                        cVar.J().h();
                        cVar.O();
                        int i3 = cVar.B;
                        long[] jArr = c.V;
                        if (i3 < 7) {
                            g85 g85Var = cVar.C;
                            cVar.B = i3 + 1;
                            bm.h3(g85Var, jArr[i3]);
                            return;
                        }
                        return;
                    case 2:
                        ia5 ia5Var = cVar.t;
                        if (ia5Var != null && ia5Var.d) {
                            cVar.O();
                            return;
                        }
                        return;
                    default:
                        int i4 = cVar.a;
                        e95 e95Var2 = cVar.o;
                        if (e95Var2 != null) {
                            e95Var2.d();
                        }
                        a9b.v(i4, false).M(znc.h(i4).e());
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
            this.m = E().getSharedPreferences("gram_wallet", 0).getBoolean("passcode", true);
        } catch (Exception e) {
            p("failed to load prefs", e);
        }
        this.h = new i73(this);
        o0();
        n0();
        V("requesting has walt balance");
        this.F = ConnectionsManager.getInstance(this.a).sendRequestTyped(new TLMethod_wallet_getExistingWaltBalance(), new tc((byte) 0), new h85(this, (byte) 0));
        this.g = new pb5(this);
        g85 g85Var = this.N;
        Object obj = y95.g;
        synchronized (y95.class) {
            Iterator it = y95.j.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                Runnable runnable = (Runnable) weakReference.get();
                if (runnable == null) {
                    y95.j.remove(weakReference);
                } else if (runnable == g85Var) {
                    z = true;
                }
            }
            if (g85Var != null && !z) {
                y95.j.add(new WeakReference(g85Var));
            }
        }
        m0();
    }

    public static boolean A0(TL_wallet.walletTransaction wallettransaction) {
        if (!wallettransaction.pending) {
            if (wallettransaction.nft != null || (wallettransaction.peer instanceof TL_wallet.walletTransactionPeerOnchainGift)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static java.lang.String B0(java.lang.String r9) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Wallet.c.B0(java.lang.String):java.lang.String");
    }

    public static ArrayList C0(TL_wallet.walletTransaction wallettransaction) {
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

    public static boolean D0(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        if ((TextUtils.isEmpty(wallettransaction.id) || !TextUtils.equals(wallettransaction.id, wallettransaction2.id)) && !t0(wallettransaction.tx_hash, wallettransaction2.tx_hash) && !t0(wallettransaction.messageHash, wallettransaction2.messageHash)) {
            if (!wallettransaction.incoming && !wallettransaction2.incoming) {
                if (!t0(wallettransaction.gaslessMessageBodyHash, wallettransaction2.gaslessMessageBodyHash) && !t0(wallettransaction.normalMessageBodyHash, wallettransaction2.normalMessageBodyHash)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public static Context E() {
        org.telegram.ui.ActionBar.e T = LaunchActivity.T();
        if (T != null && T.getContext() != null) {
            return T.getContext();
        }
        return org.telegram.messenger.a.b;
    }

    public static String E0(String str) {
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

    public static c F(int i) {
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

    public static TL_update.TL_updateSentWalletTransaction I(TLRPC.Updates updates) {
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

    public static void N(IdentityHashMap identityHashMap, HashMap hashMap, int i, TL_wallet.walletTransaction wallettransaction, boolean z) {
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
        ArrayList C0 = C0(wallettransaction);
        int size = C0.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = C0.get(i2);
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

    public static boolean P(String str) {
        if (!"WALLET_SEND_CANCELLED".equals(str) && !"PASSCODE_FAILED".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public static void T(TL_stars.StarGift starGift, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (starGift != null && tL_starGiftUnique != null && !TLObject.hasFlag(tL_starGiftUnique.flags, 65536) && TLObject.hasFlag(starGift.flags, 65536)) {
            tL_starGiftUnique.flags |= 65536;
            tL_starGiftUnique.craft_chance_permille = starGift.craft_chance_permille;
        }
    }

    public static void V(String str) {
        zf4.b("[gram-wallet] ".concat(str));
    }

    public static boolean W(fc7 fc7Var, TL_wallet.walletTransaction wallettransaction) {
        if (fc7Var != null && fc7Var.k != null && wallettransaction != null && fc7Var.Y3()) {
            TLRPC.Message message = fc7Var.k;
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionGramTransfer) {
                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) messageAction;
                long j = wallettransaction.random_id;
                if (j == 0 || message.random_id != j) {
                    if (wallettransaction.localMessageId == 0 || fc7Var.i1() != wallettransaction.localMessageId) {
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
        String B0 = B0(str);
        if (B0 != null) {
            str2 = c + "x" + B0;
        } else {
            str2 = c + "r" + str;
        }
        arrayList.add(str2);
    }

    public static boolean b(String str, String str2) {
        String E0 = E0(str);
        String E02 = E0(str2);
        if (E0 != null && E0.equals(E02)) {
            return true;
        }
        return false;
    }

    public static byte[] h0(byte[] bArr) {
        byte[] bArr2 = new byte[215];
        Arrays.fill(bArr2, (byte) 32);
        try {
            boolean z = false;
            int i = 0;
            for (byte b : bArr) {
                if (j95.f(b)) {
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

    public static TL_wallet.WalletTransactionPeer i(TLRPC.User user, String str, String str2) {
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

    public static ob5 j0(h95 h95Var) {
        boolean z;
        JSONArray jSONArray = new JSONArray();
        List<h95> list = h95Var.g;
        if (list == null) {
            list = Collections.singletonList(h95Var);
        }
        for (h95 h95Var2 : list) {
            int i = h95Var2.e;
            byte[] bArr = h95Var2.d;
            String str = h95Var2.a;
            if (i == 3) {
                if (str.indexOf(58) >= 0) {
                    if (bArr == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    str = l0(str, z);
                }
                JSONObject put = new JSONObject().put("address", str).put("amount", Long.toString(h95Var2.b));
                byte[] bArr2 = h95Var2.c;
                if (bArr2 != null && bArr2.length > 0) {
                    put.put("payload", Base64.encodeToString(bArr2, 2));
                }
                if (bArr != null && bArr.length > 0) {
                    put.put("stateInit", Base64.encodeToString(bArr, 2));
                }
                jSONArray.put(put);
            } else {
                vi6.i("WALLET_UNSUPPORTED_SEND_MODE");
                return null;
            }
        }
        return new ob5(new JSONObject().put("messages", jSONArray));
    }

    public static ob5 k(TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        int indexOf = stargiftdepositpayload.nft_address.indexOf(58);
        String str = stargiftdepositpayload.nft_address;
        if (indexOf >= 0) {
            str = l0(str, true);
        }
        return new ob5(jSONObject.put("messages", jSONArray.put(jSONObject2.put("address", str).put("amount", Long.toString(stargiftdepositpayload.amount)).put("payload", Base64.encodeToString(stargiftdepositpayload.payload, 2)))));
    }

    public static String l0(String str, boolean z) {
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

    public static void o(String str) {
        zf4.d("[gram-wallet] ".concat(str));
    }

    public static void p(String str, Throwable th) {
        zf4.e("[gram-wallet] ".concat(str), th);
    }

    public static void q(ArrayList arrayList) {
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

    public static SpannableStringBuilder r(String str, CharSequence charSequence, int i) {
        long abs;
        String replace = charSequence.toString().replace((char) 8211, '-');
        String M0 = wi6.M0(i, null);
        if (replace.indexOf(46) < 0) {
            try {
                long parseLong = Long.parseLong(replace);
                if (parseLong >= -2147483647L && parseLong <= 2147483647L) {
                    abs = Math.abs(parseLong);
                } else {
                    abs = Math.abs(parseLong % 100) + 100;
                }
                M0 = wi6.J0((int) abs, str);
            } catch (NumberFormatException unused) {
            }
        }
        return bm.K2(M0, charSequence, "%1$s");
    }

    public static SpannableStringBuilder t(long j, boolean z) {
        return r("GramCapital", u(j, z), 2131749208);
    }

    public static boolean t0(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (TextUtils.equals(str, str2)) {
                return true;
            }
            String B0 = B0(str);
            if (B0 != null && B0.equals(B0(str2))) {
                return true;
            }
        }
        return false;
    }

    public static String u(long j, boolean z) {
        if ((j > -10000000 && j < 10000000) || z) {
            return fbb.L0(j);
        }
        DecimalFormat decimalFormat = X;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("0.##", new DecimalFormatSymbols(Locale.US));
            X = decimalFormat;
        }
        return decimalFormat.format(j / 1.0E9d);
    }

    public static String v(long j, boolean z) {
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
                return u(j, true);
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

    public static SpannableStringBuilder w(String str, float f) {
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int indexOf = str.indexOf(46);
        if (indexOf >= 0 && (i = indexOf + 1) < str.length()) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(f), i, str.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder x(long j) {
        return y(j, false);
    }

    public static byte[][] x0(byte[] bArr, SecureRandom secureRandom) {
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
        vi6.i("INVALID_MNEMONIC_BACKUP_SIZE");
        return null;
    }

    public static SpannableStringBuilder y(long j, boolean z) {
        return z(u(j, z));
    }

    public static SpannableStringBuilder z(String str) {
        return r("Grams", str, 2131749179);
    }

    public final String A() {
        TL_wallet.WalletState walletState = this.e;
        if (!(walletState instanceof TL_wallet.TL_walletState)) {
            return null;
        }
        return ((TL_wallet.TL_walletState) walletState).address;
    }

    public final c95 B(final String str, pv0 pv0Var) {
        HashMap hashMap = this.R;
        c95 c95Var = (c95) hashMap.get(str);
        int i = this.a;
        if (c95Var != null) {
            boolean z = c95Var.e;
            if (!z) {
                if (pv0Var != null) {
                    c95Var.f.add(pv0Var);
                }
                return null;
            } else if (z && ConnectionsManager.getInstance(i).getCurrentTime() < c95Var.d + 300) {
                if (pv0Var != null) {
                    pv0Var.a(c95Var);
                }
                return c95Var;
            }
        }
        final ?? obj = new Object();
        obj.b = -1L;
        ArrayList arrayList = new ArrayList();
        obj.f = arrayList;
        obj.a = str;
        obj.d = ConnectionsManager.getInstance(i).getCurrentTime();
        if (pv0Var != null) {
            arrayList.add(pv0Var);
        }
        hashMap.put(str, obj);
        Utilities.B(new ui4(this, str, (Object) obj, (byte) 11), new cqc(this) {
            public final c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj2) {
                switch (r4) {
                    case 0:
                        Runnable runnable = (Runnable) obj2;
                        TLMethod_toncenter_performApiRequest tLMethod_toncenter_performApiRequest = new TLMethod_toncenter_performApiRequest();
                        tLMethod_toncenter_performApiRequest.endpoint = "/api/v3/walletInformation";
                        StringBuilder sb = new StringBuilder("address=");
                        String str2 = str;
                        sb.append(Uri.encode(str2));
                        sb.append("&use_v2=false");
                        tLMethod_toncenter_performApiRequest.query = sb.toString();
                        c cVar = this.b;
                        int i2 = cVar.a;
                        ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_toncenter_performApiRequest, new tc((byte) 0), new sv0(cVar, obj, str2, runnable, (byte) 2), pk7.u1(i2).u3, 0);
                        return;
                    default:
                        c cVar2 = this.b;
                        c95 c95Var2 = obj;
                        String str3 = str;
                        cVar2.r0(new pv0(cVar2, c95Var2, str3, (Runnable) obj2, (byte) 12), str3);
                        return;
                }
            }
        }, new cqc(this) {
            public final c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj2) {
                switch (r4) {
                    case 0:
                        Runnable runnable = (Runnable) obj2;
                        TLMethod_toncenter_performApiRequest tLMethod_toncenter_performApiRequest = new TLMethod_toncenter_performApiRequest();
                        tLMethod_toncenter_performApiRequest.endpoint = "/api/v3/walletInformation";
                        StringBuilder sb = new StringBuilder("address=");
                        String str2 = str;
                        sb.append(Uri.encode(str2));
                        sb.append("&use_v2=false");
                        tLMethod_toncenter_performApiRequest.query = sb.toString();
                        c cVar = this.b;
                        int i2 = cVar.a;
                        ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_toncenter_performApiRequest, new tc((byte) 0), new sv0(cVar, obj, str2, runnable, (byte) 2), pk7.u1(i2).u3, 0);
                        return;
                    default:
                        c cVar2 = this.b;
                        c95 c95Var2 = obj;
                        String str3 = str;
                        cVar2.r0(new pv0(cVar2, c95Var2, str3, (Runnable) obj2, (byte) 12), str3);
                        return;
                }
            }
        });
        return null;
    }

    public final long C() {
        TL_wallet.WalletState walletState = this.e;
        if (!(walletState instanceof TL_wallet.TL_walletState)) {
            return 0L;
        }
        return ((TL_wallet.TL_walletState) walletState).balance;
    }

    public final e95 D() {
        e95 e95Var = this.o;
        if (e95Var == null) {
            e95 e95Var2 = new e95(this);
            this.o = e95Var2;
            return e95Var2;
        }
        return e95Var;
    }

    public final void F0(c95 c95Var) {
        if (c95Var != null) {
            ArrayList arrayList = this.K;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                i95 i95Var = (i95) obj;
                if (TextUtils.equals(i95Var.a, c95Var.a)) {
                    i95Var.c = c95Var.b;
                    boolean z = true;
                    i95Var.d = !c95Var.e;
                    byte[] bArr = c95Var.c;
                    if (bArr == null || bArr.length <= 0 || i95Var.f.f(bArr)) {
                        z = false;
                    }
                    i95Var.e = z;
                }
            }
        }
    }

    public final byte[] G() {
        TL_wallet.WalletState walletState = this.e;
        if (!(walletState instanceof TL_wallet.TL_walletState)) {
            return null;
        }
        return ((TL_wallet.TL_walletState) walletState).public_key;
    }

    public final void G0(TL_wallet.WalletState walletState) {
        boolean z;
        b bVar;
        if (walletState != null) {
            if (walletState instanceof TL_wallet.TL_walletState) {
                TL_wallet.WalletState walletState2 = this.e;
                if (!(walletState2 instanceof TL_wallet.TL_walletState) || ((TL_wallet.TL_walletState) walletState2).balance != ((TL_wallet.TL_walletState) walletState).balance) {
                    z = true;
                    this.e = walletState;
                    b0();
                    Z();
                    s0();
                    if (!z && (bVar = this.n) != null) {
                        bVar.h();
                        return;
                    }
                }
            }
            z = false;
            this.e = walletState;
            b0();
            Z();
            s0();
            if (!z) {
            }
        }
    }

    public final void H(boolean z, boolean z2, boolean z3, vpc vpcVar) {
        V("getSecretPhrase: whenReady...");
        H0(new kx2(this, vpcVar, z3, z, z2, (byte) 2));
    }

    public final void H0(Runnable runnable) {
        if (R()) {
            runnable.run();
            return;
        }
        this.x.add(new WeakReference(runnable));
    }

    public final b J() {
        b bVar = this.n;
        if (bVar == null) {
            b bVar2 = new b(this);
            this.n = bVar2;
            return bVar2;
        }
        return bVar;
    }

    public final boolean K() {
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

    public final boolean L() {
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

    public final void M(boolean z, boolean z2, j95 j95Var, cqc cqcVar) {
        try {
            if (!WalletEngine2.isTgWalletSecretPhrase(j95Var)) {
                cqcVar.a("WRONG_CONTRACT");
                return;
            }
        } catch (Exception unused) {
        }
        try {
            byte[] secretPhraseToPublicKey = WalletEngine2.secretPhraseToPublicKey(j95Var);
            byte[] secretPhraseToAnchorPublicKey = WalletEngine2.secretPhraseToAnchorPublicKey(j95Var);
            j95 b = j95Var.b();
            V("import wallet: requesting proof challenge");
            qb8.a(this.a, null, new sv0(this, b, cqcVar, secretPhraseToAnchorPublicKey, (byte) 3), null, null, new cx1(this, cqcVar, secretPhraseToPublicKey, b, (byte) 1), z, z2, new b64(new mn4(b, (byte) 26), (m85) null));
        } catch (Exception unused2) {
            cqcVar.a("INVALID_PHRASE");
        }
    }

    public final void O() {
        b bVar = this.n;
        if (bVar != null) {
            bVar.h();
        }
        if (this.D >= 0) {
            return;
        }
        o0();
    }

    public final boolean Q() {
        TL_update.TL_updateWalletGaslessInfo tL_updateWalletGaslessInfo = this.f;
        if (tL_updateWalletGaslessInfo != null && tL_updateWalletGaslessInfo.available && tL_updateWalletGaslessInfo.left > 0 && !TextUtils.isEmpty(tL_updateWalletGaslessInfo.relayer_address)) {
            return true;
        }
        return false;
    }

    public final boolean R() {
        if ((this.e instanceof TL_wallet.TL_walletState) && this.b != null && this.c != null) {
            return true;
        }
        return false;
    }

    public final boolean S(TL_wallet.nftItem nftitem) {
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

    public final void U() {
        if (this.T == null) {
            this.S = new ArrayList();
            this.T = new HashMap();
            try {
                Context E = E();
                JSONArray jSONArray = new JSONArray(E.getSharedPreferences("gram_wallet_topups" + this.a, 0).getString("list", "[]"));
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
                p("failed to load top-ups", e);
            }
        }
    }

    public final boolean X() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Wallet.c.X():boolean");
    }

    public final boolean Y() {
        if (this.m && !hqa.q.isEmpty()) {
            return true;
        }
        return false;
    }

    public final void Z() {
        xw7.f(this.a).k(xw7.h4, this);
    }

    public final void a0(JSONObject jSONObject) {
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
        ia5 ia5Var = this.t;
        if (ia5Var != null && TextUtils.equals(ia5Var.b, A())) {
            String optString2 = jSONObject2.optString("type");
            String str12 = "finality";
            String optString3 = jSONObject2.optString("finality");
            V("streaming " + optString2 + ", finality: " + optString3);
            if ("account_state_change".equals(optString2) && "finalized".equals(optString3) && (this.e instanceof TL_wallet.TL_walletState) && (optJSONObject = jSONObject2.optJSONObject("state")) != null) {
                try {
                    long parseLong = Long.parseLong(optJSONObject.getString("balance"));
                    if (parseLong >= 0 && ((TL_wallet.TL_walletState) this.e).balance != parseLong) {
                        V("streaming updates balance to " + parseLong);
                        this.k = System.currentTimeMillis();
                        this.l = true;
                        ((TL_wallet.TL_walletState) this.e).balance = parseLong;
                        b0();
                        Z();
                        b bVar = this.n;
                        if (bVar != null) {
                            bVar.h();
                        }
                    }
                } catch (Exception unused) {
                    o("Invalid streaming balance");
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
                            if (t0((String) hashMap3.get(str14), optString5)) {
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
                                        if (!t0(wallettransaction7.gaslessMessageBodyHash, f.gaslessMessageBodyHash) && !t0(wallettransaction7.normalMessageBodyHash, f.normalMessageBodyHash)) {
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
                                            boolean t0 = t0(wallettransaction3.gaslessMessageBodyHash, f2.gaslessMessageBodyHash);
                                            z = z4;
                                            boolean t02 = t0(wallettransaction3.normalMessageBodyHash, f2.normalMessageBodyHash);
                                            if (!wallettransaction3.incoming && (t0 || t02)) {
                                                f2.gasless = t0;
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
                                                n95 n95Var = (n95) cVar2.u.remove(wallettransaction3);
                                                if (n95Var != null) {
                                                    n95Var.c();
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
                                                if (D0(wallettransaction11, f2)) {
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
                                                if (wallettransaction12.incoming != f2.incoming || ((TextUtils.isEmpty(wallettransaction12.id) || !TextUtils.equals(wallettransaction12.id, f2.id)) && !t0(wallettransaction12.tx_hash, f2.tx_hash) && !t0(wallettransaction12.messageHash, f2.messageHash))) {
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
                                        V(m.toString());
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
                                            cVar.p0(new sv0((Object) bVar2, wallettransaction4.id, (Object) str18, (Object) str19, (byte) 7), str18);
                                        }
                                        if (wallettransaction14 == null && A0(wallettransaction4)) {
                                            g85 g85Var = cVar.J;
                                            bm.r(g85Var);
                                            bm.h3(g85Var, 300L);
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
            g85 g85Var2 = this.I;
            bm.r(g85Var2);
            bm.h3(g85Var2, 250L);
        }
    }

    public final void b0() {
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
        y95 y95Var = this.c;
        if (y95Var != null && !TextUtils.equals(y95Var.c, str)) {
            if (str == null) {
                V("received empty state, leaving wallet storage of " + this.c.c);
            } else {
                StringBuilder p = vu8.p("received new state of ", str, ", leaving wallet storage of ");
                p.append(this.c.c);
                V(p.toString());
            }
            this.c = null;
        }
        if (!TextUtils.isEmpty(str) && this.c == null) {
            V("setting up wallet storage of " + str);
            this.c = new y95(this.a, org.telegram.messenger.a.b, str);
            V("storage public keys = " + this.c.n().length);
        }
        e95 e95Var = this.o;
        if (e95Var != null && !TextUtils.equals(e95Var.e, str)) {
            e95Var.e = str;
            e95Var.b();
        }
        if (this.b != null && !TextUtils.equals(this.d, str)) {
            this.b.close();
            this.b = null;
            this.d = null;
        }
        if (!TextUtils.isEmpty(str) && bArr != null && (this.b == null || !TextUtils.equals(this.d, str))) {
            if (this.b != null) {
                V("closing wallet-engine of " + this.d);
                this.b.close();
                this.b = null;
            }
            V("creating wallet-engine for " + str);
            try {
                int i = this.a;
                this.d = str;
                this.b = new WalletEngine2(i, str, bArr);
            } catch (Exception e) {
                p("failed to create engine!", e);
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
                    bm.g3(runnable);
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
                    bm.g3(runnable2);
                }
            }
            this.y.clear();
        }
        if (!TextUtils.equals(this.M, str)) {
            m0();
        }
        g0();
    }

    public final void c(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        boolean z;
        e95 e95Var;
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
        h(wallettransaction, !wallettransaction2.failed, wallettransaction2.tx_hash);
        if (wallettransaction.nft != null && (e95Var = this.o) != null) {
            e95Var.i(wallettransaction);
            this.o.d();
        }
    }

    public final void c0(TL_update.TL_updateSentWalletTransaction tL_updateSentWalletTransaction) {
        String str = tL_updateSentWalletTransaction.msg_hash;
        if (!TextUtils.isEmpty(str) && B0(str) != null) {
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
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && t0(str2, str3)) {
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
                J().l();
                J().j();
            }
        }
    }

    public final void d(TL_wallet.walletTransaction wallettransaction, TL_update.TL_updateSentWalletTransaction tL_updateSentWalletTransaction) {
        wallettransaction.messageHash = tL_updateSentWalletTransaction.msg_hash;
        wallettransaction.gasless = tL_updateSentWalletTransaction.gasless;
        TL_wallet.walletTransaction wallettransaction2 = tL_updateSentWalletTransaction.transaction;
        if (wallettransaction2 != null) {
            c(wallettransaction, wallettransaction2);
        } else {
            g0();
        }
    }

    public final void d0(TL_update.TL_updateWalletGaslessInfo tL_updateWalletGaslessInfo) {
        this.f = tL_updateWalletGaslessInfo;
        b0();
        Z();
    }

    public final boolean e() {
        TL_wallet.WalletState walletState = this.e;
        if (!(walletState instanceof TL_wallet.TL_walletState)) {
            return false;
        }
        TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
        if (!tL_walletState.backup_enabled) {
            y95 y95Var = this.c;
            if (y95Var == null || !y95Var.f(tL_walletState.public_key)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void e0(TL_update.TL_updateWalletState tL_updateWalletState) {
        G0(tL_updateWalletState.state);
    }

    public final boolean f() {
        y95 y95Var;
        TL_wallet.WalletState walletState = this.e;
        if (!(walletState instanceof TL_wallet.TL_walletState)) {
            return false;
        }
        TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
        if (tL_walletState.backup_enabled || ((y95Var = this.c) != null && y95Var.f(tL_walletState.public_key))) {
            return false;
        }
        return true;
    }

    public final void f0() {
        y0();
        this.p.clear();
        ArrayList arrayList = this.s;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            j95 j95Var = ((a) obj).b;
            if (j95Var != null) {
                j95Var.close();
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
        g0();
        this.f = null;
        n0();
    }

    public final TL_wallet.nftItem g(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.gift_address)) {
            ArrayList arrayList = D().b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj;
                if (b(nftitem.address, tL_starGiftUnique.gift_address)) {
                    return nftitem;
                }
            }
            TL_wallet.nftItem nftitem2 = new TL_wallet.nftItem();
            nftitem2.address = tL_starGiftUnique.gift_address;
            nftitem2.owner_address = A();
            nftitem2.index = "";
            nftitem2.name = tL_starGiftUnique.title + " #" + tL_starGiftUnique.num;
            nftitem2.gift = tL_starGiftUnique;
            return nftitem2;
        }
        return null;
    }

    public final void g0() {
        boolean z;
        boolean z2;
        if (!TextUtils.equals(this.v, A())) {
            y0();
            this.v = A();
        }
        if (R() && !TextUtils.isEmpty(A())) {
            HashMap hashMap = this.u;
            ArrayList arrayList = new ArrayList(hashMap.keySet());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                if (!wallettransaction.pending || !TextUtils.equals(((n95) hashMap.get(wallettransaction)).b, wallettransaction.messageHash)) {
                    ((n95) hashMap.remove(wallettransaction)).c();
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
                    String A = A();
                    n95 n95Var = new n95(this.a, str, A, new i85(this, wallettransaction2), new i85(this, wallettransaction2));
                    hashMap.put(wallettransaction2, n95Var);
                    if (!n95Var.f && !TextUtils.isEmpty(str)) {
                        n95Var.f = true;
                        n95Var.h = 0;
                        n95Var.b();
                        if (!TextUtils.isEmpty(A)) {
                            bm.h3(n95Var.m, 8000L);
                        }
                    }
                }
            }
        } else {
            y0();
        }
        if (R() && !TextUtils.isEmpty(A()) && !this.H.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        ia5 ia5Var = this.t;
        if (ia5Var != null && ia5Var.d) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 != z || (z2 && ia5Var != null && !TextUtils.equals(ia5Var.b, A()))) {
            ia5 ia5Var2 = this.t;
            if (z) {
                if (ia5Var2 != null && !TextUtils.equals(ia5Var2.b, A())) {
                    this.t.h();
                    this.t = null;
                }
                ia5 ia5Var3 = this.t;
                if (ia5Var3 == null) {
                    ia5Var3 = new ia5(this.a, A(), this);
                    this.t = ia5Var3;
                }
                boolean z3 = ia5Var3.d;
                if (!z3) {
                    String str2 = ia5Var3.b;
                    if (!z3 && !TextUtils.isEmpty(str2)) {
                        ia5Var3.d("starting; address=" + str2);
                        ia5Var3.d = true;
                        ia5Var3.j = 0;
                        ia5Var3.e();
                        return;
                    }
                    ia5Var3.d("start ignored: running=" + ia5Var3.d + ", emptyAddress=" + TextUtils.isEmpty(str2));
                    return;
                }
                return;
            }
            if (ia5Var2 != null) {
                ia5Var2.h();
            }
            bm.r(this.I);
        }
    }

    public final void h(TL_wallet.walletTransaction wallettransaction, boolean z, String str) {
        a aVar;
        if (!wallettransaction.pending) {
            return;
        }
        b J = J();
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
                    j95 j95Var = aVar.b;
                    if (j95Var != null) {
                        j95Var.close();
                    }
                }
                arrayList.remove(aVar);
            }
        }
        cqc cqcVar = (cqc) this.q.remove(wallettransaction);
        if (cqcVar != null) {
            cqcVar.a(Boolean.valueOf(z));
        }
        V("completed pending transaction: msg_hash=" + wallettransaction.messageHash + ", body_hash=" + wallettransaction.gaslessMessageBodyHash + ", transaction_id=" + wallettransaction.id + ", tx_hash=" + wallettransaction.tx_hash + ", success=" + z);
        J.l();
        J.j();
        g0();
    }

    public final TL_wallet.nftItem i0(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return null;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
        ArrayList arrayList = D().b;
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

    public final void j(TLRPC.User user, TL_wallet.nftItem nftitem, TL_stars.starGiftDepositPayload stargiftdepositpayload, cqc cqcVar, cqc cqcVar2) {
        String message;
        nx1 nx1Var;
        try {
            int indexOf = stargiftdepositpayload.nft_address.indexOf(58);
            String str = stargiftdepositpayload.nft_address;
            if (indexOf >= 0) {
                str = l0(str, true);
            }
            String str2 = str;
            ob5 k = k(stargiftdepositpayload);
            if (cqcVar2 == null) {
                nx1Var = null;
            } else {
                nx1Var = new nx1(this, cqcVar2, (byte) 29);
            }
            v0(user, str2, 0L, null, null, nftitem, null, cqcVar, nx1Var, k, null, null);
        } catch (Exception e) {
            p("depositNFT: invalid payload", e);
            if (e.getMessage() == null) {
                message = "NULL_ERROR";
            } else {
                message = e.getMessage();
            }
            cqcVar.a(message);
        }
    }

    public final void k0(j95 j95Var, boolean z, vpc vpcVar) {
        j95 b = j95Var.b();
        V("requesting proof challenge");
        ConnectionsManager.getInstance(this.a).sendRequestTyped(new TLMethod_wallet_getProofChallenge(), new tc((byte) 0), new u85(this, b, vpcVar, z, (byte) 0));
    }

    public final Runnable l(TL_stars.starGiftDepositPayload stargiftdepositpayload, vpc vpcVar) {
        try {
            boolean[] zArr = new boolean[1];
            H0(new o85(this, zArr, vpcVar, k(stargiftdepositpayload), (byte) 1));
            return new sn1(zArr, (byte) 4);
        } catch (Exception e) {
            p("emulateDepositNFT: invalid payload", e);
            bm.g3(new n85(vpcVar, e, (byte) 1));
            return new vc((byte) 10);
        }
    }

    public final Runnable m(h95 h95Var, vpc vpcVar) {
        try {
            boolean[] zArr = new boolean[1];
            H0(new o85(this, zArr, vpcVar, j0(h95Var), (byte) 0));
            return new sn1(zArr, (byte) 3);
        } catch (Exception e) {
            p("emulatePreparedMessage: invalid message", e);
            bm.g3(new n85(vpcVar, e, (byte) 0));
            return new vc((byte) 10);
        }
    }

    public final void m0() {
        int i;
        this.M = A();
        ArrayList o = y95.o(org.telegram.messenger.a.b, znc.h(this.a).e());
        o.remove(this.M);
        HashMap hashMap = new HashMap();
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            i95 i95Var = (i95) obj;
            hashMap.put(i95Var.a, i95Var);
        }
        this.K.clear();
        int size2 = o.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = o.get(i3);
            i3++;
            String str = (String) obj2;
            i95 i95Var2 = (i95) hashMap.get(str);
            if (i95Var2 == null) {
                i95Var2 = new i95(new y95(this.a, org.telegram.messenger.a.b, str));
            }
            y95 y95Var = i95Var2.f;
            synchronized (y95.g) {
                try {
                    i = y95Var.s().a;
                } catch (Exception e) {
                    y95Var.m(e);
                    i = 0;
                }
            }
            i95Var2.b = i;
            this.K.add(i95Var2);
            B(str, null);
            F0((c95) this.R.get(str));
        }
        Collections.sort(this.K, new t23((byte) 24));
    }

    public final mn4 n(String str, long j, String str2, byte[] bArr, vpc vpcVar) {
        z85 z85Var = new z85(this, str, j, str2, bArr, vpcVar);
        H0(z85Var);
        return new mn4(z85Var, (byte) 25);
    }

    public final void n0() {
        V("requesting gasless info");
        this.E = ConnectionsManager.getInstance(this.a).sendRequestTyped(new TLMethod_wallet_getGaslessInfo(), new tc((byte) 0), new h85(this, (byte) 2));
    }

    public final void o0() {
        V("requesting state");
        this.D = ConnectionsManager.getInstance(this.a).sendRequestTyped(new TLMethod_wallet_getState(), new tc((byte) 0), new h85(this, (byte) 1));
    }

    public final void p0(vpc vpcVar, String str) {
        if (str == null) {
            vpcVar.a(null, null);
            return;
        }
        HashMap hashMap = this.Q;
        if (hashMap.containsKey(str)) {
            vpcVar.a((TL_wallet.walletUserAddress) hashMap.get(str), null);
            return;
        }
        TLMethod_wallet_getUserAddresses tLMethod_wallet_getUserAddresses = new TLMethod_wallet_getUserAddresses();
        tLMethod_wallet_getUserAddresses.addresses.add(str);
        ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod_wallet_getUserAddresses, new tc((byte) 0), new p(this, str, vpcVar, (byte) 12));
    }

    public final void q0(TLRPC.User user, vpc vpcVar) {
        if (user == null) {
            vpcVar.a(null, null);
            return;
        }
        Long valueOf = Long.valueOf(user.id);
        HashMap hashMap = this.P;
        if (hashMap.containsKey(valueOf)) {
            vpcVar.a((TL_wallet.walletUserAddress) hashMap.get(Long.valueOf(user.id)), null);
            return;
        }
        TLMethod_wallet_getUserAddresses tLMethod_wallet_getUserAddresses = new TLMethod_wallet_getUserAddresses();
        tLMethod_wallet_getUserAddresses.force = true;
        ArrayList<TLRPC.InputUser> arrayList = tLMethod_wallet_getUserAddresses.id;
        int i = this.a;
        arrayList.add(pk7.u1(i).s1(user));
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_wallet_getUserAddresses, new tc((byte) 0), new p(this, vpcVar, user, (byte) 13));
    }

    public final void r0(cqc cqcVar, String str) {
        JSONObject jSONObject;
        TLMethod_toncenter_performApiRequest tLMethod_toncenter_performApiRequest = new TLMethod_toncenter_performApiRequest();
        tLMethod_toncenter_performApiRequest.post = true;
        tLMethod_toncenter_performApiRequest.endpoint = "/api/v2/runGetMethod";
        JSONArray jSONArray = new JSONArray();
        boolean z = vw0.R0;
        try {
            jSONObject = new JSONObject();
            jSONObject.put("address", str);
            jSONObject.put("method", "get_public_key");
            jSONObject.put("stack", jSONArray);
        } catch (Exception unused) {
            jSONObject = null;
        }
        tLMethod_toncenter_performApiRequest.payload = jSONObject.toString();
        int i = this.a;
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_toncenter_performApiRequest, new tc((byte) 0), new xg2(this, str, cqcVar), pk7.u1(i).u3, 0);
    }

    public final CharSequence s(long j, boolean z) {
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
                double d2 = d * pk7.u1(this.a).n4.k.i;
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
                    p = ho4.p(g, str, format);
                } else {
                    p = ho4.p(format, str, g);
                }
                if (z5) {
                    p = "-".concat(p);
                }
                int indexOf = p.indexOf(8387);
                if (indexOf >= 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(p);
                    spannableStringBuilder.setSpan(new vkc(bm.r1("fonts/gram.ttf")), indexOf, indexOf + 1, 33);
                    return spannableStringBuilder;
                }
                return p;
            }
        }
        return "";
    }

    public final void s0() {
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

    public final void u0(TLRPC.User user, String str, long j, String str2, byte[] bArr, TL_wallet.nftItem nftitem, String str3, cqc cqcVar, cqc cqcVar2) {
        v0(user, str, j, str2, bArr, nftitem, str3, cqcVar, cqcVar2, null, null, null);
    }

    public final void v0(TLRPC.User user, String str, long j, String str2, byte[] bArr, TL_wallet.nftItem nftitem, String str3, cqc cqcVar, cqc cqcVar2, ob5 ob5Var, ob5 ob5Var2, h95 h95Var) {
        String A = A();
        V("send to " + str + ", amount " + j + ", when ready...");
        H0(new j85(this, str, cqcVar, nftitem, A, str2, bArr, j, h95Var, ob5Var, user, str3, cqcVar2, ob5Var2, (byte) 0));
    }

    public final void w0(h95 h95Var, cqc cqcVar, cqc cqcVar2, Runnable runnable) {
        String message;
        ob5 j0;
        try {
            ob5 j02 = j0(h95Var);
            String str = ((nb5) j02.b.get(0)).a;
            h95 h95Var2 = h95Var.f;
            if (h95Var2 != null) {
                try {
                    j0 = j0(h95Var2);
                } catch (Exception e) {
                    p("sendPreparedMessage: invalid gasless message, sending the normal one", e);
                }
                v0(null, str, h95Var.b, null, null, null, null, cqcVar, new rd(this, cqcVar2, runnable, (byte) 20), j02, j0, h95Var);
            }
            j0 = null;
            v0(null, str, h95Var.b, null, null, null, null, cqcVar, new rd(this, cqcVar2, runnable, (byte) 20), j02, j0, h95Var);
        } catch (Exception e2) {
            p("sendPreparedMessage: invalid message", e2);
            if (e2.getMessage() == null) {
                message = "NULL_ERROR";
            } else {
                message = e2.getMessage();
            }
            cqcVar.a(message);
        }
    }

    public final void y0() {
        HashMap hashMap = this.u;
        for (n95 n95Var : hashMap.values()) {
            n95Var.c();
        }
        hashMap.clear();
    }

    public final void z0(ArrayList arrayList) {
        TL_stars.StarGift starGift;
        if (!arrayList.isEmpty()) {
            U();
            if (!this.T.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) arrayList.get(i);
                    if (wallettransaction != null && !wallettransaction.incoming && !TextUtils.isEmpty(wallettransaction.comment) && (wallettransaction.peer instanceof TL_wallet.walletTransactionPeerAddress) && (starGift = (TL_stars.StarGift) this.T.get(wallettransaction.comment)) != null) {
                        TL_wallet.walletTransactionPeerOnchainGift wallettransactionpeeronchaingift = new TL_wallet.walletTransactionPeerOnchainGift();
                        wallettransactionpeeronchaingift.action = new TL_wallet.walletOnchainGiftActionBuy();
                        wallettransaction.peer = wallettransactionpeeronchaingift;
                        wallettransaction.nft = i0(starGift);
                        wallettransaction.amount = -Math.abs(wallettransaction.amount);
                    }
                }
            }
        }
    }
}
