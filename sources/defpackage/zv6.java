package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class zv6 implements Runnable {
    public final byte a = 0;
    public final my6 b;
    public final vl7 c;
    public final TLRPC.Message d;

    public zv6(my6 my6Var, vl7 vl7Var, TLRPC.Message message) {
        this.b = my6Var;
        this.c = vl7Var;
        this.d = message;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.d;
        vl7 vl7Var = this.c;
        my6 my6Var = this.b;
        switch (b) {
            case 0:
                my6Var.getNotificationCenter().k(72, message, vl7Var);
                return;
            default:
                ro6 ro6Var = my6Var.B1;
                HashMap hashMap = my6Var.A1;
                TLRPC.Message message2 = (TLRPC.Message) hashMap.get(vl7Var);
                hashMap.put(vl7Var, message);
                ro6 ro6Var2 = my6Var.z1;
                ArrayList arrayList = (ArrayList) ro6Var2.f(vl7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(message);
                ro6Var2.k(vl7Var.a, arrayList);
                if (xa7.v0(message) == 0) {
                    if (message2 != null) {
                        ro6Var.e(message2.id);
                    }
                    ro6Var.k(message.id, vl7Var);
                }
                my6Var.getNotificationCenter().k(72, message, vl7Var);
                return;
        }
    }

    public zv6(my6 my6Var, TLRPC.Message message, vl7 vl7Var) {
        this.b = my6Var;
        this.d = message;
        this.c = vl7Var;
    }
}
