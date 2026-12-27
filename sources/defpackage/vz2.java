package defpackage;

import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class vz2 implements Runnable {
    public final byte a;
    public final b03 b;
    public final HashMap c;
    public final HashMap d;

    public vz2(b03 b03Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = b03Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                b03 b03Var = this.b;
                Utilities.e.b(new vz2(b03Var, this.c, this.d, (byte) 1));
                if (!b03Var.e) {
                    b03Var.e = true;
                    at7 messagesStorage = b03Var.getMessagesStorage();
                    messagesStorage.a.b(new zr7(messagesStorage, false, (byte) 0));
                    return;
                }
                return;
            default:
                b03 b03Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                b03Var2.o0 = hashMap;
                b03Var2.p0 = hashMap2;
                return;
        }
    }
}
