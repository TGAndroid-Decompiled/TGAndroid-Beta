package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class w30 implements Runnable {
    public final byte a;
    public final y30 b;
    public final String c;

    public w30(y30 y30Var, String str, byte b) {
        this.a = b;
        this.b = y30Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                y30 y30Var = this.b;
                String str = this.c;
                y30Var.f = null;
                cm.f3(new w30(y30Var, str, (byte) 1));
                return;
            default:
                y30 y30Var2 = this.b;
                String str2 = this.c;
                y30Var2.getClass();
                Utilities.g.b(new x30(y30Var2, str2, new ArrayList(y30Var2.n.p2)));
                return;
        }
    }
}
