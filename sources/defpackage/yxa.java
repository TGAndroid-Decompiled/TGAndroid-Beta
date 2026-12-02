package defpackage;

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class yxa implements qic {
    public final q0b a;
    public final long b;
    public final j11 c;
    public final long d;
    public final TL_stars.TL_starGiftUnique e;
    public final TL_wallet.nftItem f;
    public final k05 g;
    public final boolean h;
    public final String i;

    public yxa(q0b q0bVar, long j, j11 j11Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, k05 k05Var, boolean z, String str) {
        this.a = q0bVar;
        this.b = j;
        this.c = j11Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = k05Var;
        this.h = z;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.User user;
        qic qicVar;
        String message;
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        q0b q0bVar = this.a;
        int i = (c.D(q0bVar.a).A() > max ? 1 : (c.D(q0bVar.a).A() == max ? 0 : -1));
        j11 j11Var = this.c;
        ty1 ty1Var = null;
        if (i < 0) {
            j11Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, q0bVar.H0, q0bVar.getContext());
            String M0 = pf6.M0(2131742702, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = pf6.V(null, null, 2131742701, c.r(max, false));
            alertDialog$Builder.g(pf6.M0(2131742700, null), null);
            alertDialog$Builder.j(pf6.M0(2131742548, null), new qxa(q0bVar, (byte) 1));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        if (j > 0) {
            user = zg7.s1(q0bVar.a).X1(Long.valueOf(j));
        } else {
            user = null;
        }
        final long e = ygc.h(q0bVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i2 = q0bVar.a;
        c D = c.D(i2);
        cr7 cr7Var = new cr7(q0bVar, j11Var, this.g, (byte) 10);
        int i3 = (j > e ? 1 : (j == e ? 0 : -1));
        final boolean z = this.h;
        final String str = this.i;
        if (i3 != 0) {
            if (z) {
                qicVar = null;
            } else {
                qicVar = new qic() {
                    @Override
                    public final void a(Object obj2) {
                        Object a0;
                        Boolean bool = (Boolean) obj2;
                        if (bool.booleanValue()) {
                            c3b.v(i2, false).M(e);
                        }
                        boolean booleanValue = bool.booleanValue();
                        String str2 = str;
                        if (booleanValue) {
                            a0 = ol.T2(pf6.a0(null, null, 2131749836, str2, uh3.s(j)));
                        } else {
                            a0 = pf6.a0(null, null, 2131749573, str2);
                        }
                        ol.d3(new jya((Object) null, document, a0, (byte) 1));
                    }
                };
            }
        } else {
            qicVar = new qic() {
                @Override
                public final void a(Object obj2) {
                    boolean booleanValue = ((Boolean) obj2).booleanValue();
                    TLRPC.Document document2 = document;
                    if (!booleanValue) {
                        if (!z) {
                            ol.d3(new jya((Object) null, document2, pf6.a0(null, null, 2131749573, str), (byte) 1));
                            return;
                        }
                        return;
                    }
                    int i4 = i2;
                    c3b v = c3b.v(i4, false);
                    long j2 = e;
                    v.M(j2);
                    String str2 = tL_starGiftUnique.slug;
                    HashMap hashMap = gy7.a;
                    if (!TextUtils.isEmpty(str2)) {
                        ol.e3(new op1(i4, 0, str2, false), gy7.c[0]);
                    }
                    ol.d3(new jya(new q37((byte) 4, j2), document2, pf6.M0(2131750053, null), (byte) 1));
                }
            };
        }
        try {
            int indexOf = stargiftdepositpayload.nft_address.indexOf(58);
            String str2 = stargiftdepositpayload.nft_address;
            if (indexOf >= 0) {
                str2 = c.i0(str2, true);
            }
            String str3 = str2;
            r85 i4 = c.i(stargiftdepositpayload);
            if (qicVar != null) {
                ty1Var = new ty1(D, qicVar, (byte) 27);
            }
            D.r0(user, str3, 0L, null, null, this.f, null, cr7Var, ty1Var, i4, null, null);
        } catch (Exception e2) {
            c.n("depositNFT: invalid payload", e2);
            if (e2.getMessage() == null) {
                message = "NULL_ERROR";
            } else {
                message = e2.getMessage();
            }
            cr7Var.a(message);
        }
    }
}
