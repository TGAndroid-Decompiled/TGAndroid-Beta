package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class zd8 implements cqc {
    public final byte a;
    public final ae8 b;

    public zd8(ae8 ae8Var, byte b) {
        this.a = b;
        this.b = ae8Var;
    }

    @Override
    public final void a(Object obj) {
        TL_stars.StarGift starGift;
        int i;
        he8 he8Var;
        me8 me8Var;
        he8 he8Var2;
        byte b = this.a;
        ae8 ae8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                he8 he8Var3 = ae8Var.e;
                if (num.intValue() == 0) {
                    starGift = null;
                } else {
                    starGift = (TL_stars.StarGift) he8Var3.N.get(num);
                }
                he8Var3.L = starGift;
                oe8 oe8Var = he8Var3.q0;
                wn9 wn9Var = he8Var3.K;
                if (starGift == null) {
                    if (wn9Var != null) {
                        wn9Var.i();
                        he8Var3.K = null;
                    }
                } else if (wn9Var == null || !wn9Var.k(starGift.id)) {
                    i = ((e) oe8Var).currentAccount;
                    wn9 wn9Var2 = new wn9(i, he8Var3.L.id, new zd8(ae8Var, (byte) 2));
                    wn9Var2.x = true;
                    he8Var3.K = wn9Var2;
                    wn9Var2.q(false);
                }
                he8Var3.e();
                if (oe8Var.J.getCurrentPosition() == 1) {
                    he8Var = oe8Var.n;
                } else {
                    he8Var = oe8Var.h;
                }
                he8Var.d();
                return;
            case 1:
                he8 he8Var4 = ae8Var.e;
                he8Var4.h = ((Integer) obj).intValue();
                he8Var4.r = null;
                he8Var4.s = null;
                he8Var4.J = null;
                he8Var4.j(true);
                he8Var4.i();
                he8Var4.f(true);
                ge8 ge8Var = he8Var4.E;
                if (ge8Var != null) {
                    ge8Var.invalidate();
                }
                oe8 oe8Var2 = he8Var4.q0;
                he8 he8Var5 = oe8Var2.n;
                if (he8Var5 != null && (me8Var = he8Var5.a) != null && (he8Var2 = oe8Var2.h) != null) {
                    me8Var.a(he8Var2.h);
                    return;
                }
                return;
            default:
                Boolean bool = (Boolean) obj;
                ae8Var.e.d();
                return;
        }
    }
}
