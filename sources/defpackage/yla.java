package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yla implements vo3 {
    public final rma a;

    public yla(rma rmaVar) {
        this.a = rmaVar;
    }

    @Override
    public final void a(xo6 xo6Var, ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            TLObject tLObject = ((wo3) arrayList.get(i)).a;
            if ((tLObject instanceof tub) && !pe2.B((tub) tLObject)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        rma rmaVar = this.a;
        rmaVar.y2 = arrayList;
        for (int i2 = 0; i2 < rmaVar.y2.size(); i2++) {
            wo3 wo3Var = (wo3) rmaVar.y2.get(i2);
            TLObject tLObject2 = wo3Var.a;
            if (tLObject2 instanceof qzc) {
                gj7.w1(rmaVar.a).p4((qzc) wo3Var.a, true, false);
            } else if (tLObject2 instanceof tub) {
                gj7.w1(rmaVar.a).h4((tub) wo3Var.a, true);
            } else if (tLObject2 instanceof TLRPC.EncryptedChat) {
                gj7.w1(rmaVar.a).m4((TLRPC.EncryptedChat) wo3Var.a, true);
            }
        }
        rmaVar.G1.f();
    }
}
