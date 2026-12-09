package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class xe4 implements Runnable {
    public final byte a;
    public final hf4 b;
    public final String c;

    public xe4(hf4 hf4Var, String str, byte b) {
        this.a = b;
        this.b = hf4Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                hf4 hf4Var = this.b;
                re4 re4Var = (re4) hf4Var.w.remove(this.c);
                if (re4Var != null && ((ArrayList) re4Var.e1.d).remove(re4Var)) {
                    Utilities.d.b(new he4(re4Var, (byte) 7));
                    return;
                }
                return;
            default:
                hf4 hf4Var2 = this.b;
                re4 re4Var2 = (re4) hf4Var2.w.remove(this.c);
                if (re4Var2 != null && ((ArrayList) re4Var2.e1.d).remove(re4Var2)) {
                    Utilities.d.b(new he4(re4Var2, (byte) 7));
                    return;
                }
                return;
        }
    }
}
