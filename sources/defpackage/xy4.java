package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import j$.util.Comparator$CC;
import j$.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
public final class xy4 extends og0 {
    public static volatile xy4[] h = new xy4[4];
    public final em4 a;
    public final LongSparseArray b;
    public final ArrayList c;
    public boolean d;
    public final LongSparseArray e;
    public final be9 f;

    public xy4(int i) {
        super(i);
        this.a = new em4((byte) 21);
        this.b = new LongSparseArray();
        this.c = new ArrayList();
        this.e = new LongSparseArray();
        this.f = new be9(0, false);
    }

    public static xy4 c(int i) {
        xy4 xy4Var;
        xy4 xy4Var2 = h[i];
        if (xy4Var2 == null) {
            synchronized (xy4.class) {
                xy4Var = h[i];
                if (xy4Var == null) {
                    xy4[] xy4VarArr = h;
                    xy4 xy4Var3 = new xy4(i);
                    xy4VarArr[i] = xy4Var3;
                    xy4Var = xy4Var3;
                }
            }
            return xy4Var;
        }
        return xy4Var2;
    }

    public final void a(TL_stars.StarGift starGift, TL_stars.StarGiftAuctionState starGiftAuctionState, TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState) {
        uy4 d = d(starGift.id);
        ty4 ty4Var = d.b;
        if (ty4Var == null) {
            ty4 ty4Var2 = new ty4(this.currentAccount, starGift, starGiftAuctionState, tL_StarGiftAuctionUserState);
            d.b = ty4Var2;
            ty4Var2.h = d.c;
        } else {
            ty4Var.d = starGift;
            ty4Var.a(starGiftAuctionState);
            ty4 ty4Var3 = d.b;
            ty4Var3.e = tL_StarGiftAuctionUserState;
            ty4Var3.h();
        }
        o();
        g(starGift.id);
    }

    public final ty4 b(long j) {
        uy4 uy4Var = (uy4) this.b.get(j);
        if (uy4Var != null) {
            return uy4Var.b;
        }
        return null;
    }

    public final uy4 d(long j) {
        LongSparseArray longSparseArray = this.b;
        uy4 uy4Var = (uy4) longSparseArray.get(j);
        if (uy4Var == null) {
            uy4 uy4Var2 = new uy4(j);
            longSparseArray.put(j, uy4Var2);
            return uy4Var2;
        }
        return uy4Var;
    }

