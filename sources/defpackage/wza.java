package defpackage;

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class wza implements mkc {
    public final m2b a;
    public final long b;
    public final p11 c;
    public final long d;
    public final TL_stars.TL_starGiftUnique e;
    public final TL_wallet.nftItem f;
    public final z05 g;
    public final boolean h;
    public final String i;

    public wza(m2b m2bVar, long j, p11 p11Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, z05 z05Var, boolean z, String str) {
        this.a = m2bVar;
        this.b = j;
        this.c = p11Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = z05Var;
        this.h = z;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.User user;
        mkc mkcVar;
        String message;
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        m2b m2bVar = this.a;
        int i = (c.D(m2bVar.a).A() > max ? 1 : (c.D(m2bVar.a).A() == max ? 0 : -1));
        p11 p11Var = this.c;
        yy1 yy1Var = null;
        if (i < 0) {
            p11Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, m2bVar.H0, m2bVar.getContext());
            String M0 = fg6.M0(2131742658, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.V(null, null, 2131742657, c.r(max, false));
            alertDialog$Builder.g(fg6.M0(2131742656, null), null);
            alertDialog$Builder.j(fg6.M0(2131742504, null), new nza(m2bVar, (byte) 1));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        if (j > 0) {
            user = qh7.s1(m2bVar.a).X1(Long.valueOf(j));
        } else {
            user = null;
        }
        final long e = uic.h(m2bVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i2 = m2bVar.a;
        c D = c.D(i2);
        ds7 ds7Var = new ds7(m2bVar, p11Var, this.g, (byte) 10);
        int i3 = (j > e ? 1 : (j == e ? 0 : -1));
        final boolean z = this.h;
        final String str = this.i;
        if (i3 != 0) {
            if (z) {
                mkcVar = null;
            } else {
                mkcVar = new mkc() {
                    @Override
                    public final void a(Object obj2) {
                        Object a0;
                        Boolean bool = (Boolean) obj2;
                        if (bool.booleanValue()) {
                            x4b.v(i2, false).M(e);
                        }
                        boolean booleanValue = bool.booleanValue();
                        String str2 = str;
                        if (booleanValue) {
                            a0 = ul.U2(fg6.a0(null, null, 2131749837, str2, ai3.s(j)));
                        } else {
                            a0 = fg6.a0(null, null, 2131749574, str2);
                        }
                        ul.e3(new vza((Object) null, document, a0, (byte) 3));
                    }
                };
            }
        } else {
            mkcVar = new mkc() {
                @Override
                public final void a(Object obj2) {
                    boolean booleanValue = ((Boolean) obj2).booleanValue();
                    TLRPC.Document document2 = document;
                    if (!booleanValue) {
                        if (!z) {
                            ul.e3(new vza((Object) null, document2, fg6.a0(null, null, 2131749574, str), (byte) 3));
                            return;
                        }
                        return;
                    }
                    int i4 = i2;
                    x4b v = x4b.v(i4, false);
                    long j2 = e;
                    v.M(j2);
                    String str2 = tL_starGiftUnique.slug;
                    HashMap hashMap = wz7.a;
                    if (!TextUtils.isEmpty(str2)) {
                        ul.f3(new tp1(i4, 0, str2, false), wz7.c[0]);
                    }
                    ul.e3(new vza(new h47((byte) 3, j2), document2, fg6.M0(2131750054, null), (byte) 3));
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
            g95 i4 = c.i(stargiftdepositpayload);
            if (mkcVar != null) {
                yy1Var = new yy1(D, mkcVar, (byte) 27);
            }
            D.r0(user, str3, 0L, null, null, this.f, null, ds7Var, yy1Var, i4, null, null);
        } catch (Exception e2) {
            c.n("depositNFT: invalid payload", e2);
            if (e2.getMessage() == null) {
                message = "NULL_ERROR";
            } else {
                message = e2.getMessage();
            }
            ds7Var.a(message);
        }
    }
}
