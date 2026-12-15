package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class zb8 implements cnc {
    public final byte a = 0;
    public final Object b;
    public final Object c;
    public final long d;
    public final Object e;
    public final Object f;

    public zb8(ad8 ad8Var, jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, xb8 xb8Var) {
        this.e = ad8Var;
        this.b = jkVar;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.f = xb8Var;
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
                ((ad8) obj5).H0((jk) obj4, (TL_stars.TL_starGiftUnique) obj3, this.d, (xb8) obj2, (TLRPC.TL_payments_paymentFormStarGift) obj);
                return;
            case 1:
                jm9 jm9Var = (jm9) obj5;
                jk jkVar = (jk) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                ((de) obj2).dismiss();
                if (tL_payments_paymentFormStarGift != null) {
                    x3b x3bVar = new x3b(jkVar, tL_payments_paymentFormStarGift);
                    Context context = jm9Var.getContext();
                    cyb cybVar = jm9Var.H0;
                    int i = jm9Var.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    String m = g37.m(tL_starGiftUnique.num, ',', sb);
                    long j = this.d;
                    new z3b(context, cybVar, tL_starGiftUnique, x3bVar, i, j, m, true, new b05(jm9Var, tL_starGiftUnique, j, (byte) 5)).b();
                    return;
                }
                return;
            default:
                long longValue = ((Long) obj3).longValue();
                long j2 = this.d;
                ((v4b) obj5).f1(j2, (TL_stars.starGiftDepositPayload) obj4, longValue, (u11) obj, (w25) obj2);
                return;
        }
    }

    public zb8(jm9 jm9Var, de deVar, jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        this.e = jm9Var;
        this.f = deVar;
        this.b = jkVar;
        this.c = tL_starGiftUnique;
        this.d = j;
    }

    public zb8(v4b v4bVar, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, Long l, w25 w25Var) {
        this.e = v4bVar;
        this.d = j;
        this.b = stargiftdepositpayload;
        this.c = l;
        this.f = w25Var;
    }
}