    public final void e(long j, qic qicVar) {
        ty4 ty4Var;
        uy4 uy4Var = (uy4) this.b.get(j);
        if (uy4Var != null && (ty4Var = uy4Var.b) != null) {
            ArrayList arrayList = uy4Var.g;
            if (arrayList != null && ty4Var.e.acquired_count == arrayList.size()) {
                qicVar.a(uy4Var.g);
                return;
            }
            TL_payments.TL_getStarGiftAuctionAcquiredGifts tL_getStarGiftAuctionAcquiredGifts = new TL_payments.TL_getStarGiftAuctionAcquiredGifts();
            tL_getStarGiftAuctionAcquiredGifts.gift_id = j;
            getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionAcquiredGifts, new pc((byte) 0), new p(this, qicVar, uy4Var, (byte) 9));
            return;
        }
        qicVar.a(null);
    }

    public final void f(long j, TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState) {
        a(tL_StarGiftAuctionState.gift, tL_StarGiftAuctionState.state, tL_StarGiftAuctionState.user_state);
        uy4 uy4Var = (uy4) this.b.get(j);
        if (uy4Var != null && uy4Var.e) {
            kg2 kg2Var = new kg2(this, uy4Var, j, (byte) 22);
            uy4Var.d = kg2Var;
            ol.e3(kg2Var, tL_StarGiftAuctionState.timeout * 1000);
        }
    }

    public final void g(long j) {
        Iterator it;
        ty4 b = b(j);
        em4 em4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) em4Var.c)) {
            be9 be9Var = (be9) ((HashMap) em4Var.c).get(valueOf);
            if (be9Var != null) {
                it = be9Var.iterator();
            } else {
                it = null;
            }
        }
        if (b != null && it != null) {
            while (it.hasNext()) {
                ((wy4) it.next()).q(b);
            }
        }
    }

    public final void h(TL_update.TL_updateStarGiftAuctionState tL_updateStarGiftAuctionState) {
        ty4 ty4Var;
        uy4 uy4Var = (uy4) this.b.get(tL_updateStarGiftAuctionState.gift_id);
        if (uy4Var != null && (ty4Var = uy4Var.b) != null && ty4Var.a(tL_updateStarGiftAuctionState.state)) {
            o();
            g(uy4Var.a);
        }
    }

    public final void i(TL_update.TL_updateStarGiftAuctionUserState tL_updateStarGiftAuctionUserState) {
        ty4 ty4Var;
        uy4 uy4Var = (uy4) this.b.get(tL_updateStarGiftAuctionUserState.gift_id);
        if (uy4Var != null && (ty4Var = uy4Var.b) != null) {
            ty4Var.e = tL_updateStarGiftAuctionUserState.user_state;
            ty4Var.h();
            o();
            g(uy4Var.a);
        }
    }

    public final void j(long j, qic qicVar) {
        TL_stars.getStarGiftUpgradeAttributes getstargiftupgradeattributes = new TL_stars.getStarGiftUpgradeAttributes();
        getstargiftupgradeattributes.gift_id = j;
        getConnectionsManager().sendRequestTyped(getstargiftupgradeattributes, new pc((byte) 0), new sy4(qicVar, (byte) 0));
    }

    public final void k(long j, rz rzVar, long j2, iz izVar) {
        boolean z;
        uy4 uy4Var = (uy4) this.b.get(j);
        if (uy4Var != null && !uy4Var.f) {
            if (!c3b.v(this.currentAccount, false).e) {
                c3b.v(this.currentAccount, false).o(new qy4(this, izVar, j, rzVar, j2));
                return;
            }
            ty4 ty4Var = uy4Var.b;
            if (ty4Var != null && ty4Var.e.bid_amount > 0) {
                z = true;
            } else {
                z = false;
            }
            uy4Var.f = true;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            TLRPC.TL_inputInvoiceStarGiftAuctionBid tL_inputInvoiceStarGiftAuctionBid = new TLRPC.TL_inputInvoiceStarGiftAuctionBid();
            tL_inputInvoiceStarGiftAuctionBid.gift_id = j;
            tL_inputInvoiceStarGiftAuctionBid.bid_amount = j2;
            tL_inputInvoiceStarGiftAuctionBid.update_bid = z;
            if (rzVar != null) {
                long j3 = rzVar.a;
                if (j3 == 0) {
                    tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
                } else {
                    tL_inputInvoiceStarGiftAuctionBid.peer = getMessagesController().j1(j3);
                }
                tL_inputInvoiceStarGiftAuctionBid.message = rzVar.c;
                tL_inputInvoiceStarGiftAuctionBid.hide_name = rzVar.b;
            } else if (!z) {
                tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
                tL_inputInvoiceStarGiftAuctionBid.hide_name = false;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftAuctionBid;
            getConnectionsManager().sendRequestTyped(tL_payments_getPaymentForm, new pc((byte) 0), new lv0(this, izVar, uy4Var, tL_payments_getPaymentForm, (byte) 1));
            return;
        }
        izVar.a(Boolean.FALSE, null);
    }

    public final ty4 l(long j, wy4 wy4Var) {
        em4 em4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) em4Var.c)) {
            be9 be9Var = (be9) ((HashMap) em4Var.c).get(valueOf);
            if (be9Var == null) {
                be9Var = (be9) em4Var.b;
                if (be9Var != null) {
                    em4Var.b = be9Var.h;
                    be9Var.h = null;
                } else {
                    be9Var = new be9(0, false);
                }
                ((HashMap) em4Var.c).put(valueOf, be9Var);
            }
            be9Var.add(wy4Var);
        }
        m(j);
        return b(j);
    }

    public final void m(long j) {
        int i;
        uy4 d = d(j);
        d.e = true;
        kg2 kg2Var = d.d;
        if (kg2Var != null) {
            ol.r(kg2Var);
            d.d = null;
        }
        TL_payments.TL_getStarGiftAuctionState tL_getStarGiftAuctionState = new TL_payments.TL_getStarGiftAuctionState();
        TL_stars.TL_inputStarGiftAuction tL_inputStarGiftAuction = new TL_stars.TL_inputStarGiftAuction();
        tL_inputStarGiftAuction.gift_id = d.a;
        tL_getStarGiftAuctionState.auction = tL_inputStarGiftAuction;
        ty4 ty4Var = d.b;
        if (ty4Var != null) {
            if (ty4Var.f()) {
                i = Integer.MAX_VALUE;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = ty4Var.f;
                if (tL_starGiftAuctionState != null) {
                    i = tL_starGiftAuctionState.version;
                }
            }
            tL_getStarGiftAuctionState.version = i;
            getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new pc((byte) 0), new iz(this, j, (byte) 2));
        }
        i = 0;
        tL_getStarGiftAuctionState.version = i;
        getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new pc((byte) 0), new iz(this, j, (byte) 2));
    }

    public final void n(long j, wy4 wy4Var) {
        em4 em4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) em4Var.c)) {
            be9 be9Var = (be9) ((HashMap) em4Var.c).get(valueOf);
            if (be9Var != null) {
                be9Var.remove(wy4Var);
                if (be9Var.isEmpty()) {
                    ((HashMap) em4Var.c).remove(valueOf);
                    be9Var.h = (be9) em4Var.b;
                    em4Var.b = be9Var;
                }
            }
        }
        uy4 uy4Var = (uy4) this.b.get(j);
        if (uy4Var != null) {
            uy4Var.e = this.a.q(Long.valueOf(j));
            kg2 kg2Var = uy4Var.d;
            if (kg2Var != null) {
                ol.r(kg2Var);
                uy4Var.d = null;
            }
        }
    }

    public final void o() {
        SharedPreferences sharedPreferences = getMessagesController().Y3;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putLong("lastGiftAuctionTimeUpdate", System.currentTimeMillis()).apply();
        }
        ArrayList arrayList = this.c;
        arrayList.clear();
        LongSparseArray longSparseArray = this.b;
        int size = longSparseArray.size();
        for (int i = 0; i < size; i++) {
            uy4 uy4Var = (uy4) longSparseArray.valueAt(i);
            ty4 ty4Var = uy4Var.b;
            if (ty4Var != null && !ty4Var.f()) {
                ty4 ty4Var2 = uy4Var.b;
                if (ty4Var2.e.bid_amount > 0) {
                    arrayList.add(ty4Var2);
                }
            }
        }
        List.EL.sort(arrayList, Comparator$CC.comparingInt(new um((byte) 5)));
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((vy4) it.next()).c(arrayList);
        }
        es7.f(this.currentAccount).k(es7.S3, new Object[0]);
    }
}
