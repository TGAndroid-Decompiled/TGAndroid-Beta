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
public final class xw7 implements fkc {
    public final byte a = 1;
    public final Context b;
    public final int c;
    public final hvb d;
    public final Object e;
    public final TLObject f;
    public final Object g;
    public final Object h;

    public xw7(Context context, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx, t65 t65Var, hvb hvbVar, c41 c41Var) {
        this.b = context;
        this.c = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = tL_payments_starGiftOnchainOfferTx;
        this.g = t65Var;
        this.d = hvbVar;
        this.h = c41Var;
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
                qd qdVar = new qd(3, null, this.b);
                qdVar.q(200L);
                TLRPC.TL_messages_checkUrlAuthMatchCode tL_messages_checkUrlAuthMatchCode = new TLRPC.TL_messages_checkUrlAuthMatchCode();
                ((String[]) obj4)[0] = str;
                tL_messages_checkUrlAuthMatchCode.match_code = str;
                tL_messages_checkUrlAuthMatchCode.url = ((TLRPC.TL_messages_requestUrlAuth) tLObject).url;
                ConnectionsManager.getInstance(this.c).sendRequestTyped(tL_messages_checkUrlAuthMatchCode, new qc((byte) 0), new mv0(qdVar, (y75) obj3, (String) obj2, this.d, (byte) 14));
                return;
            default:
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj4;
                TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) tLObject;
                final t65 t65Var = (t65) obj3;
                final c41 c41Var = (c41) obj2;
                final long longValue = ((Long) obj).longValue();
                long j = tL_payments_starGiftOnchainOfferTx.fine;
                if (j <= 0) {
                    j = 0;
                }
                long max = Math.max(0L, tL_messageActionStarGiftOnchainOffer.amount - j);
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i > 0) {
                    b = 0;
                    a0 = ag6.a0(null, null, 2131749503, pz7.m(j), pz7.m(max));
                } else {
                    b = 0;
                    a0 = ag6.a0(null, null, 2131749501, pz7.m(max));
                }
                SpannableStringBuilder U2 = pl.U2(a0);
                if (i > 0) {
                    String m = pz7.m(j);
                    Object[] objArr = new Object[1];
                    objArr[b] = m;
                    M0 = ag6.a0(null, null, 2131749502, objArr);
                } else {
                    M0 = ag6.M0(2131749505, null);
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
                t65Var.h = walletonchaingiftactionoffercancel;
                t65Var.i = starGift;
                final long j3 = tL_messageActionStarGiftOnchainOffer.offer_id;
                final boolean[] zArr = new boolean[1];
                cz7.j(j3, Long.MAX_VALUE);
                final hvb hvbVar = this.d;
                final Context context = this.b;
                byte b3 = b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b3, hvbVar, context);
                wy7 wy7Var = new wy7(zArr, j3, b3);
                qd qdVar2 = alertDialog$Builder.a;
                qdVar2.setOnDismissListener(wy7Var);
                qdVar2.S = ag6.M0(2131749499, null);
                qdVar2.U = U2;
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                final int i3 = this.c;
                alertDialog$Builder.j(M0, new nd() {
                    @Override
                    public final void n(qd qdVar3, int i4) {
                        t65 t65Var2 = t65Var;
                        Context context2 = context;
                        int i5 = i3;
                        hvb hvbVar2 = hvbVar;
                        if (!ty7.T0(context2, i5, hvbVar2, t65Var2.b + longValue, 2131749568)) {
                            return;
                        }
                        k11 g = qdVar3.g(i4, true, true);
                        g.d();
                        wh7 wh7Var = new wh7(new boolean[1], g, qdVar3, (byte) 21);
                        zArr[0] = true;
                        HashSet hashSet = cz7.b;
                        long j4 = j3;
                        hashSet.add(Long.valueOf(j4));
                        cz7.j(j4, 300000L);
                        c.D(i5).s0(t65Var2, new eh1(j4, wh7Var, context2, i5, hvbVar2, c41Var), new bcc(wh7Var, j4, tL_messageActionStarGiftOnchainOffer, (byte) 5), new wt(j4, wh7Var, (byte) 22));
                    }
                });
                alertDialog$Builder.o();
                return;
        }
    }

    public xw7(Context context, String[] strArr, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, int i, y75 y75Var, String str, hvb hvbVar) {
        this.b = context;
        this.e = strArr;
        this.f = tL_messages_requestUrlAuth;
        this.c = i;
        this.g = y75Var;
        this.h = str;
        this.d = hvbVar;
    }
}
