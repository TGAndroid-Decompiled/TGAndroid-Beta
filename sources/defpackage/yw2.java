package defpackage;

import java.text.Collator;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
public final class yw2 implements Comparator {
    public final byte a;
    public final Collator b;
    public final Object c;

    public yw2(Object obj, Collator collator, byte b) {
        this.a = b;
        this.c = obj;
        this.b = collator;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        Collator collator = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                nx2 nx2Var = (nx2) obj3;
                return collator.compare(ijc.k(nx2Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) obj).user_id)), true), ijc.k(nx2Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) obj2).user_id)), true));
            default:
                qm6 qm6Var = (qm6) obj3;
                return collator.compare(ijc.k((TLRPC.User) qm6Var.f(((TLRPC.TL_contact) obj).user_id), true), ijc.k((TLRPC.User) qm6Var.f(((TLRPC.TL_contact) obj2).user_id), true));
        }
    }
}
