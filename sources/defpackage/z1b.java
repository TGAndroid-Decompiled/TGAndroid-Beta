package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class z1b implements ubf {
    public final v4b a;
    public final long b;
    public final e21 c;
    public final long d;
    public final TL_stars.TL_starGiftUnique e;
    public final TL_wallet.nftItem f;
    public final a45 g;
    public final boolean h;
    public final String i;

    public z1b(v4b v4bVar, long j, e21 e21Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, a45 a45Var, boolean z, String str) {
        this.a = v4bVar;
        this.b = j;
        this.c = e21Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = a45Var;
        this.h = z;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        k2d k2dVar;
        lid lidVar = (lid) obj;
        long max = Math.max(0L, this.b) + lidVar.amount;
        v4b v4bVar = this.a;
        int i = (c.F(v4bVar.a).C() > max ? 1 : (c.F(v4bVar.a).C() == max ? 0 : -1));
        e21 e21Var = this.c;
        ubf ubfVar = null;
        if (i < 0) {
            e21Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, v4bVar.K0, v4bVar.getContext());
            String M0 = fj6.M0(2131742473, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.V(null, null, 2131742472, c.t(max, false));
            alertDialog$Builder.g(fj6.M0(2131742471, null), null);
            alertDialog$Builder.j(fj6.M0(2131742315, null), new x1b(v4bVar, (byte) 1));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        if (j > 0) {
            k2dVar = mk7.w1(v4bVar.a).b2(Long.valueOf(j));
        } else {
            k2dVar = null;
        }
        final long e = t9f.h(v4bVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i2 = v4bVar.a;
        c F = c.F(i2);
        wy6 wy6Var = new wy6(v4bVar, e21Var, this.g, (byte) 15);
        int i3 = (j > e ? 1 : (j == e ? 0 : -1));
        final boolean z = this.h;
        final String str = this.i;
        if (i3 != 0) {
            if (!z) {
                ubfVar = new ubf() {
                    @Override
                    public final void a(Object obj2) {
                        Object a0;
                        Boolean bool = (Boolean) obj2;
                        if (bool.booleanValue()) {
                            h7b.v(i2, false).M(e);
                        }
                        boolean booleanValue = bool.booleanValue();
                        String str2 = str;
                        if (booleanValue) {
                            a0 = nm.X2(fj6.a0(null, null, 2131749764, str2, gj3.s(j)));
                        } else {
                            a0 = fj6.a0(null, null, 2131749484, str2);
                        }
                        nm.h3(new uka((Object) null, document, a0, (byte) 18));
                    }
                };
            }
        } else {
            ubfVar = new ubf() {
                @Override
                public final void a(Object obj2) {
                    boolean booleanValue = ((Boolean) obj2).booleanValue();
                    TLRPC.Document document2 = document;
                    if (!booleanValue) {
                        if (!z) {
                            nm.h3(new uka((Object) null, document2, fj6.a0(null, null, 2131749484, str), (byte) 18));
                            return;
                        }
                        return;
                    }
                    int i4 = i2;
                    h7b v = h7b.v(i4, false);
                    long j2 = e;
                    v.M(j2);
                    v38.z(i4, tL_starGiftUnique.slug, false, null);
                    nm.h3(new uka(new ni6((byte) 4, j2), document2, fj6.M0(2131749980, null), (byte) 18));
                }
            };
        }
        F.j(k2dVar, this.f, lidVar, wy6Var, ubfVar);
    }
}
