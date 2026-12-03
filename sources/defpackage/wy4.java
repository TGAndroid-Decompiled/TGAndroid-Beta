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
public final class wy4 extends og0 {
    public static volatile wy4[] h = new wy4[4];
    public final dm4 a;
    public final LongSparseArray b;
    public final ArrayList c;
    public boolean d;
    public final LongSparseArray e;
    public final ae9 f;

    public wy4(int i) {
        super(i);
        this.a = new dm4((byte) 21);
        this.b = new LongSparseArray();
        this.c = new ArrayList();
        this.e = new LongSparseArray();
        this.f = new ae9(0, false);
    }

    public static wy4 c(int i) {
        wy4 wy4Var;
        wy4 wy4Var2 = h[i];
        if (wy4Var2 == null) {
            synchronized (wy4.class) {
                wy4Var = h[i];
                if (wy4Var == null) {
                    wy4[] wy4VarArr = h;
                    wy4 wy4Var3 = new wy4(i);
                    wy4VarArr[i] = wy4Var3;
                    wy4Var = wy4Var3;
                }
            }
            return wy4Var;
        }
        return wy4Var2;
    }

    public final void a(TL_stars.StarGift starGift, TL_stars.StarGiftAuctionState starGiftAuctionState, TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState) {
        ty4 d = d(starGift.id);
        sy4 sy4Var = d.b;
        if (sy4Var == null) {
            sy4 sy4Var2 = new sy4(this.currentAccount, starGift, starGiftAuctionState, tL_StarGiftAuctionUserState);
            d.b = sy4Var2;
            sy4Var2.h = d.c;
        } else {
            sy4Var.d = starGift;
            sy4Var.a(starGiftAuctionState);
            sy4 sy4Var3 = d.b;
            sy4Var3.e = tL_StarGiftAuctionUserState;
            sy4Var3.h();
        }
        o();
        g(starGift.id);
    }

    public final sy4 b(long j) {
        ty4 ty4Var = (ty4) this.b.get(j);
        if (ty4Var != null) {
            return ty4Var.b;
        }
        return null;
    }

    public final ty4 d(long j) {
        LongSparseArray longSparseArray = this.b;
        ty4 ty4Var = (ty4) longSparseArray.get(j);
        if (ty4Var == null) {
            ty4 ty4Var2 = new ty4(j);
            longSparseArray.put(j, ty4Var2);
            return ty4Var2;
        }
        return ty4Var;
    }

