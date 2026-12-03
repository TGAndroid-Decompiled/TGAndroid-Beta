package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;
public final class wd2 implements pic {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object g;

    public wd2(by5 by5Var, int i, long j, long j2, bw1 bw1Var, rtb rtbVar) {
        this.e = by5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = bw1Var;
        this.g = rtbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.b;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                bw1 bw1Var = (bw1) obj3;
                rtb rtbVar = (rtb) obj2;
                Integer num = (Integer) obj;
                ((by5) obj4).v();
                int intValue = num.intValue();
                long j = this.c;
                long j2 = this.d;
                if (intValue == 0) {
                    if (yg7.s1(i).p2(j, j2, null)) {
                        eu7.n(i).G(j, j2, false);
                    }
                    if (b41.a(bw1Var)) {
                        b41.z(bw1Var, 4, num.intValue(), rtbVar).j();
                        return;
                    }
                    return;
                }
                eu7.n(i).H(j, num.intValue(), j2);
                if (b41.a(bw1Var)) {
                    b41.z(bw1Var, 5, num.intValue(), rtbVar).j();
                    return;
                }
                return;
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj4;
                String str = (String) obj3;
                oxa oxaVar = (oxa) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    fy7.v(tL_starGiftUnique, of6.a0(null, null, 2131749573, str));
                    return;
                }
                oxaVar.run();
                b3b.v(i, false).O(tL_starGiftUnique.slug);
                long j3 = this.c;
                if (j3 != 0) {
                    b3b.v(i, false).M(j3);
                    fy7.v(tL_starGiftUnique, of6.a0(null, null, 2131749616, str, uh3.r(i, j3)));
                    return;
                }
                b3b.v(i, false).M(this.d);
                c D = c.D(i);
                String str2 = tL_starGiftUnique.gift_address;
                j55 j55Var = D.B;
                ol.r(j55Var);
                D.y = str2;
                D.z = null;
                D.A = 0;
                D.B().d();
                D.H().h();
                D.M();
                int i2 = D.A;
                long[] jArr = c.U;
                if (i2 < 7) {
                    D.A = i2 + 1;
                    ol.e3(j55Var, jArr[i2]);
                }
                fy7.v(tL_starGiftUnique, of6.a0(null, null, 2131749617, str));
                return;
        }
    }

    public wd2(TL_stars.TL_starGiftUnique tL_starGiftUnique, String str, oxa oxaVar, int i, long j, long j2) {
        this.e = tL_starGiftUnique;
        this.f = str;
        this.g = oxaVar;
        this.b = i;
        this.c = j;
        this.d = j2;
    }
}
