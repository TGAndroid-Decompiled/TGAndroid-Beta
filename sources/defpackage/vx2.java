package defpackage;

import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class vx2 implements Runnable {
    public final byte a;
    public final by2 b;
    public final HashMap c;
    public final HashMap d;

    public vx2(by2 by2Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = by2Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                by2 by2Var = this.b;
                Utilities.e.b(new vx2(by2Var, this.c, this.d, (byte) 1));
                if (!by2Var.e) {
                    by2Var.e = true;
                    wl7 messagesStorage = by2Var.getMessagesStorage();
                    messagesStorage.a.b(new vk7(messagesStorage, false, (byte) 0));
                    return;
                }
                return;
            default:
                by2 by2Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                by2Var2.l0 = hashMap;
                by2Var2.m0 = hashMap2;
                return;
        }
    }
}
