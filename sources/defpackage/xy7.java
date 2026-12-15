package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class xy7 implements zmc {
    public final byte a = 1;
    public final Context b;
    public final int c;
    public final ayb d;
    public final Object e;
    public final TLObject f;
    public final Object g;
    public final Object h;

    public xy7(Context context, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx, x85 x85Var, ayb aybVar, m41 m41Var) {
        this.b = context;
        this.c = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = tL_payments_starGiftOnchainOfferTx;
        this.g = x85Var;
        this.d = aybVar;
        this.h = m41Var;
    }

    @Override
    public final void a(Object obj) {
        byte b;
        String a0;
        String M0;
        byte b2 = this.a;
        Object obj2 = this.h;
        Object obj3 = this.g;
        TLObject tLObject = this.f;
        Object obj4 = this.e;
        switch (b2) {
            case 0:
                String str = (String) obj;
                de deVar = new de(3, null, this.b);
                deVar.r(200L);
                TLRPC.TL_messages_checkUrlAuthMatchCode tL_messages_checkUrlAuthMatchCode = new TLRPC.TL_messages_checkUrlAuthMatchCode();
                ((String[]) obj4)[0] = str;
                tL_messages_checkUrlAuthMatchCode.match_code = str;
                tL_messages_checkUrlAuthMatchCode.url = ((TLRPC.TL_messages_requestUrlAuth) tLObject).url;
                ConnectionsManager.getInstance(this.c).sendRequestTyped(tL_messages_checkUrlAuthMatchCode, new tc((byte) 0), new wv0(deVar, (ca5) obj3, (String) obj2, this.d, (byte) 14));
                return;
            default:
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj4;
                TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) tLObject;
                final x85 x85Var = (x85) obj3;
                final m41 m41Var = (m41) obj2;
                final long longValue = ((Long) obj).longValue();
                long j = tL_payments_starGiftOnchainOfferTx.fine;
                if (j <= 0) {
                    j = 0;
                }
                long max = Math.max(0L, tL_messageActionStarGiftOnchainOffer.amount - j);
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i > 0) {
                    b = 0;
                    a0 = ii6.a0(null, null, 2131749478, w18.n(j), w18.n(max));
                } else {
                    b = 0;
                    a0 = ii6.a0(null, null, 2131749476, w18.n(max));
                }
                SpannableStringBuilder V2 = bm.V2(a0);
                if (i > 0) {
                    String n = w18.n(j);
                    Object[] objArr = new Object[1];
                    objArr[b] = n;
                    M0 = ii6.a0(null, null, 2131749477, objArr);
                } else {
                    M0 = ii6.M0(2131749480, null);
                }
                TL_wallet.walletOnchainGiftActionOfferCancel walletonchaingiftactionoffercancel = new TL_wallet.walletOnchainGiftActionOfferCancel();
                walletonchaingiftactionoffercancel.offer_address = tL_messageActionStarGiftOnchainOffer.offer_address;
                int i2 = walletonchaingiftactionoffercancel.flags;
                walletonchaingiftactionoffercancel.flags = i2 | 2;
                walletonchaingiftactionoffercancel.price = tL_messageActionStarGiftOnchainOffer.amount;
                walletonchaingiftactionoffercancel.refund_amount = max;
                long j2 = tL_payments_starGiftOnchainOfferTx.fine;
                if (j2 > 0) {
                    walletonchaingiftactionoffercancel.flags = i2 | 6;
                    walletonchaingiftactionoffercancel.fine = j2;
                }
                TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer.gift;
                x85Var.h = walletonchaingiftactionoffercancel;
                x85Var.i = starGift;
                final long j3 = tL_messageActionStarGiftOnchainOffer.offer_id;
                final boolean[] zArr = new boolean[1];
                e18.j(j3, Long.MAX_VALUE);
                final ayb aybVar = this.d;
                final Context context = this.b;
                byte b3 = b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b3, aybVar, context);
                y08 y08Var = new y08(zArr, j3, b3);
                de deVar2 = alertDialog$Builder.a;
                deVar2.setOnDismissListener(y08Var);
                deVar2.S = ii6.M0(2131749474, null);
                deVar2.U = V2;
                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                final int i3 = this.c;
                alertDialog$Builder.j(M0, new vd() {
                    @Override
                    public final void o(de deVar3, int i4) {
                        x85 x85Var2 = x85Var;
                        Context context2 = context;
                        int i5 = i3;
                        ayb aybVar2 = aybVar;
                        if (!v08.T0(context2, i5, aybVar2, x85Var2.b + longValue, 2131749543)) {
                            return;
                        }
                        u11 h = deVar3.h(i4, true, true);
                        h.d();
                        gj7 gj7Var = new gj7(new boolean[1], h, deVar3, (byte) 23);
                        zArr[0] = true;
                        HashSet hashSet = e18.b;
                        long j4 = j3;
                        hashSet.add(Long.valueOf(j4));
                        e18.j(j4, 300000L);
                        c.D(i5).t0(x85Var2, new ph1(j4, gj7Var, context2, i5, aybVar2, m41Var), new xec(gj7Var, j4, tL_messageActionStarGiftOnchainOffer, (byte) 5), new hu(j4, gj7Var, (byte) 22));
                    }
                });
                alertDialog$Builder.o();
                return;
        }
    }

    public xy7(Context context, String[] strArr, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, int i, ca5 ca5Var, String str, ayb aybVar) {
        this.b = context;
        this.e = strArr;
        this.f = tL_messages_requestUrlAuth;
        this.c = i;
        this.g = ca5Var;
        this.h = str;
        this.d = aybVar;
    }
}