    public final void e(long j, pic picVar) {
        sy4 sy4Var;
        ty4 ty4Var = (ty4) this.b.get(j);
        if (ty4Var != null && (sy4Var = ty4Var.b) != null) {
            ArrayList arrayList = ty4Var.g;
            if (arrayList != null && sy4Var.e.acquired_count == arrayList.size()) {
                picVar.a(ty4Var.g);
                return;
            }
            TL_payments.TL_getStarGiftAuctionAcquiredGifts tL_getStarGiftAuctionAcquiredGifts = new TL_payments.TL_getStarGiftAuctionAcquiredGifts();
            tL_getStarGiftAuctionAcquiredGifts.gift_id = j;
            getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionAcquiredGifts, new pc((byte) 0), new p(this, picVar, ty4Var, (byte) 9));
            return;
        }
        picVar.a(null);
    }

    public final void f(long j, TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState) {
        a(tL_StarGiftAuctionState.gift, tL_StarGiftAuctionState.state, tL_StarGiftAuctionState.user_state);
        ty4 ty4Var = (ty4) this.b.get(j);
        if (ty4Var != null && ty4Var.e) {
            kg2 kg2Var = new kg2(this, ty4Var, j, (byte) 22);
            ty4Var.d = kg2Var;
            ol.e3(kg2Var, tL_StarGiftAuctionState.timeout * 1000);
        }
    }

    public final void g(long j) {
        Iterator it;
        sy4 b = b(j);
        dm4 dm4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) dm4Var.c)) {
            ae9 ae9Var = (ae9) ((HashMap) dm4Var.c).get(valueOf);
            if (ae9Var != null) {
                it = ae9Var.iterator();
            } else {
                it = null;
            }
        }
        if (b != null && it != null) {
            while (it.hasNext()) {
                ((vy4) it.next()).q(b);
            }
        }
    }

    public final void h(TL_update.TL_updateStarGiftAuctionState tL_updateStarGiftAuctionState) {
        sy4 sy4Var;
        ty4 ty4Var = (ty4) this.b.get(tL_updateStarGiftAuctionState.gift_id);
        if (ty4Var != null && (sy4Var = ty4Var.b) != null && sy4Var.a(tL_updateStarGiftAuctionState.state)) {
            o();
            g(ty4Var.a);
        }
    }

    public final void i(TL_update.TL_updateStarGiftAuctionUserState tL_updateStarGiftAuctionUserState) {
        sy4 sy4Var;
        ty4 ty4Var = (ty4) this.b.get(tL_updateStarGiftAuctionUserState.gift_id);
        if (ty4Var != null && (sy4Var = ty4Var.b) != null) {
            sy4Var.e = tL_updateStarGiftAuctionUserState.user_state;
            sy4Var.h();
            o();
            g(ty4Var.a);
        }
    }

    public final void j(long j, pic picVar) {
        TL_stars.getStarGiftUpgradeAttributes getstargiftupgradeattributes = new TL_stars.getStarGiftUpgradeAttributes();
        getstargiftupgradeattributes.gift_id = j;
        getConnectionsManager().sendRequestTyped(getstargiftupgradeattributes, new pc((byte) 0), new ry4(picVar, (byte) 0));
    }

    public final void k(long j, rz rzVar, long j2, iz izVar) {
        boolean z;
        ty4 ty4Var = (ty4) this.b.get(j);
        if (ty4Var != null && !ty4Var.f) {
            if (!b3b.v(this.currentAccount, false).e) {
                b3b.v(this.currentAccount, false).o(new py4(this, izVar, j, rzVar, j2));
                return;
            }
            sy4 sy4Var = ty4Var.b;
            if (sy4Var != null && sy4Var.e.bid_amount > 0) {
                z = true;
            } else {
                z = false;
            }
            ty4Var.f = true;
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
            getConnectionsManager().sendRequestTyped(tL_payments_getPaymentForm, new pc((byte) 0), new lv0(this, izVar, ty4Var, tL_payments_getPaymentForm, (byte) 1));
            return;
        }
        izVar.a(Boolean.FALSE, null);
    }

    public final sy4 l(long j, vy4 vy4Var) {
        dm4 dm4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) dm4Var.c)) {
            ae9 ae9Var = (ae9) ((HashMap) dm4Var.c).get(valueOf);
            if (ae9Var == null) {
                ae9Var = (ae9) dm4Var.b;
                if (ae9Var != null) {
                    dm4Var.b = ae9Var.h;
                    ae9Var.h = null;
                } else {
                    ae9Var = new ae9(0, false);
                }
                ((HashMap) dm4Var.c).put(valueOf, ae9Var);
            }
            ae9Var.add(vy4Var);
        }
        m(j);
        return b(j);
    }

    public final void m(long j) {
        int i;
        ty4 d = d(j);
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
        sy4 sy4Var = d.b;
        if (sy4Var != null) {
            if (sy4Var.f()) {
                i = Integer.MAX_VALUE;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = sy4Var.f;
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

    public final void n(long j, vy4 vy4Var) {
        dm4 dm4Var = this.a;
        Long valueOf = Long.valueOf(j);
        synchronized (((HashMap) dm4Var.c)) {
            ae9 ae9Var = (ae9) ((HashMap) dm4Var.c).get(valueOf);
            if (ae9Var != null) {
                ae9Var.remove(vy4Var);
                if (ae9Var.isEmpty()) {
                    ((HashMap) dm4Var.c).remove(valueOf);
                    ae9Var.h = (ae9) dm4Var.b;
                    dm4Var.b = ae9Var;
                }
            }
        }
        ty4 ty4Var = (ty4) this.b.get(j);
        if (ty4Var != null) {
            ty4Var.e = this.a.q(Long.valueOf(j));
            kg2 kg2Var = ty4Var.d;
            if (kg2Var != null) {
                ol.r(kg2Var);
                ty4Var.d = null;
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
            ty4 ty4Var = (ty4) longSparseArray.valueAt(i);
            sy4 sy4Var = ty4Var.b;
            if (sy4Var != null && !sy4Var.f()) {
                sy4 sy4Var2 = ty4Var.b;
                if (sy4Var2.e.bid_amount > 0) {
                    arrayList.add(sy4Var2);
                }
            }
        }
        List.EL.sort(arrayList, Comparator$CC.comparingInt(new um((byte) 5)));
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((uy4) it.next()).c(arrayList);
        }
        ds7.f(this.currentAccount).k(ds7.S3, new Object[0]);
    }
}
