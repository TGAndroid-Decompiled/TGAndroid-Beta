package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class x4a implements Runnable {
    public final byte a;
    public final z4a b;
    public final ArrayList c;

    public x4a(z4a z4aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = z4aVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        z4a z4aVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    k97 k97Var = new k97(z4aVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    k97Var.C0 = true;
                    z4aVar.getSendMessagesHelper().j0(0L, k97Var, true);
                }
                return;
            default:
                z4aVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    k97 k97Var2 = (k97) z4aVar.getMessagesController().V.f(((Long) arrayList.get(i2)).longValue());
                    if (k97Var2 != null) {
                        k97Var2.Z = true;
                    }
                }
                return;
        }
    }
}
