package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class x40 implements Runnable {
    public final byte a;
    public final z40 b;
    public final String c;

    public x40(z40 z40Var, String str, byte b) {
        this.a = b;
        this.b = z40Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                z40 z40Var = this.b;
                String str = this.c;
                z40Var.f = null;
                cn.g3(new x40(z40Var, str, (byte) 1));
                return;
            default:
                z40 z40Var2 = this.b;
                String str2 = this.c;
                z40Var2.getClass();
                Utilities.g.b(new y40(z40Var2, str2, new ArrayList(z40Var2.n.p2)));
                return;
        }
    }
}
