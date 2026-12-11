package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class we4 implements Runnable {
    public final byte a;
    public final gf4 b;
    public final String c;

    public we4(gf4 gf4Var, String str, byte b) {
        this.a = b;
        this.b = gf4Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                gf4 gf4Var = this.b;
                qe4 qe4Var = (qe4) gf4Var.w.remove(this.c);
                if (qe4Var != null && ((ArrayList) qe4Var.e1.d).remove(qe4Var)) {
                    Utilities.d.b(new ge4(qe4Var, (byte) 7));
                    return;
                }
                return;
            default:
                gf4 gf4Var2 = this.b;
                qe4 qe4Var2 = (qe4) gf4Var2.w.remove(this.c);
                if (qe4Var2 != null && ((ArrayList) qe4Var2.e1.d).remove(qe4Var2)) {
                    Utilities.d.b(new ge4(qe4Var2, (byte) 7));
                    return;
                }
                return;
        }
    }
}
