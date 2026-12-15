package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wma implements jo3 {
    public final qna a;

    public wma(qna qnaVar) {
        this.a = qnaVar;
    }

    @Override
    public final void a(ro6 ro6Var, ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            TLObject tLObject = ((ko3) arrayList.get(i)).a;
            if ((tLObject instanceof TLRPC.Chat) && !bf2.B((TLRPC.Chat) tLObject)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        qna qnaVar = this.a;
        qnaVar.v2 = arrayList;
        for (int i2 = 0; i2 < qnaVar.v2.size(); i2++) {
            ko3 ko3Var = (ko3) qnaVar.v2.get(i2);
            TLObject tLObject2 = ko3Var.a;
            if (tLObject2 instanceof TLRPC.User) {
                ij7.s1(qnaVar.a).j4((TLRPC.User) ko3Var.a, true, false);
            } else if (tLObject2 instanceof TLRPC.Chat) {
                ij7.s1(qnaVar.a).b4((TLRPC.Chat) ko3Var.a, true);
            } else if (tLObject2 instanceof TLRPC.EncryptedChat) {
                ij7.s1(qnaVar.a).g4((TLRPC.EncryptedChat) ko3Var.a, true);
            }
        }
        qnaVar.D1.f();
    }
}
