package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
public final class wa7 implements Runnable {
    public final byte a;
    public final fg7 b;
    public final u54 c;
    public final ConcurrentHashMap d;
    public final ConcurrentHashMap e;

    public wa7(fg7 fg7Var, u54 u54Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = u54Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        u54 u54Var = this.c;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                u54Var.b(fg7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                gl.d3(new xb7(fg7Var, u54Var, (byte) 0));
                return;
            case 1:
                u54Var.b(fg7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                gl.d3(new xb7(fg7Var, u54Var, (byte) 2));
                return;
            default:
                fg7 fg7Var2 = this.b;
                vi7 messagesStorage = fg7Var2.getMessagesStorage();
                u54 u54Var2 = this.c;
                ArrayList arrayList = u54Var2.a;
                wa7 wa7Var = new wa7(fg7Var2, u54Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new hv6(messagesStorage, arrayList, wa7Var, (byte) 3));
                    return;
                }
                return;
        }
    }
}
