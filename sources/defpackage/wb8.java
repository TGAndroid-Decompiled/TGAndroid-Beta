package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class wb8 implements xmc {
    public final byte a = 1;
    public final Object b;
    public final Object c;
    public final long d;
    public final Object e;
    public final Object f;

    public wb8(xc8 xc8Var, jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, ub8 ub8Var) {
        this.e = xc8Var;
        this.b = jkVar;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.f = ub8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                ((xc8) obj5).H0((jk) obj4, (TL_stars.TL_starGiftUnique) obj3, this.d, (ub8) obj2, (TLRPC.TL_payments_paymentFormStarGift) obj);
                return;
            case 1:
                gm9 gm9Var = (gm9) obj5;
                jk jkVar = (jk) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                ((de) obj2).dismiss();
                if (tL_payments_paymentFormStarGift != null) {
                    u3b u3bVar = new u3b(jkVar, tL_payments_paymentFormStarGift);
                    Context context = gm9Var.getContext();
                    yxb yxbVar = gm9Var.H0;
                    int i = gm9Var.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    String m = d37.m(tL_starGiftUnique.num, ',', sb);
                    long j = this.d;
                    new w3b(context, yxbVar, tL_starGiftUnique, u3bVar, i, j, m, true, new yz4(gm9Var, tL_starGiftUnique, j, (byte) 5)).b();
                    return;
                }
                return;
            default:
                long longValue = ((Long) obj3).longValue();
                long j2 = this.d;
                ((s4b) obj5).f1(j2, (TL_stars.starGiftDepositPayload) obj4, longValue, (u11) obj, (t25) obj2);
                return;
        }
    }

    public wb8(gm9 gm9Var, de deVar, jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        this.e = gm9Var;
        this.f = deVar;
        this.b = jkVar;
        this.c = tL_starGiftUnique;
        this.d = j;
    }

    public wb8(s4b s4bVar, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, Long l, t25 t25Var) {
        this.e = s4bVar;
        this.d = j;
        this.b = stargiftdepositpayload;
        this.c = l;
        this.f = t25Var;
    }
}
