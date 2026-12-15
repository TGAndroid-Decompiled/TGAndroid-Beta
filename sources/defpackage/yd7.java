package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
public final class yd7 implements Runnable {
    public final byte a;
    public final ij7 b;
    public final j74 c;
    public final ConcurrentHashMap d;
    public final ConcurrentHashMap e;

    public yd7(ij7 ij7Var, j74 j74Var, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, byte b) {
        this.a = b;
        this.b = ij7Var;
        this.c = j74Var;
        this.d = concurrentHashMap;
        this.e = concurrentHashMap2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ConcurrentHashMap concurrentHashMap = this.e;
        ConcurrentHashMap concurrentHashMap2 = this.d;
        j74 j74Var = this.c;
        ij7 ij7Var = this.b;
        switch (b) {
            case 0:
                j74Var.b(ij7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                bm.f3(new if7(ij7Var, j74Var, (byte) 0));
                return;
            case 1:
                j74Var.b(ij7Var.currentAccount, concurrentHashMap2, concurrentHashMap, 0);
                bm.f3(new if7(ij7Var, j74Var, (byte) 2));
                return;
            default:
                ij7 ij7Var2 = this.b;
                wl7 messagesStorage = ij7Var2.getMessagesStorage();
                j74 j74Var2 = this.c;
                ArrayList arrayList = j74Var2.a;
                yd7 yd7Var = new yd7(ij7Var2, j74Var2, this.d, this.e, (byte) 1);
                messagesStorage.getClass();
                if (!arrayList.isEmpty()) {
                    messagesStorage.J(new fy6(messagesStorage, arrayList, yd7Var, (byte) 3));
                    return;
                }
                return;
        }
    }
}
