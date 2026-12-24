package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class y3b implements cqc {
    public final o6b a;
    public final long b;
    public final r11 c;
    public final long d;
    public final TL_stars.TL_starGiftUnique e;
    public final TL_wallet.nftItem f;
    public final e35 g;
    public final boolean h;
    public final String i;

    public y3b(o6b o6bVar, long j, r11 r11Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, e35 e35Var, boolean z, String str) {
        this.a = o6bVar;
        this.b = j;
        this.c = r11Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = e35Var;
        this.h = z;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.User user;
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        o6b o6bVar = this.a;
        int i = (c.F(o6bVar.a).C() > max ? 1 : (c.F(o6bVar.a).C() == max ? 0 : -1));
        r11 r11Var = this.c;
        cqc cqcVar = null;
        if (i < 0) {
            r11Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, o6bVar.H0, o6bVar.getContext());
            String M0 = wi6.M0(2131742536, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = wi6.V(null, null, 2131742535, c.t(max, false));
            alertDialog$Builder.g(wi6.M0(2131742534, null), null);
            alertDialog$Builder.j(wi6.M0(2131742378, null), new o3b(o6bVar, (byte) 1));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        if (j > 0) {
            user = pk7.u1(o6bVar.a).Z1(Long.valueOf(j));
        } else {
            user = null;
        }
        final long e = znc.h(o6bVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i2 = o6bVar.a;
        c F = c.F(i2);
        dv7 dv7Var = new dv7(o6bVar, r11Var, this.g, (byte) 12);
        int i3 = (j > e ? 1 : (j == e ? 0 : -1));
        final boolean z = this.h;
        final String str = this.i;
        if (i3 != 0) {
            if (!z) {
                cqcVar = new cqc() {
                    @Override
                    public final void a(Object obj2) {
                        Object a0;
                        Boolean bool = (Boolean) obj2;
                        if (bool.booleanValue()) {
                            a9b.v(i2, false).M(e);
                        }
                        boolean booleanValue = bool.booleanValue();
                        String str2 = str;
                        if (booleanValue) {
                            a0 = bm.W2(wi6.a0(null, null, 2131749798, str2, qi3.s(j)));
                        } else {
                            a0 = wi6.a0(null, null, 2131749514, str2);
                        }
                        bm.g3(new dra((Object) null, document, a0, (byte) 15));
                    }
                };
            }
        } else {
            cqcVar = new cqc() {
                @Override
                public final void a(Object obj2) {
                    boolean booleanValue = ((Boolean) obj2).booleanValue();
                    TLRPC.Document document2 = document;
                    if (!booleanValue) {
                        if (!z) {
                            bm.g3(new dra((Object) null, document2, wi6.a0(null, null, 2131749514, str), (byte) 15));
                            return;
                        }
                        return;
                    }
                    int i4 = i2;
                    a9b v = a9b.v(i4, false);
                    long j2 = e;
                    v.M(j2);
                    l38.z(i4, tL_starGiftUnique.slug, false, null);
                    bm.g3(new dra(new d77((byte) 3, j2), document2, wi6.M0(2131750014, null), (byte) 15));
                }
            };
        }
        F.j(user, this.f, stargiftdepositpayload, dv7Var, cqcVar);
    }
}
