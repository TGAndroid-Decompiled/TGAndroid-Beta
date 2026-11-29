package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class vwa {
    public final pk a;
    public final TLRPC.TL_payments_paymentFormStarGift b;
    public final ok c;

    public vwa(pk pkVar, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        long j;
        this.a = pkVar;
        this.b = tL_payments_paymentFormStarGift;
        e0b[][] e0bVarArr = e0b.S;
        if (tL_payments_paymentFormStarGift != null) {
            ArrayList<TLRPC.TL_labeledPrice> arrayList = tL_payments_paymentFormStarGift.invoice.prices;
            int size = arrayList.size();
            int i = 0;
            j = 0;
            while (i < size) {
                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
                i++;
                j += tL_labeledPrice.amount;
            }
        } else {
            j = 0;
        }
        pk pkVar2 = pk.a;
        if (pkVar == pkVar2) {
            this.c = ok.h(j, pkVar2);
            return;
        }
        pk pkVar3 = pk.b;
        if (pkVar == pkVar3) {
            this.c = ok.j(j, pkVar3);
        } else {
            this.c = ok.j(0L, pkVar2);
        }
    }
}
