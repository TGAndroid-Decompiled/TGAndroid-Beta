package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
public final class wa7 implements Runnable {
    public final byte a;
    public final fg7 b;
    public final t54 c;
    public final ConcurrentHashMap d;
    public final ConcurrentHashMap e;

    public wa7(fg7 fg7Var, t54 t54Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = t54Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        t54 t54Var = this.c;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                t54Var.b(fg7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                gl.d3(new xb7(fg7Var, t54Var, (byte) 0));
                return;
            case 1:
                t54Var.b(fg7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                gl.d3(new xb7(fg7Var, t54Var, (byte) 2));
                return;
            default:
                fg7 fg7Var2 = this.b;
                ui7 messagesStorage = fg7Var2.getMessagesStorage();
                t54 t54Var2 = this.c;
                ArrayList arrayList = t54Var2.a;
                wa7 wa7Var = new wa7(fg7Var2, t54Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new gv6(messagesStorage, arrayList, wa7Var, (byte) 3));
                    return;
                }
                return;
        }
    }
}
