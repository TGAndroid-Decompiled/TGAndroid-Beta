package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class yfa implements Runnable {
    public final byte a;
    public final bga b;
    public final ArrayList c;

    public yfa(bga bgaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = bgaVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        bga bgaVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    fi7 fi7Var = new fi7(bgaVar.currentAccount, (TLRPC.Message) arrayList.get(i), false, true);
                    fi7Var.C0 = true;
                    bgaVar.getSendMessagesHelper().j0(0L, fi7Var, true);
                }
                return;
            default:
                bgaVar.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    fi7 fi7Var2 = (fi7) bgaVar.getMessagesController().Y.f(((Long) arrayList.get(i2)).longValue());
                    if (fi7Var2 != null) {
                        fi7Var2.Z = true;
                    }
                }
                return;
        }
    }
}
