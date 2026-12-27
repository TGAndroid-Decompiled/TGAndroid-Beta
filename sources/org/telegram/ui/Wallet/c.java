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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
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
    public final od5 N;
    public final HashMap O;
    public final HashMap P;
    public final HashMap Q;
    public final HashMap R;
    public ArrayList S;
    public HashMap T;
    public final int a;
    public WalletEngine2 b;
    public hf5 c;
    public String d;
    public TL_wallet.WalletState e;
    public ufc f;
    public final wg5 g;
    public final l93 h;
    public Boolean i;
    public String j;
    public long k;
    public boolean l;
    public boolean m;
    public b n;
    public me5 o;
    public rf5 t;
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
    public final od5 C = new Runnable(this) {
        public final c b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            me5 me5Var;
            byte b = r2;
            int i = 0;
            c cVar = this.b;
            switch (b) {
                case 0:
                    cVar.m0();
                    cVar.Z();
                    return;
                case 1:
                    if ((!TextUtils.isEmpty(cVar.z) || !TextUtils.isEmpty(cVar.A)) && (me5Var = cVar.o) != null && cVar.n != null) {
                        ArrayList arrayList = me5Var.b;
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
                        od5 od5Var = cVar.C;
                        cVar.B = i3 + 1;
                        an.i3(od5Var, jArr[i3]);
                        return;
                    }
                    return;
                case 2:
                    rf5 rf5Var = cVar.t;
                    if (rf5Var != null && rf5Var.d) {
                        cVar.O();
                        return;
                    }
                    return;
                default:
                    int i4 = cVar.a;
                    me5 me5Var2 = cVar.o;
                    if (me5Var2 != null) {
                        me5Var2.d();
                    }
                    sgb.v(i4, false).M(mfe.h(i4).e());
                    return;
            }
        }
    };
    public int D = -1;
    public int E = -1;
    public int G = 0;
    public final HashSet H = new HashSet();
    public final od5 I = new Runnable(this) {
        public final c b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            me5 me5Var;
            byte b = r2;
            int i = 0;
            c cVar = this.b;
            switch (b) {
                case 0:
                    cVar.m0();
                    cVar.Z();
                    return;
                case 1:
                    if ((!TextUtils.isEmpty(cVar.z) || !TextUtils.isEmpty(cVar.A)) && (me5Var = cVar.o) != null && cVar.n != null) {
                        ArrayList arrayList = me5Var.b;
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
                        od5 od5Var = cVar.C;
                        cVar.B = i3 + 1;
                        an.i3(od5Var, jArr[i3]);
                        return;
                    }
                    return;
                case 2:
                    rf5 rf5Var = cVar.t;
                    if (rf5Var != null && rf5Var.d) {
                        cVar.O();
                        return;
                    }
                    return;
                default:
                    int i4 = cVar.a;
                    me5 me5Var2 = cVar.o;
                    if (me5Var2 != null) {
                        me5Var2.d();
                    }
                    sgb.v(i4, false).M(mfe.h(i4).e());
                    return;
            }
        }
    };
    public final od5 J = new Runnable(this) {
        public final c b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            me5 me5Var;
            byte b = r2;
            int i = 0;
            c cVar = this.b;
            switch (b) {
                case 0:
                    cVar.m0();
                    cVar.Z();
                    return;
                case 1:
                    if ((!TextUtils.isEmpty(cVar.z) || !TextUtils.isEmpty(cVar.A)) && (me5Var = cVar.o) != null && cVar.n != null) {
                        ArrayList arrayList = me5Var.b;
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
                        od5 od5Var = cVar.C;
                        cVar.B = i3 + 1;
                        an.i3(od5Var, jArr[i3]);
                        return;
                    }
                    return;
                case 2:
                    rf5 rf5Var = cVar.t;
                    if (rf5Var != null && rf5Var.d) {
                        cVar.O();
                        return;
                    }
                    return;
                default:
                    int i4 = cVar.a;
                    me5 me5Var2 = cVar.o;
                    if (me5Var2 != null) {
                        me5Var2.d();
                    }
                    sgb.v(i4, false).M(mfe.h(i4).e());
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
                me5 me5Var;
                byte b = r2;
                int i2 = 0;
                c cVar = this.b;
                switch (b) {
                    case 0:
                        cVar.m0();
                        cVar.Z();
                        return;
                    case 1:
                        if ((!TextUtils.isEmpty(cVar.z) || !TextUtils.isEmpty(cVar.A)) && (me5Var = cVar.o) != null && cVar.n != null) {
                            ArrayList arrayList2 = me5Var.b;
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
                            od5 od5Var = cVar.C;
                            cVar.B = i3 + 1;
                            an.i3(od5Var, jArr[i3]);
                            return;
                        }
                        return;
                    case 2:
                        rf5 rf5Var = cVar.t;
                        if (rf5Var != null && rf5Var.d) {
                            cVar.O();
                            return;
                        }
                        return;
                    default:
                        int i4 = cVar.a;
                        me5 me5Var2 = cVar.o;
                        if (me5Var2 != null) {
                            me5Var2.d();
                        }
                        sgb.v(i4, false).M(mfe.h(i4).e());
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
        this.h = new l93(this);
        o0();
        n0();
        V("requesting has walt balance");
        this.F = ConnectionsManager.getInstance(this.a).sendRequestTyped(new asc((byte) 28), new oc((byte) 0), new pd5(this, (byte) 0));
        this.g = new wg5(this);
        od5 od5Var = this.N;
        Object obj = hf5.g;
        synchronized (hf5.class) {
            Iterator it = hf5.j.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                Runnable runnable = (Runnable) weakReference.get();
                if (runnable == null) {
                    hf5.j.remove(weakReference);
                } else if (runnable == od5Var) {
                    z = true;
                }
            }
            if (od5Var != null && !z) {
                hf5.j.add(new WeakReference(od5Var));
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

    public static yec I(TLRPC.Updates updates) {
        if (updates != null) {
            x9c x9cVar = updates.update;
            if (x9cVar instanceof yec) {
                return (yec) x9cVar;
            }
            ArrayList<x9c> arrayList = updates.updates;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                x9c x9cVar2 = arrayList.get(i);
                i++;
                x9c x9cVar3 = x9cVar2;
                if (x9cVar3 instanceof yec) {
                    return (yec) x9cVar3;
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
        mk4.b("[gram-wallet] ".concat(str));
    }

    public static boolean W(vh7 vh7Var, TL_wallet.walletTransaction wallettransaction) {
        if (vh7Var != null && vh7Var.k != null && wallettransaction != null && vh7Var.a4()) {
            TLRPC.Message message = vh7Var.k;
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionGramTransfer) {
                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) messageAction;
                long j = wallettransaction.random_id;
                if (j == 0 || message.random_id != j) {
                    if (wallettransaction.localMessageId == 0 || vh7Var.i1() != wallettransaction.localMessageId) {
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
                if (re5.f(b)) {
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

    public static vg5 j0(pe5 pe5Var) {
        boolean z;
        JSONArray jSONArray = new JSONArray();
        List<pe5> list = pe5Var.g;
        if (list == null) {
            list = Collections.singletonList(pe5Var);
        }
        for (pe5 pe5Var2 : list) {
            int i = pe5Var2.e;
            byte[] bArr = pe5Var2.d;
            String str = pe5Var2.a;
            if (i == 3) {
                if (str.indexOf(58) >= 0) {
                    if (bArr == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    str = l0(str, z);
                }
                JSONObject put = new JSONObject().put("address", str).put("amount", Long.toString(pe5Var2.b));
                byte[] bArr2 = pe5Var2.c;
                if (bArr2 != null && bArr2.length > 0) {
                    put.put("payload", Base64.encodeToString(bArr2, 2));
                }
                if (bArr != null && bArr.length > 0) {
                    put.put("stateInit", Base64.encodeToString(bArr, 2));
                }
                jSONArray.put(put);
            } else {
                po6.j("WALLET_UNSUPPORTED_SEND_MODE");
                return null;
            }
        }
        return new vg5(new JSONObject().put("messages", jSONArray));
    }

    public static vg5 k(qoc qocVar) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        int indexOf = qocVar.nft_address.indexOf(58);
        String str = qocVar.nft_address;
        if (indexOf >= 0) {
            str = l0(str, true);
        }
        return new vg5(jSONObject.put("messages", jSONArray.put(jSONObject2.put("address", str).put("amount", Long.toString(qocVar.amount)).put("payload", Base64.encodeToString(qocVar.payload, 2)))));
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
        mk4.d("[gram-wallet] ".concat(str));
    }

    public static void p(String str, Throwable th) {
        mk4.e("[gram-wallet] ".concat(str), th);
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
        String M0 = qo6.M0(i, null);
        if (replace.indexOf(46) < 0) {
            try {
                long parseLong = Long.parseLong(replace);
                if (parseLong >= -2147483647L && parseLong <= 2147483647L) {
                    abs = Math.abs(parseLong);
                } else {
                    abs = Math.abs(parseLong % 100) + 100;
                }
                M0 = qo6.J0((int) abs, str);
            } catch (NumberFormatException unused) {
            }
        }
        return an.L2(M0, charSequence, "%1$s");
    }

    public static SpannableStringBuilder t(long j, boolean z) {
        return r("GramCapital", u(j, z), 2131749178);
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
            return wib.S0(j);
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
        po6.j("INVALID_MNEMONIC_BACKUP_SIZE");
        return null;
    }

    public static SpannableStringBuilder y(long j, boolean z) {
        return z(u(j, z));
    }

    public static SpannableStringBuilder z(String str) {
        return r("Grams", str, 2131749149);
    }

    public final String A() {
        TL_wallet.WalletState walletState = this.e;
        if (!(walletState instanceof TL_wallet.TL_walletState)) {
            return null;
        }
        return ((TL_wallet.TL_walletState) walletState).address;
    }

    public final ke5 B(final String str, bx0 bx0Var) {
        HashMap hashMap = this.R;
        ke5 ke5Var = (ke5) hashMap.get(str);
        int i = this.a;
        if (ke5Var != null) {
            boolean z = ke5Var.e;
            if (!z) {
                if (bx0Var != null) {
                    ke5Var.f.add(bx0Var);
                }
                return null;
            } else if (z && ConnectionsManager.getInstance(i).getCurrentTime() < ke5Var.d + 300) {
                if (bx0Var != null) {
                    bx0Var.a(ke5Var);
                }
                return ke5Var;
            }
        }
        final ?? obj = new Object();
        obj.b = -1L;
        ArrayList arrayList = new ArrayList();
        obj.f = arrayList;
        obj.a = str;
        obj.d = ConnectionsManager.getInstance(i).getCurrentTime();
        if (bx0Var != null) {
            arrayList.add(bx0Var);
        }
        hashMap.put(str, obj);
        Utilities.B(new jn4(this, str, (Object) obj, (byte) 12), new qhe(this) {
            public final c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj2) {
                switch (r4) {
                    case 0:
                        Runnable runnable = (Runnable) obj2;
                        ?? tLMethod = new TLMethod();
                        tLMethod.endpoint = "/api/v3/walletInformation";
                        StringBuilder sb = new StringBuilder("address=");
                        String str2 = str;
                        sb.append(Uri.encode(str2));
                        sb.append("&use_v2=false");
                        tLMethod.query = sb.toString();
                        c cVar = this.b;
                        int i2 = cVar.a;
                        ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod, new oc((byte) 0), new ex0(cVar, obj, str2, runnable, (byte) 2), kq7.w1(i2).x3, 0);
                        return;
                    default:
                        c cVar2 = this.b;
                        ke5 ke5Var2 = obj;
                        String str3 = str;
                        cVar2.r0(new bx0(cVar2, ke5Var2, str3, (Runnable) obj2, (byte) 12), str3);
                        return;
                }
            }
        }, new qhe(this) {
            public final c b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj2) {
                switch (r4) {
                    case 0:
                        Runnable runnable = (Runnable) obj2;
                        ?? tLMethod = new TLMethod();
                        tLMethod.endpoint = "/api/v3/walletInformation";
                        StringBuilder sb = new StringBuilder("address=");
                        String str2 = str;
                        sb.append(Uri.encode(str2));
                        sb.append("&use_v2=false");
                        tLMethod.query = sb.toString();
                        c cVar = this.b;
                        int i2 = cVar.a;
                        ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod, new oc((byte) 0), new ex0(cVar, obj, str2, runnable, (byte) 2), kq7.w1(i2).x3, 0);
                        return;
                    default:
                        c cVar2 = this.b;
                        ke5 ke5Var2 = obj;
                        String str3 = str;
                        cVar2.r0(new bx0(cVar2, ke5Var2, str3, (Runnable) obj2, (byte) 12), str3);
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

    public final me5 D() {
        me5 me5Var = this.o;
        if (me5Var == null) {
            me5 me5Var2 = new me5(this);
            this.o = me5Var2;
            return me5Var2;
        }
        return me5Var;
    }

    public final void F0(ke5 ke5Var) {
        if (ke5Var != null) {
            ArrayList arrayList = this.K;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                qe5 qe5Var = (qe5) obj;
                if (TextUtils.equals(qe5Var.a, ke5Var.a)) {
                    qe5Var.c = ke5Var.b;
                    boolean z = true;
                    qe5Var.d = !ke5Var.e;
                    byte[] bArr = ke5Var.c;
                    if (bArr == null || bArr.length <= 0 || qe5Var.f.f(bArr)) {
                        z = false;
                    }
                    qe5Var.e = z;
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

    public final void H(boolean z, boolean z2, boolean z3, jhe jheVar) {
        V("getSecretPhrase: whenReady...");
        H0(new mz2(this, jheVar, z3, z, z2, (byte) 2));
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

    public final void M(boolean z, boolean z2, re5 re5Var, qhe qheVar) {
        try {
            if (!WalletEngine2.isTgWalletSecretPhrase(re5Var)) {
                qheVar.a("WRONG_CONTRACT");
                return;
            }
        } catch (Exception unused) {
        }
        try {
            byte[] secretPhraseToPublicKey = WalletEngine2.secretPhraseToPublicKey(re5Var);
            byte[] secretPhraseToAnchorPublicKey = WalletEngine2.secretPhraseToAnchorPublicKey(re5Var);
            re5 b = re5Var.b();
            V("import wallet: requesting proof challenge");
            zh8.a(this.a, null, new ex0(this, b, qheVar, secretPhraseToAnchorPublicKey, (byte) 3), null, null, new yy1(this, qheVar, secretPhraseToPublicKey, b, (byte) 1), z, z2, new x94(new lb5(b, (byte) 2), (ud5) null));
        } catch (Exception unused2) {
            qheVar.a("INVALID_PHRASE");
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
        ufc ufcVar = this.f;
        if (ufcVar != null && ufcVar.available && ufcVar.left > 0 && !TextUtils.isEmpty(ufcVar.relayer_address)) {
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
        if (this.m && !pxa.q.isEmpty()) {
            return true;
        }
        return false;
    }

    public final void Z() {
        e38.f(this.a).k(e38.i4, this);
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
        rf5 rf5Var = this.t;
        if (rf5Var != null && TextUtils.equals(rf5Var.b, A())) {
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
                                                ve5 ve5Var = (ve5) cVar2.u.remove(wallettransaction3);
                                                if (ve5Var != null) {
                                                    ve5Var.c();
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
                                        StringBuilder l = w50.l("stream inserted ", k);
                                        String str17 = wallettransaction4.id;
                                        if (str17 != null && !TextUtils.equals(str17, k)) {
                                            str10 = " as " + wallettransaction4.id;
                                        } else {
                                            str10 = "";
                                        }
                                        l.append(str10);
                                        V(l.toString());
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
                                            cVar.p0(new ex0((Object) bVar2, wallettransaction4.id, (Object) str18, (Object) str19, (byte) 7), str18);
                                        }
                                        if (wallettransaction14 == null && A0(wallettransaction4)) {
                                            od5 od5Var = cVar.J;
                                            an.r(od5Var);
                                            an.i3(od5Var, 300L);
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
            od5 od5Var2 = this.I;
            an.r(od5Var2);
            an.i3(od5Var2, 250L);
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
        hf5 hf5Var = this.c;
        if (hf5Var != null && !TextUtils.equals(hf5Var.c, str)) {
            if (str == null) {
                V("received empty state, leaving wallet storage of " + this.c.c);
            } else {
                StringBuilder p = g19.p("received new state of ", str, ", leaving wallet storage of ");
                p.append(this.c.c);
                V(p.toString());
            }
            this.c = null;
        }
        if (!TextUtils.isEmpty(str) && this.c == null) {
            V("setting up wallet storage of " + str);
            this.c = new hf5(this.a, org.telegram.messenger.a.b, str);
            V("storage public keys = " + this.c.n().length);
        }
        me5 me5Var = this.o;
        if (me5Var != null && !TextUtils.equals(me5Var.e, str)) {
            me5Var.e = str;
            me5Var.b();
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
                    an.h3(runnable);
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
                    an.h3(runnable2);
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
        me5 me5Var;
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
        if (wallettransaction.nft != null && (me5Var = this.o) != null) {
            me5Var.i(wallettransaction);
            this.o.d();
        }
    }

    public final void c0(yec yecVar) {
        String str = yecVar.msg_hash;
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
                String str3 = yecVar.msg_hash;
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && t0(str2, str3)) {
                    d(wallettransaction, yecVar);
                    return;
                }
            }
            TL_wallet.walletTransaction wallettransaction2 = yecVar.transaction;
            if (wallettransaction2 != null) {
                wallettransaction2.messageHash = yecVar.msg_hash;
                wallettransaction2.gasless = yecVar.gasless;
                wallettransaction2.pending = false;
                arrayList.add(0, wallettransaction2);
                J().l();
                J().j();
            }
        }
    }

    public final void d(TL_wallet.walletTransaction wallettransaction, yec yecVar) {
        wallettransaction.messageHash = yecVar.msg_hash;
        wallettransaction.gasless = yecVar.gasless;
        TL_wallet.walletTransaction wallettransaction2 = yecVar.transaction;
        if (wallettransaction2 != null) {
            c(wallettransaction, wallettransaction2);
        } else {
            g0();
        }
    }

    public final void d0(ufc ufcVar) {
        this.f = ufcVar;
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
            hf5 hf5Var = this.c;
            if (hf5Var == null || !hf5Var.f(tL_walletState.public_key)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void e0(vfc vfcVar) {
        G0(vfcVar.state);
    }

    public final boolean f() {
        hf5 hf5Var;
        TL_wallet.WalletState walletState = this.e;
        if (!(walletState instanceof TL_wallet.TL_walletState)) {
            return false;
        }
        TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) walletState;
        if (tL_walletState.backup_enabled || ((hf5Var = this.c) != null && hf5Var.f(tL_walletState.public_key))) {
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
            re5 re5Var = ((a) obj).b;
            if (re5Var != null) {
                re5Var.close();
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
                if (!wallettransaction.pending || !TextUtils.equals(((ve5) hashMap.get(wallettransaction)).b, wallettransaction.messageHash)) {
                    ((ve5) hashMap.remove(wallettransaction)).c();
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
                    ve5 ve5Var = new ve5(this.a, str, A, new qd5(this, wallettransaction2), new qd5(this, wallettransaction2));
                    hashMap.put(wallettransaction2, ve5Var);
                    if (!ve5Var.f && !TextUtils.isEmpty(str)) {
                        ve5Var.f = true;
                        ve5Var.h = 0;
                        ve5Var.b();
                        if (!TextUtils.isEmpty(A)) {
                            an.i3(ve5Var.m, 8000L);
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
        rf5 rf5Var = this.t;
        if (rf5Var != null && rf5Var.d) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 != z || (z2 && rf5Var != null && !TextUtils.equals(rf5Var.b, A()))) {
            rf5 rf5Var2 = this.t;
            if (z) {
                if (rf5Var2 != null && !TextUtils.equals(rf5Var2.b, A())) {
                    this.t.h();
                    this.t = null;
                }
                rf5 rf5Var3 = this.t;
                if (rf5Var3 == null) {
                    rf5Var3 = new rf5(this.a, A(), this);
                    this.t = rf5Var3;
                }
                boolean z3 = rf5Var3.d;
                if (!z3) {
                    String str2 = rf5Var3.b;
                    if (!z3 && !TextUtils.isEmpty(str2)) {
                        rf5Var3.d("starting; address=" + str2);
                        rf5Var3.d = true;
                        rf5Var3.j = 0;
                        rf5Var3.e();
                        return;
                    }
                    rf5Var3.d("start ignored: running=" + rf5Var3.d + ", emptyAddress=" + TextUtils.isEmpty(str2));
                    return;
                }
                return;
            }
            if (rf5Var2 != null) {
                rf5Var2.h();
            }
            an.r(this.I);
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
                    re5 re5Var = aVar.b;
                    if (re5Var != null) {
                        re5Var.close();
                    }
                }
                arrayList.remove(aVar);
            }
        }
        qhe qheVar = (qhe) this.q.remove(wallettransaction);
        if (qheVar != null) {
            qheVar.a(Boolean.valueOf(z));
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

    public final void j(TLRPC.User user, TL_wallet.nftItem nftitem, qoc qocVar, qhe qheVar, qhe qheVar2) {
        String message;
        ee5 ee5Var;
        try {
            int indexOf = qocVar.nft_address.indexOf(58);
            String str = qocVar.nft_address;
            if (indexOf >= 0) {
                str = l0(str, true);
            }
            String str2 = str;
            vg5 k = k(qocVar);
            if (qheVar2 == null) {
                ee5Var = null;
            } else {
                ee5Var = new ee5(this, qheVar2, (byte) 0);
            }
            v0(user, str2, 0L, null, null, nftitem, null, qheVar, ee5Var, k, null, null);
        } catch (Exception e) {
            p("depositNFT: invalid payload", e);
            if (e.getMessage() == null) {
                message = "NULL_ERROR";
            } else {
                message = e.getMessage();
            }
            qheVar.a(message);
        }
    }

    public final void k0(re5 re5Var, boolean z, jhe jheVar) {
        re5 b = re5Var.b();
        V("requesting proof challenge");
        ConnectionsManager.getInstance(this.a).sendRequestTyped(new skd((byte) 1), new oc((byte) 0), new ce5(this, b, jheVar, z, (byte) 0));
    }

    public final Runnable l(qoc qocVar, jhe jheVar) {
        try {
            boolean[] zArr = new boolean[1];
            H0(new wd5(this, zArr, jheVar, k(qocVar), (byte) 1));
            return new jp1(zArr, (byte) 4);
        } catch (Exception e) {
            p("emulateDepositNFT: invalid payload", e);
            an.h3(new vd5(jheVar, e, (byte) 1));
            return new wd((byte) 10);
        }
    }

    public final Runnable m(pe5 pe5Var, jhe jheVar) {
        try {
            boolean[] zArr = new boolean[1];
            H0(new wd5(this, zArr, jheVar, j0(pe5Var), (byte) 0));
            return new jp1(zArr, (byte) 3);
        } catch (Exception e) {
            p("emulatePreparedMessage: invalid message", e);
            an.h3(new vd5(jheVar, e, (byte) 0));
            return new wd((byte) 10);
        }
    }

    public final void m0() {
        int i;
        this.M = A();
        ArrayList o = hf5.o(org.telegram.messenger.a.b, mfe.h(this.a).e());
        o.remove(this.M);
        HashMap hashMap = new HashMap();
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            qe5 qe5Var = (qe5) obj;
            hashMap.put(qe5Var.a, qe5Var);
        }
        this.K.clear();
        int size2 = o.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = o.get(i3);
            i3++;
            String str = (String) obj2;
            qe5 qe5Var2 = (qe5) hashMap.get(str);
            if (qe5Var2 == null) {
                qe5Var2 = new qe5(new hf5(this.a, org.telegram.messenger.a.b, str));
            }
            hf5 hf5Var = qe5Var2.f;
            synchronized (hf5.g) {
                try {
                    i = hf5Var.s().a;
                } catch (Exception e) {
                    hf5Var.m(e);
                    i = 0;
                }
            }
            qe5Var2.b = i;
            this.K.add(qe5Var2);
            B(str, null);
            F0((ke5) this.R.get(str));
        }
        Collections.sort(this.K, new v43((byte) 24));
    }

    public final lb5 n(String str, long j, String str2, byte[] bArr, jhe jheVar) {
        he5 he5Var = new he5(this, str, j, str2, bArr, jheVar);
        H0(he5Var);
        return new lb5(he5Var, (byte) 1);
    }

    public final void n0() {
        V("requesting gasless info");
        this.E = ConnectionsManager.getInstance(this.a).sendRequestTyped(new TLMethod(), new oc((byte) 0), new pd5(this, (byte) 2));
    }

    public final void o0() {
        V("requesting state");
        this.D = ConnectionsManager.getInstance(this.a).sendRequestTyped(new TLMethod(), new oc((byte) 0), new pd5(this, (byte) 1));
    }

    public final void p0(jhe jheVar, String str) {
        if (str == null) {
            jheVar.a(null, null);
            return;
        }
        HashMap hashMap = this.Q;
        if (hashMap.containsKey(str)) {
            jheVar.a((TL_wallet.walletUserAddress) hashMap.get(str), null);
            return;
        }
        jkd jkdVar = new jkd();
        jkdVar.addresses.add(str);
        ConnectionsManager.getInstance(this.a).sendRequestTyped(jkdVar, new oc((byte) 0), new o(this, str, jheVar, (byte) 12));
    }

    public final void q0(TLRPC.User user, jhe jheVar) {
        if (user == null) {
            jheVar.a(null, null);
            return;
        }
        Long valueOf = Long.valueOf(user.id);
        HashMap hashMap = this.P;
        if (hashMap.containsKey(valueOf)) {
            jheVar.a((TL_wallet.walletUserAddress) hashMap.get(Long.valueOf(user.id)), null);
            return;
        }
        jkd jkdVar = new jkd();
        jkdVar.force = true;
        ArrayList<TLRPC.InputUser> arrayList = jkdVar.id;
        int i = this.a;
        arrayList.add(kq7.w1(i).u1(user));
        ConnectionsManager.getInstance(i).sendRequestTyped(jkdVar, new oc((byte) 0), new o(this, jheVar, user, (byte) 13));
    }

    public final void r0(qhe qheVar, String str) {
        JSONObject jSONObject;
        ?? tLMethod = new TLMethod();
        tLMethod.post = true;
        tLMethod.endpoint = "/api/v2/runGetMethod";
        JSONArray jSONArray = new JSONArray();
        boolean z = hy0.U0;
        try {
            jSONObject = new JSONObject();
            jSONObject.put("address", str);
            jSONObject.put("method", "get_public_key");
            jSONObject.put("stack", jSONArray);
        } catch (Exception unused) {
            jSONObject = null;
        }
        tLMethod.payload = jSONObject.toString();
        int i = this.a;
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new oc((byte) 0), new vi2(this, str, qheVar), kq7.w1(i).x3, 0);
    }

    public final CharSequence s(long j, boolean z) {
        RoundingMode roundingMode;
        BigDecimal scale;
        int i;
        char charAt;
        String r;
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
                double d2 = d * kq7.w1(this.a).r4.k.i;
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
                    r = kl4.r(g, str, format);
                } else {
                    r = kl4.r(format, str, g);
                }
                if (z5) {
                    r = "-".concat(r);
                }
                int indexOf = r.indexOf(8387);
                if (indexOf >= 0) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(r);
                    spannableStringBuilder.setSpan(new ice(an.r1("fonts/gram.ttf")), indexOf, indexOf + 1, 33);
                    return spannableStringBuilder;
                }
                return r;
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

    public final void u0(TLRPC.User user, String str, long j, String str2, byte[] bArr, TL_wallet.nftItem nftitem, String str3, qhe qheVar, qhe qheVar2) {
        v0(user, str, j, str2, bArr, nftitem, str3, qheVar, qheVar2, null, null, null);
    }

    public final void v0(TLRPC.User user, String str, long j, String str2, byte[] bArr, TL_wallet.nftItem nftitem, String str3, qhe qheVar, qhe qheVar2, vg5 vg5Var, vg5 vg5Var2, pe5 pe5Var) {
        String A = A();
        V("send to " + str + ", amount " + j + ", when ready...");
        H0(new rd5(this, str, qheVar, nftitem, A, str2, bArr, j, pe5Var, vg5Var, user, str3, qheVar2, vg5Var2, (byte) 0));
    }

    public final void w0(pe5 pe5Var, qhe qheVar, qhe qheVar2, Runnable runnable) {
        String message;
        vg5 j0;
        try {
            vg5 j02 = j0(pe5Var);
            String str = ((ug5) j02.b.get(0)).a;
            pe5 pe5Var2 = pe5Var.f;
            if (pe5Var2 != null) {
                try {
                    j0 = j0(pe5Var2);
                } catch (Exception e) {
                    p("sendPreparedMessage: invalid gasless message, sending the normal one", e);
                }
                v0(null, str, pe5Var.b, null, null, null, null, qheVar, new vo7(this, qheVar2, runnable, (byte) 21), j02, j0, pe5Var);
            }
            j0 = null;
            v0(null, str, pe5Var.b, null, null, null, null, qheVar, new vo7(this, qheVar2, runnable, (byte) 21), j02, j0, pe5Var);
        } catch (Exception e2) {
            p("sendPreparedMessage: invalid message", e2);
            if (e2.getMessage() == null) {
                message = "NULL_ERROR";
            } else {
                message = e2.getMessage();
            }
            qheVar.a(message);
        }
    }

    public final void y0() {
        HashMap hashMap = this.u;
        for (ve5 ve5Var : hashMap.values()) {
            ve5Var.c();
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
