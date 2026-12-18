package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class y17 implements Runnable {
    public final byte a = 0;
    public final l47 b;
    public final rr7 c;
    public final TLRPC.Message d;

    public y17(l47 l47Var, rr7 rr7Var, TLRPC.Message message) {
        this.b = l47Var;
        this.c = rr7Var;
        this.d = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.d;
        rr7 rr7Var = this.c;
        l47 l47Var = this.b;
        switch (b) {
            case 0:
                l47Var.getNotificationCenter().k(72, message, rr7Var);
                return;
            default:
                cu6 cu6Var = l47Var.E1;
                HashMap hashMap = l47Var.D1;
                TLRPC.Message message2 = (TLRPC.Message) hashMap.get(rr7Var);
                hashMap.put(rr7Var, message);
                cu6 cu6Var2 = l47Var.C1;
                ArrayList arrayList = (ArrayList) cu6Var2.f(rr7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(message);
                cu6Var2.k(rr7Var.a, arrayList);
                if (ug7.v0(message) == 0) {
                    if (message2 != null) {
                        cu6Var.e(message2.id);
                    }
                    cu6Var.k(message.id, rr7Var);
                }
                l47Var.getNotificationCenter().k(72, message, rr7Var);
                return;
        }
    }

    public y17(l47 l47Var, TLRPC.Message message, rr7 rr7Var) {
        this.b = l47Var;
        this.d = message;
        this.c = rr7Var;
    }
}
