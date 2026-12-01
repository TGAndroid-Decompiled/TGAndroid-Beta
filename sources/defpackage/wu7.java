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
public final class wu7 implements shc {
    public final byte a = 1;
    public final Context b;
    public final int c;
    public final ysb d;
    public final Object e;
    public final TLObject f;
    public final Object g;
    public final Object h;

    public wu7(Context context, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx, q55 q55Var, ysb ysbVar, p31 p31Var) {
        this.b = context;
        this.c = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = tL_payments_starGiftOnchainOfferTx;
        this.g = q55Var;
        this.d = ysbVar;
        this.h = p31Var;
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
                hd hdVar = new hd(3, null, this.b);
                hdVar.q(200L);
                TLRPC.TL_messages_checkUrlAuthMatchCode tL_messages_checkUrlAuthMatchCode = new TLRPC.TL_messages_checkUrlAuthMatchCode();
                ((String[]) obj4)[0] = str;
                tL_messages_checkUrlAuthMatchCode.match_code = str;
                tL_messages_checkUrlAuthMatchCode.url = ((TLRPC.TL_messages_requestUrlAuth) tLObject).url;
                ConnectionsManager.getInstance(this.c).sendRequestTyped(tL_messages_checkUrlAuthMatchCode, new hc((byte) 0), new zu0(hdVar, (v65) obj3, (String) obj2, this.d, (byte) 14));
                return;
            default:
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj4;
                TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) tLObject;
                final q55 q55Var = (q55) obj3;
                final p31 p31Var = (p31) obj2;
                final long longValue = ((Long) obj).longValue();
                long j = tL_payments_starGiftOnchainOfferTx.fine;
                if (j <= 0) {
                    j = 0;
                }
                long max = Math.max(0L, tL_messageActionStarGiftOnchainOffer.amount - j);
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i > 0) {
                    b = 0;
                    a0 = ve6.a0(null, null, 2131749503, px7.l(j), px7.l(max));
                } else {
                    b = 0;
                    a0 = ve6.a0(null, null, 2131749501, px7.l(max));
                }
                SpannableStringBuilder T2 = gl.T2(a0);
                if (i > 0) {
                    String l = px7.l(j);
                    Object[] objArr = new Object[1];
                    objArr[b] = l;
                    M0 = ve6.a0(null, null, 2131749502, objArr);
                } else {
                    M0 = ve6.M0(2131749505, null);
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
                q55Var.h = walletonchaingiftactionoffercancel;
                q55Var.i = starGift;
                final long j3 = tL_messageActionStarGiftOnchainOffer.offer_id;
                final boolean[] zArr = new boolean[1];
                cx7.j(j3, Long.MAX_VALUE);
                final ysb ysbVar = this.d;
                final Context context = this.b;
                byte b3 = b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b3, ysbVar, context);
                ww7 ww7Var = new ww7(zArr, j3, b3);
                hd hdVar2 = alertDialog$Builder.a;
                hdVar2.setOnDismissListener(ww7Var);
                hdVar2.S = ve6.M0(2131749499, null);
                hdVar2.U = T2;
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                final int i3 = this.c;
                alertDialog$Builder.j(M0, new ed() {
                    @Override
                    public final void r(hd hdVar3, int i4) {
                        q55 q55Var2 = q55Var;
                        Context context2 = context;
                        int i5 = i3;
                        ysb ysbVar2 = ysbVar;
                        if (!tw7.T0(context2, i5, ysbVar2, q55Var2.b + longValue, 2131749568)) {
                            return;
                        }
                        x01 g = hdVar3.g(i4, true, true);
                        g.d();
                        zg7 zg7Var = new zg7(new boolean[1], g, hdVar3, (byte) 19);
                        zArr[0] = true;
                        HashSet hashSet = cx7.b;
                        long j4 = j3;
                        hashSet.add(Long.valueOf(j4));
                        cx7.j(j4, 300000L);
                        c.D(i5).s0(q55Var2, new rg1(j4, zg7Var, context2, i5, ysbVar2, p31Var), new s9c(zg7Var, j4, tL_messageActionStarGiftOnchainOffer, (byte) 5), new ht(j4, zg7Var, (byte) 22));
                    }
                });
                alertDialog$Builder.o();
                return;
        }
    }

    public wu7(Context context, String[] strArr, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, int i, v65 v65Var, String str, ysb ysbVar) {
        this.b = context;
        this.e = strArr;
        this.f = tL_messages_requestUrlAuth;
        this.c = i;
        this.g = v65Var;
        this.h = str;
        this.d = ysbVar;
    }
}
