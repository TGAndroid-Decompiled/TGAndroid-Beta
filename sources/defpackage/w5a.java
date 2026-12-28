package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class w5a implements Runnable {
    public final byte a;
    public final y5a b;
    public final ArrayList c;

    public w5a(y5a y5aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = y5aVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        y5a y5aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    xa7 xa7Var = new xa7(y5aVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    xa7Var.C0 = true;
                    y5aVar.getSendMessagesHelper().j0(0L, xa7Var, true);
                }
                return;
            default:
                y5aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    xa7 xa7Var2 = (xa7) y5aVar.getMessagesController().Y.f(((Long) arrayList.get(i2)).longValue());
                    if (xa7Var2 != null) {
                        xa7Var2.Z = true;
                    }
                }
                return;
        }
    }
}
