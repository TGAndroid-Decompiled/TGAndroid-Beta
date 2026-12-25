package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Comparator$CC;
import j$.util.Comparator$EL;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_account_getPaidMessagesRevenue;
import org.telegram.tlgen.TLMethod_account_toggleNoPaidMessagesException;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_messages_forwardMessages;
import org.telegram.tlgen.TLMethod_messages_sendInlineBotResult;
import org.telegram.tlgen.TLMethod_messages_sendMultiMedia;
import org.telegram.tlgen.TLMethod_payments_getPaymentForm;
import org.telegram.tlgen.TLMethod_payments_getSavedStarGift;
import org.telegram.tlgen.TLMethod_payments_getStarGiftUpgradePreview;
import org.telegram.tlgen.TLMethod_payments_getStarGifts;
import org.telegram.tlgen.TLMethod_payments_getStarsGiftOptions;
import org.telegram.tlgen.TLMethod_payments_getStarsGiveawayOptions;
import org.telegram.tlgen.TLMethod_payments_getStarsStatus;
import org.telegram.tlgen.TLMethod_payments_getStarsSubscriptions;
import org.telegram.tlgen.TLMethod_payments_getStarsTopupOptions;
import org.telegram.tlgen.TLMethod_payments_getStarsTransactions;
import org.telegram.tlgen.TLMethod_payments_sendStarsForm;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class zfb {
    public static volatile zfb[][] S = (zfb[][]) Array.newInstance(zfb.class, 2, 4);
    public static final Object[][] T = (Object[][]) Array.newInstance(Object.class, 2, 4);
    public boolean A;
    public xfb B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public long G;
    public ufb N;
    public final int a;
    public final boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public long g;
    public boolean h;
    public boolean i;
    public ArrayList j;
    public boolean k;
    public boolean l;
    public ArrayList m;
    public boolean n;
    public boolean o;
    public ArrayList p;
    public String w;
    public boolean x;
    public boolean y;
    public TL_stars.StarsAmount f = TL_stars.StarsAmount.ofStars(0);
    public final ArrayList[] q = {new ArrayList(), new ArrayList(), new ArrayList()};
    public final boolean[] r = new boolean[3];
    public final String[] s = new String[3];
    public final boolean[] t = new boolean[3];
    public final boolean[] u = new boolean[3];
    public final ArrayList v = new ArrayList();
    public final ArrayList z = new ArrayList();
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final ArrayList J = new ArrayList();
    public final LongSparseArray K = new LongSparseArray();
    public final LongSparseArray L = new LongSparseArray();
    public final ConcurrentHashMap M = new ConcurrentHashMap();
    public final ConcurrentHashMap O = new ConcurrentHashMap();
    public final ConcurrentHashMap P = new ConcurrentHashMap();
    public final Set Q = Collections.newSetFromMap(new ConcurrentHashMap());
    public final ConcurrentHashMap R = new ConcurrentHashMap();

    static {
        for (int i = 0; i < 2; i++) {
            for (int i2 = 0; i2 < 4; i2++) {
                T[i][i2] = new Object();
            }
        }
    }

    public zfb(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public static z6c F() {
        e T2 = LaunchActivity.T();
        if (T2 != null) {
            return T2.getResourceProvider();
        }
        return null;
    }

    public static zfb I(int i) {
        return v(i, true);
    }

    public static boolean R(int i, jl jlVar) {
        if (jlVar == null || u(i, jlVar.a).p().b >= jlVar.b) {
            return true;
        }
        return false;
    }

    public static void c(String str) {
        b61 Y;
        e R = LaunchActivity.R();
        if (R != null && R.visibleDialog == null) {
            Y = b61.b0(R);
        } else {
            Y = b61.Y();
        }
        Y.Q(2131624012, 36, b61.W(str)).j();
    }

    public static void d0(Context context, z6c z6cVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
        String M0 = uo6.M0(2131744513, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131744514, null);
        y50.v(null, 2131747396, alertDialog$Builder, null);
    }

    public static boolean h(TL_stars.SavedStarGift savedStarGift, TL_stars.SavedStarGift savedStarGift2) {
        int i = savedStarGift.flags;
        if ((i & 2048) == 0 || (savedStarGift2.flags & 2048) == 0 || savedStarGift.saved_id != savedStarGift2.saved_id) {
            if ((i & 8) != 0 && (savedStarGift2.flags & 8) != 0 && savedStarGift.msg_id == savedStarGift2.msg_id) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static TL_stars.StarGiftAttribute i(ArrayList arrayList, Class cls) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj;
                if (cls.isInstance(starGiftAttribute)) {
                    return (TL_stars.StarGiftAttribute) cls.cast(starGiftAttribute);
                }
            }
            return null;
        }
        return null;
    }

    public static ArrayList j(ArrayList arrayList, Class cls) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj;
            if (cls.isInstance(starGiftAttribute)) {
                arrayList2.add((TL_stars.StarGiftAttribute) cls.cast(starGiftAttribute));
            }
        }
        return arrayList2;
    }

    public static long l(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_messages_sendMessage) {
            return ((TLRPC.TL_messages_sendMessage) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof TLMethod_messages_sendMultiMedia) {
            return ((TLMethod_messages_sendMultiMedia) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof TLMethod_messages_sendInlineBotResult) {
            return ((TLMethod_messages_sendInlineBotResult) tLObject).allow_paid_stars;
        }
        if (tLObject instanceof TLMethod_messages_forwardMessages) {
            TLMethod_messages_forwardMessages tLMethod_messages_forwardMessages = (TLMethod_messages_forwardMessages) tLObject;
            return tLMethod_messages_forwardMessages.allow_paid_stars / tLMethod_messages_forwardMessages.id.size();
        } else if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
            return ((TLRPC.TL_messages_sendMedia) tLObject).allow_paid_stars;
        } else {
            return 0L;
        }
    }

    public static Context q(e eVar) {
        if (eVar != null && eVar.getContext() != null) {
            return eVar.getContext();
        }
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null && !launchActivity.isFinishing()) {
            return LaunchActivity.N1;
        }
        if (a.b != null) {
            return a.b;
        }
        return null;
    }

    public static zfb t(int i) {
        return v(i, false);
    }

    public static zfb u(int i, kl klVar) {
        boolean z;
        if (klVar == kl.b) {
            z = true;
        } else {
            z = false;
        }
        return v(i, z);
    }

    public static zfb v(int i, boolean z) {
        zfb zfbVar;
        zfb zfbVar2 = S[z ? 1 : 0][i];
        if (zfbVar2 == null) {
            synchronized (T[z ? 1 : 0][i]) {
                zfbVar = S[z ? 1 : 0][i];
                if (zfbVar == null) {
                    zfb[] zfbVarArr = S[z ? 1 : 0];
                    zfb zfbVar3 = new zfb(i, z);
                    zfbVarArr[i] = zfbVar3;
                    zfbVar = zfbVar3;
                }
            }
            return zfbVar;
        }
        return zfbVar2;
    }

    public final long A(int i, long j) {
        xfb xfbVar = this.B;
        if (xfbVar != null) {
            sfb sfbVar = xfbVar.a;
            if (sfbVar.a == j && sfbVar.b == i && xfbVar.l) {
                return xfbVar.h;
            }
            return 0L;
        }
        return 0L;
    }

    public final long B(qh7 qh7Var) {
        TLRPC.Message message;
        if (qh7Var != null && (message = qh7Var.k) != null) {
            if ((message.isThreadMessage || qh7Var.w3()) && qh7Var.k.fwd_from != null) {
                return A(qh7Var.k.fwd_from.saved_from_msg_id, qh7Var.d1());
            }
            return A(qh7Var.i1(), qh7.E0(qh7Var.k));
        }
        return 0L;
    }

    public final pfb C(long j, boolean z) {
        LongSparseArray longSparseArray = this.K;
        pfb pfbVar = (pfb) longSparseArray.get(j);
        if (pfbVar == null && z) {
            pfb pfbVar2 = new pfb(this.a, j);
            longSparseArray.put(j, pfbVar2);
            return pfbVar2;
        }
        return pfbVar;
    }

    public final qfb D(long j, boolean z) {
        LongSparseArray longSparseArray = this.L;
        qfb qfbVar = (qfb) longSparseArray.get(j);
        if (qfbVar == null && z) {
            qfb qfbVar2 = new qfb(this.a, j, true);
            longSparseArray.put(j, qfbVar2);
            return qfbVar2;
        }
        return qfbVar;
    }

    public final void E(TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, cxc cxcVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        z6c F = F();
        if (starGift != null && context != null) {
            if (!this.e) {
                o(new qv0(this, cxcVar, starGift, j, tL_textWithEntities, z, (byte) 8));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
            tL_inputInvoiceStarGiftResale.slug = starGift.slug;
            tL_inputInvoiceStarGiftResale.to_id = cq7.w1(this.a).n1(j);
            tL_inputInvoiceStarGiftResale.ton = this.b;
            tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
            tL_inputInvoiceStarGiftResale.show_name = !z;
            TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
            JSONObject u = rz0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
            }
            tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftResale;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getPaymentForm, new g3b(this, cxcVar, (byte) 6));
        }
    }

    public final TL_stars.StarGift G(long j) {
        U();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList.get(i);
                if (starGift.id == j) {
                    return starGift;
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public final void H(long j, cxc cxcVar) {
        TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) this.M.get(Long.valueOf(j));
        if (stargiftupgradepreview != null) {
            cxcVar.a(stargiftupgradepreview);
            return;
        }
        TLMethod_payments_getStarGiftUpgradePreview tLMethod_payments_getStarGiftUpgradePreview = new TLMethod_payments_getStarGiftUpgradePreview();
        tLMethod_payments_getStarGiftUpgradePreview.gift_id = j;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getStarGiftUpgradePreview, new rl7(this, j, cxcVar, (byte) 17));
    }

    public final void J(TL_stars.InputSavedStarGift inputSavedStarGift, cxc cxcVar) {
        ef efVar = new ef(3, null, a.b);
        efVar.r(200L);
        TLMethod_payments_getSavedStarGift tLMethod_payments_getSavedStarGift = new TLMethod_payments_getSavedStarGift();
        tLMethod_payments_getSavedStarGift.stargift.add(inputSavedStarGift);
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getSavedStarGift, new vw0(this, efVar, inputSavedStarGift, cxcVar, (byte) 23));
    }

    public final boolean K(int i) {
        if (this.e && !this.q[i].isEmpty()) {
            return true;
        }
        return false;
    }

    public final void L() {
        this.e = false;
        m();
        this.e = true;
    }

    public final void M(long j) {
        qfb D = D(j, false);
        if (D != null) {
            D.k(false);
        }
        pfb pfbVar = (pfb) this.K.get(j);
        if (pfbVar != null) {
            pfbVar.g();
        }
    }

    public final void N(TLRPC.UserFull userFull) {
        if (userFull != null) {
            long j = userFull.id;
            qfb D = D(j, false);
            if (D != null && D.n != userFull.stargifts_count) {
                D.k(false);
            }
            pfb pfbVar = (pfb) this.K.get(j);
            if (pfbVar != null) {
                pfbVar.g();
            }
        }
    }

    public final void O(String str) {
        boolean z;
        if (!TextUtils.isEmpty(str)) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (true) {
                LongSparseArray longSparseArray = this.L;
                if (i >= longSparseArray.size()) {
                    break;
                }
                if (((qfb) longSparseArray.valueAt(i)).j(str)) {
                    arrayList.add(Long.valueOf(longSparseArray.keyAt(i)));
                }
                i++;
            }
            int i2 = 0;
            while (true) {
                LongSparseArray longSparseArray2 = this.K;
                if (i2 >= longSparseArray2.size()) {
                    break;
                }
                pfb pfbVar = (pfb) longSparseArray2.valueAt(i2);
                qfb qfbVar = pfbVar.g;
                if (qfbVar != null && qfbVar.j(str)) {
                    z = true;
                } else {
                    z = false;
                }
                for (qfb qfbVar2 : pfbVar.h.values()) {
                    if (!z && !qfbVar2.j(str)) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
                if (z && !arrayList.contains(Long.valueOf(longSparseArray2.keyAt(i2)))) {
                    arrayList.add(Long.valueOf(longSparseArray2.keyAt(i2)));
                }
                i2++;
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                M(((Long) arrayList.get(i3)).longValue());
            }
        }
    }

    public final void P() {
        if (this.x) {
            return;
        }
        this.v.clear();
        this.w = null;
        this.x = false;
        this.y = false;
        V();
    }

    public final void Q(boolean z) {
        for (int i = 0; i < 3; i++) {
            boolean[] zArr = this.t;
            if (!zArr[i]) {
                this.q[i].clear();
                this.s[i] = null;
                zArr[i] = false;
                this.u[i] = false;
                if (z) {
                    W(i);
                }
            }
        }
    }

    public final void S(ArrayList arrayList, Integer num, Long l, ArrayList arrayList2, ArrayList arrayList3) {
        int i = this.a;
        cq7.w1(i).p4(arrayList2, true);
        cq7.w1(i).i4(arrayList3, true);
        this.E = true;
        ArrayList arrayList4 = this.H;
        arrayList4.clear();
        arrayList4.addAll(arrayList);
        ArrayList arrayList5 = this.J;
        arrayList5.clear();
        arrayList5.addAll(arrayList4);
        Collections.sort(arrayList5, Comparator$EL.thenComparingInt(Comparator$CC.comparingInt(new jo((byte) 14)), new jo((byte) 15)));
        ArrayList arrayList6 = this.I;
        arrayList6.clear();
        arrayList6.addAll(arrayList4);
        Collections.sort(arrayList6, Comparator$CC.comparingInt(new jo((byte) 16)));
        this.F = num.intValue();
        this.G = l.longValue();
        this.C = false;
        v28.f(i).k(v28.L3, new Object[0]);
        U();
    }

    public final void T(TL_stars.StarGifts starGifts) {
        this.C = false;
        this.D = true;
        boolean z = starGifts instanceof TL_stars.TL_starGifts;
        int i = this.a;
        ArrayList arrayList = this.H;
        if (z) {
            TL_stars.TL_starGifts tL_starGifts = (TL_stars.TL_starGifts) starGifts;
            cq7.w1(i).p4(tL_starGifts.users, false);
            cq7.w1(i).i4(tL_starGifts.chats, false);
            qs7.a0(i).q1(tL_starGifts.users, tL_starGifts.chats, true, true);
            arrayList.clear();
            arrayList.addAll(tL_starGifts.gifts);
            ArrayList arrayList2 = this.J;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            Collections.sort(arrayList2, Comparator$EL.thenComparingInt(Comparator$CC.comparingInt(new jo((byte) 17)), new jo((byte) 18)));
            ArrayList arrayList3 = this.I;
            arrayList3.clear();
            arrayList3.addAll(arrayList);
            Collections.sort(arrayList3, Comparator$CC.comparingInt(new jo((byte) 19)));
            this.F = tL_starGifts.hash;
            this.G = System.currentTimeMillis();
            v28.f(i).k(v28.L3, new Object[0]);
            ArrayList<TL_stars.StarGift> arrayList4 = tL_starGifts.gifts;
            int i2 = this.F;
            long j = this.G;
            qs7 a0 = qs7.a0(i);
            a0.a.b(new hr7(a0, arrayList4, i2, j));
        } else if (starGifts instanceof TL_stars.TL_starGiftsNotModified) {
            int i3 = this.F;
            long currentTimeMillis = System.currentTimeMillis();
            this.G = currentTimeMillis;
            qs7 a02 = qs7.a0(i);
            a02.a.b(new hr7(a02, arrayList, i3, currentTimeMillis));
        }
    }

    public final void U() {
        if (!this.C) {
            if (!this.D || System.currentTimeMillis() - this.G >= 60000) {
                this.C = true;
                boolean z = this.E;
                int i = this.a;
                if (!z) {
                    cka ckaVar = new cka(this, (byte) 12);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    qs7 a0 = qs7.a0(i);
                    a0.a.b(new web(a0, arrayList3, arrayList2, arrayList, ckaVar, (byte) 1));
                    return;
                }
                int i2 = this.F;
                yw9 yw9Var = new yw9(this, (byte) 14);
                TLMethod_payments_getStarGifts tLMethod_payments_getStarGifts = new TLMethod_payments_getStarGifts();
                tLMethod_payments_getStarGifts.hash = i2;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getStarGifts, new aja(yw9Var, (byte) 2));
            }
        }
    }

    public final void V() {
        if (!this.b && !this.x && !this.y) {
            this.x = true;
            TLMethod_payments_getStarsSubscriptions tLMethod_payments_getStarsSubscriptions = new TLMethod_payments_getStarsSubscriptions();
            tLMethod_payments_getStarsSubscriptions.peer = new TLRPC.TL_inputPeerSelf();
            String str = this.w;
            tLMethod_payments_getStarsSubscriptions.offset = str;
            if (str == null) {
                tLMethod_payments_getStarsSubscriptions.offset = "";
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getStarsSubscriptions, new dfb(this, (byte) 0));
        }
    }

    public final void W(int i) {
        boolean z;
        boolean[] zArr = this.t;
        if (!zArr[i] && !this.u[i]) {
            boolean z2 = true;
            zArr[i] = true;
            TLMethod_payments_getStarsTransactions tLMethod_payments_getStarsTransactions = new TLMethod_payments_getStarsTransactions();
            tLMethod_payments_getStarsTransactions.ton = this.b;
            tLMethod_payments_getStarsTransactions.peer = new TLRPC.TL_inputPeerSelf();
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            tLMethod_payments_getStarsTransactions.inbound = z;
            if (i != 2) {
                z2 = false;
            }
            tLMethod_payments_getStarsTransactions.outbound = z2;
            String str = this.s[i];
            tLMethod_payments_getStarsTransactions.offset = str;
            if (str == null) {
                tLMethod_payments_getStarsTransactions.offset = "";
            }
            tLMethod_payments_getStarsTransactions.limit = 50;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getStarsTransactions, new l52(this, i, (byte) 6));
        }
    }

    public final void X(defpackage.qh7 r38, org.telegram.tgnet.TLRPC.InputInvoice r39, org.telegram.tgnet.TLRPC.TL_payments_paymentFormStars r40, java.lang.Runnable r41, defpackage.cxc r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zfb.X(qh7, org.telegram.tgnet.TLRPC$InputInvoice, org.telegram.tgnet.TLRPC$TL_payments_paymentFormStars, java.lang.Runnable, cxc):void");
    }

    public final void Y(final qh7 qh7Var, final TLRPC.InputInvoice inputInvoice, final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, final cxc cxcVar) {
        long j;
        String str;
        TLRPC.User b2;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        if (tL_payments_paymentFormStars != null) {
            final Context context = a.b;
            final z6c F = F();
            if (context == null) {
                return;
            }
            ArrayList<TLRPC.TL_labeledPrice> arrayList = tL_payments_paymentFormStars.invoice.prices;
            int size = arrayList.size();
            final long j2 = 0;
            int i = 0;
            while (i < size) {
                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
                i++;
                j2 += tL_labeledPrice.amount;
            }
            if (qh7Var != null) {
                TLRPC.Message message = qh7Var.k;
                if (message != null && (messageFwdHeader = message.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                    j = im3.n(peer);
                } else {
                    j = qh7.E0(message);
                }
                if (j < 0 && qh7Var.d1() > 0 && (b2 = cq7.w1(this.a).b2(Long.valueOf(qh7Var.d1()))) != null && b2.bot) {
                    j = b2.id;
                }
            } else {
                j = tL_payments_paymentFormStars.bot_id;
            }
            final long j3 = j;
            int i2 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
            int i3 = this.a;
            if (i2 >= 0) {
                str = lvc.r(cq7.w1(i3).b2(Long.valueOf(j3)));
            } else {
                TLRPC.Chat O0 = cq7.w1(i3).O0(Long.valueOf(-j3));
                if (O0 == null) {
                    str = "";
                } else {
                    str = O0.title;
                }
            }
            final String str2 = str;
            final String str3 = tL_payments_paymentFormStars.title;
            final int i4 = tL_payments_paymentFormStars.invoice.subscription_period;
            TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
            tLMethod_payments_sendStarsForm.form_id = tL_payments_paymentFormStars.form_id;
            tLMethod_payments_sendStarsForm.invoice = inputInvoice;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_sendStarsForm, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    final zfb zfbVar = zfb.this;
                    final cxc cxcVar2 = cxcVar;
                    final qh7 qh7Var2 = qh7Var;
                    final Context context2 = context;
                    final long j4 = j2;
                    final String str4 = str2;
                    final int i5 = i4;
                    final String str5 = str3;
                    final TLRPC.InputInvoice inputInvoice2 = inputInvoice;
                    final long j5 = j3;
                    final z6c z6cVar = F;
                    final TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars2 = tL_payments_paymentFormStars;
                    cn.g3(new Runnable() {
                        @Override
                        public final void run() {
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.oeb.run():void");
                        }
                    });
                }
            });
        }
    }

    public final void Z(String str, TLRPC.ChatInvite chatInvite, vwc vwcVar) {
        if (chatInvite != null && chatInvite.subscription_pricing != null) {
            Context context = a.b;
            z6c F = F();
            if (context != null) {
                long j = chatInvite.subscription_pricing.amount;
                String str2 = chatInvite.title;
                TLRPC.TL_inputInvoiceChatInviteSubscription tL_inputInvoiceChatInviteSubscription = new TLRPC.TL_inputInvoiceChatInviteSubscription();
                tL_inputInvoiceChatInviteSubscription.hash = str;
                TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
                tLMethod_payments_sendStarsForm.form_id = chatInvite.subscription_form_id;
                tLMethod_payments_sendStarsForm.invoice = tL_inputInvoiceChatInviteSubscription;
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_sendStarsForm, new sm7(this, vwcVar, j, str2, context, F, chatInvite, str));
            }
        }
    }

    public final boolean a(TLMethod tLMethod, ArrayList arrayList, Runnable runnable) {
        if (arrayList == null || arrayList.isEmpty() || l(tLMethod) <= 0) {
            return true;
        }
        HashSet hashSet = new HashSet();
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            int i1 = ((qh7) obj).i1();
            hashSet.add(Integer.valueOf(i1));
            if (this.Q.remove(Integer.valueOf(i1))) {
                this.R.put(Integer.valueOf(i1), new pxa(this, hashSet, runnable, (byte) 20));
                z = true;
            }
        }
        return !z;
    }

    public final void a0(long j, long j2, boolean z) {
        int i = this.a;
        gic gicVar = cq7.w1(i).m4;
        TLRPC.TL_forumTopic g = gicVar.g(j, j2);
        if (g != null) {
            g.nopaid_messages_exception = z;
            jv6 jv6Var = gicVar.a;
            if (((ArrayList) jv6Var.f(j)) != null) {
                gicVar.getMessagesStorage().G1(gicVar.getConnectionsManager().getCurrentTime(), -j, (List) jv6Var.f(j), true);
            }
            v28.f(i).k(v28.U3, Long.valueOf(j2));
        }
    }

    public final void b(defpackage.qh7 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zfb.b(qh7):void");
    }

    public final void b0(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            int i = 0;
            int i2 = 0;
            while (true) {
                LongSparseArray longSparseArray = this.L;
                if (i2 >= longSparseArray.size()) {
                    break;
                }
                ((qfb) longSparseArray.valueAt(i2)).p(tL_starGiftUnique);
                i2++;
            }
            while (true) {
                LongSparseArray longSparseArray2 = this.K;
                if (i < longSparseArray2.size()) {
                    pfb pfbVar = (pfb) longSparseArray2.valueAt(i);
                    qfb qfbVar = pfbVar.g;
                    if (qfbVar != null) {
                        qfbVar.p(tL_starGiftUnique);
                    }
                    for (qfb qfbVar2 : pfbVar.h.values()) {
                        qfbVar2.p(tL_starGiftUnique);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final defpackage.xfb c0(final defpackage.qh7 r20, final defpackage.wx1 r21, final long r22, boolean r24, boolean r25, final java.lang.Long r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zfb.c0(qh7, wx1, long, boolean, boolean, java.lang.Long):xfb");
    }

    public final void d(Activity activity, TL_stars.TL_starsTopupOption tL_starsTopupOption, vwc vwcVar, TLRPC.InputPeer inputPeer) {
        boolean z;
        int i = this.a;
        if (activity == null) {
            return;
        }
        if (!cq7.w1(i).o5()) {
            e R = LaunchActivity.R();
            if (R != null && R.getContext() != null) {
                d0(R.getContext(), R.getResourceProvider());
                return;
            } else {
                d0(activity, null);
                return;
            }
        }
        if (cq7.w1(this.a).r4.z0.f && inputPeer != null) {
            z = true;
        } else {
            z = false;
        }
        if ((e41.b() || !yk0.h().j()) && !z) {
            TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = new TLRPC.TL_inputStorePaymentStarsTopup();
            tL_inputStorePaymentStarsTopup.stars = tL_starsTopupOption.stars;
            tL_inputStorePaymentStarsTopup.amount = tL_starsTopupOption.amount;
            tL_inputStorePaymentStarsTopup.currency = tL_starsTopupOption.currency;
            tL_inputStorePaymentStarsTopup.spend_purpose_peer = inputPeer;
            TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
            tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsTopup;
            TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
            JSONObject u = rz0.u(F(), false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
            }
            tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getPaymentForm, new q39(this, vwcVar, tL_inputInvoiceStars, (byte) 20));
        } else if (!yk0.h().j()) {
            vwcVar.a(Boolean.FALSE, "INVOICE DISABLED");
        } else {
            TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup2 = new TLRPC.TL_inputStorePaymentStarsTopup();
            tL_inputStorePaymentStarsTopup2.stars = tL_starsTopupOption.stars;
            tL_inputStorePaymentStarsTopup2.currency = tL_starsTopupOption.currency;
            tL_inputStorePaymentStarsTopup2.amount = tL_starsTopupOption.amount;
            x53 x53Var = new x53();
            x53Var.c = "inapp";
            x53Var.b = tL_starsTopupOption.store_product;
            fh9 a = x53Var.a();
            rk4.b("StarsController.buy starts queryProductDetails");
            yk0.h().o(Arrays.asList(a), new ov(vwcVar, tL_inputStorePaymentStarsTopup2, tL_starsTopupOption, activity, (byte) 25));
        }
    }

    public final void e(final long j, final TLObject tLObject, final TLRPC.TL_textWithEntities tL_textWithEntities, final vwc vwcVar) {
        int i;
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final z6c F = F();
        boolean z = tLObject instanceof TLRPC.TL_premiumGiftOption;
        if ((z || (tLObject instanceof TLRPC.TL_premiumGiftCodeOption)) && context2 != null) {
            if (!this.e) {
                o(new dn7(this, vwcVar, j, tLObject, tL_textWithEntities, (byte) 18));
                return;
            }
            if (z) {
                i = ((TLRPC.TL_premiumGiftOption) tLObject).months;
            } else if (tLObject instanceof TLRPC.TL_premiumGiftCodeOption) {
                i = ((TLRPC.TL_premiumGiftCodeOption) tLObject).months;
            } else {
                return;
            }
            final String k = im3.k(this.a, j);
            final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars = new TLRPC.TL_inputInvoicePremiumGiftStars();
            tL_inputInvoicePremiumGiftStars.user_id = cq7.w1(this.a).s1(j);
            tL_inputInvoicePremiumGiftStars.months = i;
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                tL_inputInvoicePremiumGiftStars.flags |= 1;
                tL_inputInvoicePremiumGiftStars.message = tL_textWithEntities;
            }
            TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
            JSONObject u = rz0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
            }
            tLMethod_payments_getPaymentForm.invoice = tL_inputInvoicePremiumGiftStars;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getPaymentForm, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                    final zfb zfbVar = zfb.this;
                    final vwc vwcVar2 = vwcVar;
                    final TLRPC.TL_inputInvoicePremiumGiftStars tL_inputInvoicePremiumGiftStars2 = tL_inputInvoicePremiumGiftStars;
                    final Context context3 = context2;
                    final z6c z6cVar = F;
                    final String str = k;
                    final long j2 = j;
                    final TLObject tLObject3 = tLObject;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    cn.g3(new Runnable() {
                        @Override
                        public final void run() {
                            String str2;
                            TLObject tLObject4 = tLObject2;
                            boolean z2 = tLObject4 instanceof TLRPC.TL_payments_paymentFormStars;
                            final vwc vwcVar3 = vwcVar2;
                            if (!z2) {
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 == null) {
                                    str2 = "NO_PAYMENT_FORM";
                                } else {
                                    str2 = tL_error2.text;
                                }
                                zfb.c(str2);
                                vwcVar3.a(Boolean.FALSE, null);
                                return;
                            }
                            TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) tLObject4;
                            TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
                            tLMethod_payments_sendStarsForm.form_id = tL_payments_paymentFormStars.form_id;
                            tLMethod_payments_sendStarsForm.invoice = tL_inputInvoicePremiumGiftStars2;
                            ArrayList<TLRPC.TL_labeledPrice> arrayList = tL_payments_paymentFormStars.invoice.prices;
                            int size = arrayList.size();
                            int i2 = 0;
                            final long j3 = 0;
                            while (i2 < size) {
                                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i2);
                                i2++;
                                j3 += tL_labeledPrice.amount;
                            }
                            final zfb zfbVar2 = zfb.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(zfbVar2.a);
                            final Context context4 = context3;
                            final z6c z6cVar2 = z6cVar;
                            final String str3 = str;
                            final long j4 = j2;
                            final TLObject tLObject5 = tLObject3;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(tLMethod_payments_sendStarsForm, new RequestDelegate() {
                                @Override
                                public final void run(final TLObject tLObject6, final TLRPC.TL_error tL_error3) {
                                    final zfb zfbVar3 = zfb.this;
                                    final vwc vwcVar4 = vwcVar3;
                                    final Context context5 = context4;
                                    final z6c z6cVar3 = z6cVar2;
                                    final long j5 = j3;
                                    final String str4 = str3;
                                    final long j6 = j4;
                                    final TLObject tLObject7 = tLObject5;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    cn.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            b61 Y;
                                            af6 af6Var;
                                            int i3;
                                            String str5;
                                            zfb zfbVar4 = zfb.this;
                                            TLObject tLObject8 = tLObject6;
                                            TLRPC.TL_error tL_error4 = tL_error3;
                                            vwc vwcVar5 = vwcVar4;
                                            Context context6 = context5;
                                            z6c z6cVar4 = z6cVar3;
                                            long j7 = j5;
                                            String str6 = str4;
                                            long j8 = j6;
                                            TLObject tLObject9 = tLObject7;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e R = LaunchActivity.R();
                                            if (R != null && R.visibleDialog == null) {
                                                Y = b61.b0(R);
                                            } else {
                                                Y = b61.Y();
                                            }
                                            if (!(tLObject8 instanceof TLRPC.TL_payments_paymentResult)) {
                                                if (tL_error4 != null) {
                                                    if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                        if (!cq7.w1(zfbVar4.a).o5()) {
                                                            vwcVar5.a(Boolean.FALSE, null);
                                                            zfb.d0(context6, z6cVar4);
                                                            return;
                                                        }
                                                        boolean[] zArr = {false};
                                                        thb thbVar = new thb(context6, z6cVar4, j7, 6, str6, new mp1(zfbVar4, zArr, j8, tLObject9, tL_textWithEntities5, vwcVar5, (byte) 5), 0L);
                                                        thbVar.setOnDismissListener(new xeb((byte) 1, vwcVar5, zArr));
                                                        thbVar.show();
                                                        return;
                                                    }
                                                    i3 = 1;
                                                    if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        vwcVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    }
                                                } else {
                                                    i3 = 1;
                                                }
                                                vwcVar5.a(Boolean.FALSE, null);
                                                if (tL_error4 != null) {
                                                    str5 = tL_error4.text;
                                                } else {
                                                    str5 = "FAILED_SEND_STARS";
                                                }
                                                Object[] objArr = new Object[i3];
                                                objArr[0] = str5;
                                                Y.Q(2131624012, 36, uo6.a0(null, null, 2131743327, objArr)).j();
                                                return;
                                            }
                                            Utilities.d.b(new veb(zfbVar4, (TLRPC.TL_payments_paymentResult) tLObject8, (byte) 3));
                                            zfbVar4.Q(true);
                                            vwcVar5.a(Boolean.TRUE, null);
                                            im0 b = km0.a(zfbVar4.a).b();
                                            if (b != null && b.a(j8)) {
                                                cq7.w1(zfbVar4.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            cq7.w1(zfbVar4.a).d4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.N1;
                                            if (launchActivity != null && (af6Var = launchActivity.z0) != null) {
                                                af6Var.c(true);
                                            }
                                        }
                                    });
                                }
                            });
                        }
                    });
                }
            });
        }
    }

    public final void e0(List list) {
        if (list != null && !list.isEmpty()) {
            qh7 qh7Var = (qh7) list.get(0);
            long E0 = qh7.E0(qh7Var.k);
            int i = (E0 > 0L ? 1 : (E0 == 0L ? 0 : -1));
            int i2 = this.a;
            if (i >= 0) {
                cq7.w1(i2).k3(cq7.w1(i2).b2(Long.valueOf(E0)), 0, true, null);
            } else {
                cq7.w1(i2).j3(0, -E0, true);
            }
            b61.b0(LaunchActivity.T()).Q(2131624012, 36, eib.b1(TextUtils.concat(uo6.G((int) qh7Var.k.errorAllowedPriceStars, "PaidMessagesSendErrorToast1", new Object[0]), " ", uo6.G((int) qh7Var.k.errorNewPriceStars, "PaidMessagesSendErrorToast2", new Object[0])))).j();
        }
    }

    public final void f(final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, final TL_stars.StarGift starGift, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final vwc vwcVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final z6c F = F();
        if (context2 == null) {
            return;
        }
        if (!this.e) {
            o(new ov0(this, vwcVar, tL_payments_paymentFormStarGift, starGift, j, tL_textWithEntities, z));
            return;
        }
        final String k = im3.k(this.a, j);
        TLRPC.TL_inputInvoiceStarGiftResale tL_inputInvoiceStarGiftResale = new TLRPC.TL_inputInvoiceStarGiftResale();
        tL_inputInvoiceStarGiftResale.slug = starGift.slug;
        tL_inputInvoiceStarGiftResale.to_id = cq7.w1(this.a).n1(j);
        tL_inputInvoiceStarGiftResale.ton = this.b;
        tL_inputInvoiceStarGiftResale.message = tL_textWithEntities;
        tL_inputInvoiceStarGiftResale.show_name = !z;
        TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
        JSONObject u = rz0.u(F, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
        }
        tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftResale;
        TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
        tLMethod_payments_sendStarsForm.form_id = tL_payments_paymentFormStarGift.form_id;
        tLMethod_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftResale;
        ArrayList<TLRPC.TL_labeledPrice> arrayList = tL_payments_paymentFormStarGift.invoice.prices;
        int size = arrayList.size();
        long j2 = 0;
        for (int i = 0; i < size; i++) {
            TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
            j2 += tL_labeledPrice.amount;
            context2 = context2;
        }
        final long j3 = j2;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_sendStarsForm, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final zfb zfbVar = zfb.this;
                final vwc vwcVar2 = vwcVar;
                final Context context3 = context2;
                final z6c z6cVar = F;
                final long j4 = j3;
                final String str = k;
                final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift2 = tL_payments_paymentFormStarGift;
                final TL_stars.StarGift starGift2 = starGift;
                final long j5 = j;
                final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                final boolean z2 = z;
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        b61 Y;
                        af6 af6Var;
                        String str2;
                        final zfb zfbVar2 = zfb.this;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final vwc vwcVar3 = vwcVar2;
                        Context context4 = context3;
                        z6c z6cVar2 = z6cVar;
                        long j6 = j4;
                        String str3 = str;
                        final TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift3 = tL_payments_paymentFormStarGift2;
                        final TL_stars.StarGift starGift3 = starGift2;
                        final long j7 = j5;
                        final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                        final boolean z3 = z2;
                        e R = LaunchActivity.R();
                        if (R != null && R.visibleDialog == null) {
                            Y = b61.b0(R);
                        } else {
                            Y = b61.Y();
                        }
                        if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                            if (tL_error2 != null) {
                                if ("BALANCE_TOO_LOW".equals(tL_error2.text)) {
                                    if (!cq7.w1(zfbVar2.a).o5()) {
                                        vwcVar3.a(Boolean.FALSE, null);
                                        zfb.d0(context4, z6cVar2);
                                        return;
                                    }
                                    final boolean[] zArr = {false};
                                    thb thbVar = new thb(context4, z6cVar2, j6, 6, str3, new Runnable() {
                                        @Override
                                        public final void run() {
                                            zArr[0] = true;
                                            zfb.this.f(tL_payments_paymentFormStarGift3, starGift3, j7, tL_textWithEntities3, z3, vwcVar3);
                                        }
                                    }, 0L);
                                    thbVar.setOnDismissListener(new xeb((byte) 2, vwcVar3, zArr));
                                    thbVar.show();
                                    return;
                                } else if ("STARGIFT_USAGE_LIMITED".equals(tL_error2.text)) {
                                    vwcVar3.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                    return;
                                }
                            }
                            vwcVar3.a(Boolean.FALSE, null);
                            if (tL_error2 != null) {
                                str2 = tL_error2.text;
                            } else {
                                str2 = "FAILED_SEND_STARS";
                            }
                            Y.Q(2131624012, 36, uo6.a0(null, null, 2131743327, str2)).j();
                            return;
                        }
                        Utilities.d.b(new veb(zfbVar2, (TLRPC.TL_payments_paymentResult) tLObject2, (byte) 4));
                        zfbVar2.D = false;
                        zfbVar2.E = true;
                        zfbVar2.G = 0L;
                        zfbVar2.U();
                        zfbVar2.M(j7);
                        zfbVar2.Q(true);
                        vwcVar3.a(Boolean.TRUE, null);
                        im0 b = km0.a(zfbVar2.a).b();
                        if (b != null && b.a(j7)) {
                            SharedPreferences.Editor edit = cq7.w1(zfbVar2.a).d4.edit();
                            edit.putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j7, false).apply();
                        }
                        SharedPreferences.Editor edit2 = cq7.w1(zfbVar2.a).d4.edit();
                        SharedPreferences.Editor putBoolean = edit2.putBoolean("show_gift_for_" + j7, true);
                        putBoolean.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j7, true).apply();
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity != null && (af6Var = launchActivity.z0) != null) {
                            af6Var.c(true);
                        }
                    }
                });
            }
        });
    }

    public final void f0(LaunchActivity launchActivity, long j, String str) {
        if (!this.e) {
            o(new th9(this, launchActivity, j, str, (byte) 8));
        } else {
            g0(launchActivity, j, str);
        }
    }

    public final void g(final TL_stars.StarGift starGift, final boolean z, final boolean z2, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final cma cmaVar) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        final Context context2 = context;
        final z6c F = F();
        if (starGift != null && context2 != null) {
            if (!this.e) {
                o(new Runnable() {
                    @Override
                    public final void run() {
                        zfb zfbVar = zfb.this;
                        boolean z3 = zfbVar.e;
                        cma cmaVar2 = cmaVar;
                        if (!z3) {
                            zfb.c("NO_BALANCE");
                            cmaVar2.a(Boolean.FALSE, null);
                            return;
                        }
                        zfbVar.g(starGift, z, z2, j, tL_textWithEntities, cmaVar2);
                    }
                });
                return;
            }
            final String k = im3.k(this.a, j);
            final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift = new TLRPC.TL_inputInvoiceStarGift();
            tL_inputInvoiceStarGift.hide_name = z;
            tL_inputInvoiceStarGift.peer = cq7.w1(this.a).n1(j);
            tL_inputInvoiceStarGift.gift_id = starGift.id;
            tL_inputInvoiceStarGift.include_upgrade = z2;
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                tL_inputInvoiceStarGift.flags |= 2;
                tL_inputInvoiceStarGift.message = tL_textWithEntities;
            }
            TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
            JSONObject u = rz0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
            }
            tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStarGift;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getPaymentForm, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    final zfb zfbVar = zfb.this;
                    final cma cmaVar2 = cmaVar;
                    final TLRPC.TL_inputInvoiceStarGift tL_inputInvoiceStarGift2 = tL_inputInvoiceStarGift;
                    final Context context3 = context2;
                    final z6c z6cVar = F;
                    final String str = k;
                    final TL_stars.StarGift starGift2 = starGift;
                    final boolean z3 = z;
                    final boolean z4 = z2;
                    final long j2 = j;
                    final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                    cn.g3(new Runnable() {
                        @Override
                        public final void run() {
                            String str2;
                            TLObject tLObject2 = tLObject;
                            boolean z5 = tLObject2 instanceof TLRPC.TL_payments_paymentFormStarGift;
                            final cma cmaVar3 = cmaVar2;
                            if (!z5) {
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 == null) {
                                    str2 = "NO_PAYMENT_FORM";
                                } else {
                                    str2 = tL_error2.text;
                                }
                                zfb.c(str2);
                                cmaVar3.a(Boolean.FALSE, null);
                                return;
                            }
                            TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) tLObject2;
                            TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
                            tLMethod_payments_sendStarsForm.form_id = tL_payments_paymentFormStarGift.form_id;
                            tLMethod_payments_sendStarsForm.invoice = tL_inputInvoiceStarGift2;
                            ArrayList<TLRPC.TL_labeledPrice> arrayList = tL_payments_paymentFormStarGift.invoice.prices;
                            int size = arrayList.size();
                            int i = 0;
                            final long j3 = 0;
                            while (i < size) {
                                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
                                i++;
                                j3 += tL_labeledPrice.amount;
                            }
                            final zfb zfbVar2 = zfb.this;
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(zfbVar2.a);
                            final Context context4 = context3;
                            final z6c z6cVar2 = z6cVar;
                            final String str3 = str;
                            final TL_stars.StarGift starGift3 = starGift2;
                            final boolean z6 = z3;
                            final boolean z7 = z4;
                            final long j4 = j2;
                            final TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                            connectionsManager.sendRequest(tLMethod_payments_sendStarsForm, new RequestDelegate() {
                                @Override
                                public final void run(final TLObject tLObject3, final TLRPC.TL_error tL_error3) {
                                    final zfb zfbVar3 = zfb.this;
                                    final cma cmaVar4 = cmaVar3;
                                    final Context context5 = context4;
                                    final z6c z6cVar3 = z6cVar2;
                                    final long j5 = j3;
                                    final String str4 = str3;
                                    final TL_stars.StarGift starGift4 = starGift3;
                                    final boolean z8 = z6;
                                    final boolean z9 = z7;
                                    final long j6 = j4;
                                    final TLRPC.TL_textWithEntities tL_textWithEntities4 = tL_textWithEntities3;
                                    cn.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            b61 Y;
                                            String str5;
                                            SpannableStringBuilder spannableStringBuilder;
                                            af6 af6Var;
                                            ?? r10;
                                            String str6;
                                            zfb zfbVar4 = zfb.this;
                                            TLObject tLObject4 = tLObject3;
                                            TLRPC.TL_error tL_error4 = tL_error3;
                                            cma cmaVar5 = cmaVar4;
                                            Context context6 = context5;
                                            z6c z6cVar4 = z6cVar3;
                                            long j7 = j5;
                                            String str7 = str4;
                                            TL_stars.StarGift starGift5 = starGift4;
                                            boolean z10 = z8;
                                            boolean z11 = z9;
                                            long j8 = j6;
                                            TLRPC.TL_textWithEntities tL_textWithEntities5 = tL_textWithEntities4;
                                            e R = LaunchActivity.R();
                                            if (R != null && R.visibleDialog == null) {
                                                Y = b61.b0(R);
                                            } else {
                                                Y = b61.Y();
                                            }
                                            if (!(tLObject4 instanceof TLRPC.TL_payments_paymentResult)) {
                                                if (tL_error4 != null) {
                                                    if ("BALANCE_TOO_LOW".equals(tL_error4.text)) {
                                                        if (!cq7.w1(zfbVar4.a).o5()) {
                                                            cmaVar5.a(Boolean.FALSE, null);
                                                            zfb.d0(context6, z6cVar4);
                                                            return;
                                                        }
                                                        boolean[] zArr = {false};
                                                        thb thbVar = new thb(context6, z6cVar4, j7, 6, str7, new bfb(zfbVar4, zArr, starGift5, z10, z11, j8, tL_textWithEntities5, cmaVar5), 0L);
                                                        thbVar.setOnDismissListener(new ch(cmaVar5, zArr, (byte) 16));
                                                        thbVar.show();
                                                        return;
                                                    } else if ("STARGIFT_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        cmaVar5.a(Boolean.FALSE, "STARGIFT_USAGE_LIMITED");
                                                        return;
                                                    } else if ("STARGIFT_USER_USAGE_LIMITED".equals(tL_error4.text)) {
                                                        cmaVar5.a(Boolean.FALSE, "STARGIFT_USER_USAGE_LIMITED");
                                                        return;
                                                    }
                                                }
                                                cmaVar5.a(Boolean.FALSE, null);
                                                if (tL_error4 != null) {
                                                    str6 = tL_error4.text;
                                                } else {
                                                    str6 = "FAILED_SEND_STARS";
                                                }
                                                Y.Q(2131624012, 36, uo6.a0(null, null, 2131743327, str6)).j();
                                                return;
                                            }
                                            Utilities.d.b(new veb(zfbVar4, (TLRPC.TL_payments_paymentResult) tLObject4, (byte) 2));
                                            zfbVar4.D = false;
                                            zfbVar4.E = true;
                                            zfbVar4.G = 0L;
                                            zfbVar4.U();
                                            zfbVar4.M(j8);
                                            zfbVar4.Q(true);
                                            cmaVar5.a(Boolean.TRUE, null);
                                            im0 b = km0.a(zfbVar4.a).b();
                                            if (b != null && b.a(j8)) {
                                                cq7.w1(zfbVar4.a).d4.edit().putBoolean(Calendar.getInstance().get(1) + "bdayhint_" + j8, false).apply();
                                            }
                                            if (starGift5 != null && starGift5.limited_per_user) {
                                                int i2 = starGift5.per_user_remains - 1;
                                                starGift5.per_user_remains = i2;
                                                spannableStringBuilder = cn.W2(uo6.H(',', "Gift2SentRemainsLimit", Math.max(0, i2)));
                                                str5 = str7;
                                            } else {
                                                str5 = str7;
                                                spannableStringBuilder = null;
                                            }
                                            if (j8 < 0) {
                                                long j9 = -j8;
                                                TLRPC.ChatFull P0 = cq7.w1(zfbVar4.a).P0(j9);
                                                if (P0 != null) {
                                                    P0.stargifts_count++;
                                                    P0.flags2 |= 262144;
                                                    cq7.w1(zfbVar4.a).h4(P0);
                                                }
                                                if (R instanceof ProfileActivity) {
                                                    ProfileActivity profileActivity = (ProfileActivity) R;
                                                    if (profileActivity.a() == j8) {
                                                        g69 g69Var = profileActivity.R;
                                                        if (g69Var != null) {
                                                            g69Var.S1(true);
                                                            profileActivity.R.l1(14);
                                                            r10 = 0;
                                                            profileActivity.H3(false);
                                                        } else {
                                                            r10 = 0;
                                                        }
                                                        b61 b0 = b61.b0(R);
                                                        TLRPC.Document document = starGift5.sticker;
                                                        String M0 = uo6.M0(2131744562, null);
                                                        if (spannableStringBuilder == null) {
                                                            Object[] objArr = new Object[1];
                                                            objArr[r10] = str5;
                                                            spannableStringBuilder = cn.W2(uo6.G((int) j7, "StarsGiftCompletedChannelText", objArr));
                                                        }
                                                        b0.s(document, M0, spannableStringBuilder).k(r10);
                                                    }
                                                }
                                                Bundle bundle = new Bundle();
                                                bundle.putLong("chat_id", j9);
                                                bundle.putBoolean("open_gifts", true);
                                                ProfileActivity profileActivity2 = new ProfileActivity(bundle, null);
                                                profileActivity2.whenFullyVisible(new dn7(profileActivity2, starGift5, spannableStringBuilder, j7, str5, (byte) 19));
                                                R.presentFragment(profileActivity2);
                                            } else if ((R instanceof wx1) && ((wx1) R).a() == j8) {
                                                b61 b02 = b61.b0(R);
                                                TLRPC.Document document2 = starGift5.sticker;
                                                String M02 = uo6.M0(2131744562, null);
                                                if (spannableStringBuilder == null) {
                                                    spannableStringBuilder = cn.W2(uo6.G((int) j7, "StarsGiftCompletedText", new Object[0]));
                                                }
                                                b02.s(document2, M02, spannableStringBuilder).k(true);
                                            } else {
                                                v28 f = v28.f(zfbVar4.a);
                                                int i3 = v28.u;
                                                Long valueOf = Long.valueOf(j8);
                                                Boolean bool = Boolean.FALSE;
                                                f.k(i3, valueOf, bool);
                                                v28.f(zfbVar4.a).k(v28.t, Long.valueOf(j8), bool);
                                                wx1 oa = wx1.oa(j8);
                                                oa.whenFullyVisible(new th9(oa, starGift5, spannableStringBuilder, j7, (byte) 7));
                                                R.presentFragment(oa);
                                            }
                                            cq7.w1(zfbVar4.a).d4.edit().putBoolean("show_gift_for_" + j8, true).putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + j8, true).apply();
                                            LaunchActivity launchActivity = LaunchActivity.N1;
                                            if (launchActivity != null && (af6Var = launchActivity.z0) != null) {
                                                af6Var.c(true);
                                            }
                                        }
                                    });
                                }
                            });
                        }
                    });
                }
            });
        }
    }

    public final void g0(LaunchActivity launchActivity, long j, String str) {
        if (m().amount < j && j > 0) {
            new thb(launchActivity, null, j, 4, str, new wd((byte) 10), 0L).show();
            return;
        }
        e T2 = LaunchActivity.T();
        if (T2 == null) {
            return;
        }
        u51 K = b61.b0(T2).K(2131624238, uo6.M0(2131744417, null), uo6.M0(2131744416, null), new ebb((byte) 3));
        K.j = 5000;
        K.k(true);
    }

    public final void h0(final long j, final long j2, boolean z, final boolean z2) {
        TLMethod_account_toggleNoPaidMessagesException tLMethod_account_toggleNoPaidMessagesException = new TLMethod_account_toggleNoPaidMessagesException();
        int i = this.a;
        tLMethod_account_toggleNoPaidMessagesException.user_id = cq7.w1(i).s1(j);
        if (j2 != 0) {
            tLMethod_account_toggleNoPaidMessagesException.parent_peer = cq7.w1(i).n1(j2);
        }
        tLMethod_account_toggleNoPaidMessagesException.refund_charged = z;
        tLMethod_account_toggleNoPaidMessagesException.require_payment = !z2;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_toggleNoPaidMessagesException, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                cn.g3(new kr7(zfb.this, tLObject, j2, j, z2));
            }
        });
    }

    public final void i0(String str, TLRPC.ChatInvite chatInvite, vwc vwcVar) {
        String str2;
        if (chatInvite != null && chatInvite.subscription_pricing != null) {
            Context context = LaunchActivity.N1;
            if (context == null) {
                context = a.b;
            }
            Context context2 = context;
            z6c F = F();
            long j = chatInvite.subscription_pricing.amount;
            if (context2 != null) {
                int i = yuc.w0;
                boolean[] zArr = {false};
                mfb mfbVar = new mfb(this, j, i, zArr, vwcVar, context2, F, chatInvite, str);
                xab xabVar = new xab(this, zArr, vwcVar);
                h01 h = hd9.h(1, F, context2, false);
                LinearLayout j2 = hd9.j(context2, 1);
                j2.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(8.0f));
                FrameLayout frameLayout = new FrameLayout(context2);
                frameLayout.addView(new jhb(context2, 40, 0), eff.c(-1.0f, -1));
                yg0 yg0Var = new yg0(context2);
                yg0Var.setRoundRadius(cn.M(80.0f));
                le0 le0Var = new le0((z6c) null);
                le0Var.r(chatInvite.color);
                String str3 = chatInvite.title;
                le0Var.A = true;
                le0Var.n = (byte) 0;
                le0Var.m = false;
                le0.a(str3, null, null, le0Var.q);
                TLRPC.Photo photo = chatInvite.photo;
                if (photo != null) {
                    yg0Var.m(tz5.i(mk4.y(photo.sizes, cn.M(80.0f), false, null, false), chatInvite.photo), "80_80", le0Var, chatInvite);
                } else {
                    yg0Var.setImageDrawable(le0Var);
                }
                frameLayout.addView(yg0Var, eff.e(80, 80, 17));
                Drawable drawable = context2.getResources().getDrawable(2131232792);
                int i2 = d7c.b5;
                f8c.x(frameLayout, drawable, i2, F, PorterDuff.Mode.SRC_IN);
                Drawable drawable2 = context2.getResources().getDrawable(2131232791);
                ImageView imageView = new ImageView(context2);
                imageView.setImageDrawable(drawable);
                frameLayout.addView(imageView, eff.e(26, 26, 17));
                imageView.setTranslationX(cn.M(26.0f));
                imageView.setTranslationY(cn.M(26.0f));
                imageView.setScaleX(1.2f);
                imageView.setScaleY(1.2f);
                ImageView imageView2 = new ImageView(context2);
                imageView2.setImageDrawable(drawable2);
                frameLayout.addView(imageView2, eff.e(26, 26, 17));
                imageView2.setTranslationX(cn.M(26.0f));
                imageView2.setTranslationY(cn.M(26.0f));
                shb shbVar = new shb(i, F, context2);
                slf.a(shbVar);
                shbVar.setOnClickListener(new ygb(shbVar, (byte) 0));
                frameLayout.addView(shbVar, eff.d(-2, -2.0f, 53, 0.0f, 0.0f, -8.0f, 0.0f));
                j2.addView(frameLayout, eff.r(-1, 117, 7));
                TextView k = hd9.k(context2, 1, 20.0f);
                k.setTypeface(cn.o());
                int i3 = d7c.d5;
                k09.y(k, i3, F, null, 2131744465);
                k.setGravity(17);
                TextView l = hd9.l(j2, k, eff.t(-2, -2, 1, 0, 8, 0, 0), context2);
                l.setTextSize(1, 14.0f);
                f8c.X(l, i3, F);
                TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                int i4 = tL_starsSubscriptionPricing.period;
                if (i4 == 2592000) {
                    l.setText(cn.W2(uo6.G((int) tL_starsSubscriptionPricing.amount, "StarsSubscribeText", chatInvite.title)));
                } else {
                    if (i4 == 300) {
                        str2 = "5 minutes";
                    } else {
                        str2 = "a minute";
                    }
                    l.setText(cn.W2(uo6.G((int) tL_starsSubscriptionPricing.amount, "StarsSubscribeTextTest", chatInvite.title, str2)));
                }
                l.setMaxWidth(ss5.a(l.getText(), l.getPaint()));
                l.setGravity(17);
                j2.addView(l, eff.t(-2, -2, 1, 0, 6, 0, 22));
                if (!TextUtils.isEmpty(chatInvite.about)) {
                    TextView textView = new TextView(context2);
                    textView.setTextSize(1, 14.0f);
                    f8c.X(textView, i3, F);
                    textView.setText(s24.m(chatInvite.about, textView.getPaint().getFontMetricsInt(), false, null, 0));
                    textView.setGravity(17);
                    j2.addView(textView, eff.t(-2, -2, 1, 0, 6, 0, 22));
                }
                d81 d81Var = new d81(F, context2, true);
                d81Var.i(uo6.M0(2131744474, null), false, true);
                j2.addView(d81Var, eff.o(-1, 48));
                tj6 tj6Var = new tj6(context2, F);
                tj6Var.setText(cn.R2(uo6.M0(2131744473, null), -1, 0, new zi1(context2, (byte) 19), null));
                tj6Var.setGravity(17);
                tj6Var.setTextSize(1, 13.0f);
                f8c.X(tj6Var, d7c.v6, F);
                f8c.G(tj6Var, d7c.Rc, F);
                j2.addView(tj6Var, eff.t(-1, -2, 49, 14, 14, 14, 6));
                h.Q = j2;
                d81Var.setOnClickListener(new o75(mfbVar, h, d81Var, (byte) 22));
                h.setOnDismissListener(new fq8(xabVar, (byte) 9));
                h.H(i2);
                e T2 = LaunchActivity.T();
                if (!cn.S1() && T2 != null && !cn.w1(T2)) {
                    h.U(T2);
                }
                h.show();
            }
        }
    }

    public final void j0(TL_stars.StarsAmount starsAmount) {
        boolean equals = this.f.equals(starsAmount);
        int i = v28.E3;
        int i2 = this.a;
        if (!equals) {
            this.f = starsAmount;
            this.g = 0L;
            v28.f(i2).k(i, new Object[0]);
        } else if (this.g != 0) {
            this.g = 0L;
            v28.f(i2).k(i, new Object[0]);
        }
    }

    public final TL_stars.SavedStarGift k(long j) {
        TL_stars.StarGift starGift;
        int i = 0;
        while (true) {
            LongSparseArray longSparseArray = this.L;
            if (i < longSparseArray.size()) {
                qfb qfbVar = (qfb) longSparseArray.valueAt(i);
                for (int i2 = 0; i2 < qfbVar.l.size(); i2++) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) qfbVar.l.get(i2);
                    if (savedStarGift != null && (starGift = savedStarGift.gift) != null && starGift.id == j) {
                        return savedStarGift;
                    }
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public final void k0(final qh7 qh7Var, final long j, final Runnable runnable, final boolean z) {
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia;
        if (qh7Var == null) {
            runnable.run();
            return;
        }
        final long E0 = qh7.E0(qh7Var.k);
        final int i1 = qh7Var.i1();
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) qh7Var.k.media;
        TLMethod_messages_editMessage tLMethod_messages_editMessage = new TLMethod_messages_editMessage();
        int i = this.a;
        tLMethod_messages_editMessage.peer = cq7.w1(i).n1(E0);
        tLMethod_messages_editMessage.flags |= 32768;
        tLMethod_messages_editMessage.schedule_date = qh7Var.k.date;
        tLMethod_messages_editMessage.id = i1;
        TLRPC.TL_inputMediaPaidMedia tL_inputMediaPaidMedia = new TLRPC.TL_inputMediaPaidMedia();
        tL_inputMediaPaidMedia.stars_amount = j;
        int i2 = 0;
        while (i2 < tL_messageMediaPaidMedia2.extended_media.size()) {
            TLRPC.MessageExtendedMedia messageExtendedMedia = tL_messageMediaPaidMedia2.extended_media.get(i2);
            if (!(messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia)) {
                runnable.run();
                return;
            }
            TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                TLRPC.TL_inputMediaPhoto tL_inputMediaPhoto = new TLRPC.TL_inputMediaPhoto();
                TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) messageMedia).photo;
                tL_messageMediaPaidMedia = tL_messageMediaPaidMedia2;
                tL_inputPhoto.id = photo.id;
                tL_inputPhoto.access_hash = photo.access_hash;
                tL_inputPhoto.file_reference = photo.file_reference;
                tL_inputMediaPhoto.id = tL_inputPhoto;
                tL_inputMediaPaidMedia.extended_media.add(tL_inputMediaPhoto);
            } else {
                tL_messageMediaPaidMedia = tL_messageMediaPaidMedia2;
                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) messageMedia).document;
                    tL_inputDocument.id = document.id;
                    tL_inputDocument.access_hash = document.access_hash;
                    tL_inputDocument.file_reference = document.file_reference;
                    tL_inputMediaDocument.id = tL_inputDocument;
                    tL_inputMediaPaidMedia.extended_media.add(tL_inputMediaDocument);
                }
            }
            i2++;
            tL_messageMediaPaidMedia2 = tL_messageMediaPaidMedia;
        }
        tLMethod_messages_editMessage.media = tL_inputMediaPaidMedia;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_editMessage, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                cn.g3(new hq7(zfb.this, tLObject, runnable, tL_error, z, E0, i1, qh7Var, j));
            }
        });
    }

    public final TL_stars.StarsAmount m() {
        return n(null, true, false);
    }

    public final TL_stars.StarsAmount n(Runnable runnable, boolean z, boolean z2) {
        if (((!this.e || System.currentTimeMillis() - this.c > 60000) && !this.d) || z2) {
            this.d = true;
            TLMethod_payments_getStarsStatus tLMethod_payments_getStarsStatus = new TLMethod_payments_getStarsStatus();
            tLMethod_payments_getStarsStatus.ton = this.b;
            tLMethod_payments_getStarsStatus.peer = new TLRPC.TL_inputPeerSelf();
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getStarsStatus, new g3b(this, runnable, (byte) 5));
        }
        if (z && this.g > 0) {
            jl n = jl.n(this.f);
            return jl.h(Math.max(0L, n.a() - this.g), n.a).q();
        }
        return this.f;
    }

    public final void o(Runnable runnable) {
        n(runnable, true, false);
    }

    public final jl p() {
        kl klVar;
        jl m = jl.m(m());
        if (m == null) {
            if (this.b) {
                klVar = kl.b;
            } else {
                klVar = kl.a;
            }
            return jl.j(0L, klVar);
        }
        return m;
    }

    public final ArrayList r() {
        if (!this.k && !this.l) {
            this.k = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod_payments_getStarsGiftOptions(), new dfb(this, (byte) 3));
            return this.m;
        }
        return this.m;
    }

    public final ArrayList s() {
        if (!this.n && !this.o) {
            this.n = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod_payments_getStarsGiveawayOptions(), new dfb(this, (byte) 4));
            return this.p;
        }
        return this.p;
    }

    public final ArrayList w() {
        if (!this.h && !this.i) {
            this.h = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TLMethod_payments_getStarsTopupOptions(), new dfb(this, (byte) 1));
            return this.j;
        }
        return this.j;
    }

    public final long x(qh7 qh7Var) {
        Long D1;
        Long l;
        xfb xfbVar = this.B;
        if (xfbVar != null && xfbVar.a.equals(sfb.b(qh7Var)) && (l = this.B.n) != null) {
            return l.longValue();
        }
        if (qh7Var == null) {
            D1 = null;
        } else {
            D1 = qh7Var.D1();
        }
        if (D1 != null) {
            return D1.longValue();
        }
        Long B1 = cq7.w1(this.a).B1();
        if (B1 != null) {
            return B1.longValue();
        }
        return 0L;
    }

    public final long y(sfb sfbVar, TLRPC.TL_messageReactions tL_messageReactions) {
        ArrayList<TLRPC.MessageReactor> arrayList;
        Long l;
        xfb xfbVar = this.B;
        if (xfbVar != null && xfbVar.a.equals(sfbVar) && (l = this.B.n) != null) {
            return l.longValue();
        }
        Long l2 = null;
        if (tL_messageReactions != null && (arrayList = tL_messageReactions.top_reactors) != null) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                TLRPC.MessageReactor messageReactor = arrayList.get(i);
                i++;
                TLRPC.MessageReactor messageReactor2 = messageReactor;
                if (messageReactor2 != null && messageReactor2.my) {
                    if (messageReactor2.anonymous) {
                        l2 = 2666000L;
                        break;
                    }
                    TLRPC.Peer peer = messageReactor2.peer_id;
                    if (peer != null) {
                        l2 = Long.valueOf(im3.n(peer));
                        break;
                    }
                }
            }
        }
        if (l2 != null) {
            return l2.longValue();
        }
        Long B1 = cq7.w1(this.a).B1();
        if (B1 != null) {
            return B1.longValue();
        }
        return 0L;
    }

    public final void z(long j, long j2, cxc cxcVar) {
        TLMethod_account_getPaidMessagesRevenue tLMethod_account_getPaidMessagesRevenue = new TLMethod_account_getPaidMessagesRevenue();
        int i = this.a;
        tLMethod_account_getPaidMessagesRevenue.user_id = cq7.w1(i).s1(j);
        if (j2 != 0) {
            tLMethod_account_getPaidMessagesRevenue.parent_peer = cq7.w1(i).n1(j2);
        }
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPaidMessagesRevenue, new wj1(cxcVar, (byte) 2));
    }
}
