package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class xb8 implements zmc {
    public final byte a = 1;
    public final Object b;
    public final Object c;
    public final long d;
    public final Object e;
    public final Object f;

    public xb8(yc8 yc8Var, jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, vb8 vb8Var) {
        this.e = yc8Var;
        this.b = jkVar;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.f = vb8Var;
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
                ((yc8) obj5).H0((jk) obj4, (TL_stars.TL_starGiftUnique) obj3, this.d, (vb8) obj2, (TLRPC.TL_payments_paymentFormStarGift) obj);
                return;
            case 1:
                hm9 hm9Var = (hm9) obj5;
                jk jkVar = (jk) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) obj;
                ((de) obj2).dismiss();
                if (tL_payments_paymentFormStarGift != null) {
                    v3b v3bVar = new v3b(jkVar, tL_payments_paymentFormStarGift);
                    Context context = hm9Var.getContext();
                    ayb aybVar = hm9Var.H0;
                    int i = hm9Var.a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(tL_starGiftUnique.title);
                    sb.append(" #");
                    String m = e37.m(tL_starGiftUnique.num, ',', sb);
                    long j = this.d;
                    new x3b(context, aybVar, tL_starGiftUnique, v3bVar, i, j, m, true, new zz4(hm9Var, tL_starGiftUnique, j, (byte) 5)).b();
                    return;
                }
                return;
            default:
                long longValue = ((Long) obj3).longValue();
                long j2 = this.d;
                ((t4b) obj5).f1(j2, (TL_stars.starGiftDepositPayload) obj4, longValue, (u11) obj, (u25) obj2);
                return;
        }
    }

    public xb8(hm9 hm9Var, de deVar, jk jkVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        this.e = hm9Var;
        this.f = deVar;
        this.b = jkVar;
        this.c = tL_starGiftUnique;
        this.d = j;
    }

    public xb8(t4b t4bVar, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, Long l, u25 u25Var) {
        this.e = t4bVar;
        this.d = j;
        this.b = stargiftdepositpayload;
        this.c = l;
        this.f = u25Var;
    }
}
