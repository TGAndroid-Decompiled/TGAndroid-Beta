package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class zx7 implements Runnable {
    public final byte a;
    public final ay7 b;
    public final String c;

    public zx7(ay7 ay7Var, String str, byte b) {
        this.a = b;
        this.b = ay7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z = true;
        switch (this.a) {
            case 0:
                ay7 ay7Var = this.b;
                String str = this.c;
                ay7Var.getClass();
                bm.f3(new zx7(ay7Var, str, (byte) 1));
                return;
            default:
                ay7 ay7Var2 = this.b;
                String str2 = this.c;
                q4a q4aVar = ay7Var2.h;
                int i = ay7Var2.n.s;
                q4aVar.g(str2, true, (i == 1 || i == 3) ? false : false, true, false, 0L, false, 0, 0);
                Utilities.g.b(new gj7(ay7Var2, str2, new ArrayList(ay7Var2.n.x), (byte) 19));
                return;
        }
    }
}
