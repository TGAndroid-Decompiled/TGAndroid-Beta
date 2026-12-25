package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class yea implements Runnable {
    public final byte a;
    public final bfa b;
    public final ArrayList c;

    public yea(bfa bfaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = bfaVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        bfa bfaVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    qh7 qh7Var = new qh7(bfaVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    qh7Var.C0 = true;
                    bfaVar.getSendMessagesHelper().j0(0L, qh7Var, true);
                }
                return;
            default:
                bfaVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    qh7 qh7Var2 = (qh7) bfaVar.getMessagesController().Y.f(((Long) arrayList.get(i2)).longValue());
                    if (qh7Var2 != null) {
                        qh7Var2.Z = true;
                    }
                }
                return;
        }
    }
}
