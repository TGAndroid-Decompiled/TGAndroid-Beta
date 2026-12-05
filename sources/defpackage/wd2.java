package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;
public final class wd2 implements fkc {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object g;

    public wd2(ny5 ny5Var, int i, long j, long j2, bw1 bw1Var, hvb hvbVar) {
        this.e = ny5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = bw1Var;
        this.g = hvbVar;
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
                hvb hvbVar = (hvb) obj2;
                Integer num = (Integer) obj;
                ((ny5) obj4).v();
                int intValue = num.intValue();
                long j = this.c;
                long j2 = this.d;
                if (intValue == 0) {
                    if (kh7.s1(i).p2(j, j2, null)) {
                        qv7.n(i).G(j, j2, false);
                    }
                    if (c41.a(bw1Var)) {
                        c41.z(bw1Var, 4, num.intValue(), hvbVar).j();
                        return;
                    }
                    return;
                }
                qv7.n(i).H(j, num.intValue(), j2);
                if (c41.a(bw1Var)) {
                    c41.z(bw1Var, 5, num.intValue(), hvbVar).j();
                    return;
                }
                return;
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj4;
                String str = (String) obj3;
                dza dzaVar = (dza) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    pz7.w(tL_starGiftUnique, ag6.a0(null, null, 2131749573, str));
                    return;
                }
                dzaVar.run();
                o4b.v(i, false).O(tL_starGiftUnique.slug);
                long j3 = this.c;
                if (j3 != 0) {
                    o4b.v(i, false).M(j3);
                    pz7.w(tL_starGiftUnique, ag6.a0(null, null, 2131749616, str, uh3.r(i, j3)));
                    return;
                }
                o4b.v(i, false).M(this.d);
                c D = c.D(i);
                String str2 = tL_starGiftUnique.gift_address;
                t55 t55Var = D.B;
                pl.r(t55Var);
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
                    pl.f3(t55Var, jArr[i2]);
                }
                pz7.w(tL_starGiftUnique, ag6.a0(null, null, 2131749617, str));
                return;
        }
    }

    public wd2(TL_stars.TL_starGiftUnique tL_starGiftUnique, String str, dza dzaVar, int i, long j, long j2) {
        this.e = tL_starGiftUnique;
        this.f = str;
        this.g = dzaVar;
        this.b = i;
        this.c = j;
        this.d = j2;
    }
}
