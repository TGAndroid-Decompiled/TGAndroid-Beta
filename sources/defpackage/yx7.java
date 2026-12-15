package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class yx7 implements Runnable {
    public final byte a;
    public final zx7 b;
    public final String c;

    public yx7(zx7 zx7Var, String str, byte b) {
        this.a = b;
        this.b = zx7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z = true;
        switch (this.a) {
            case 0:
                zx7 zx7Var = this.b;
                String str = this.c;
                zx7Var.getClass();
                bm.f3(new yx7(zx7Var, str, (byte) 1));
                return;
            default:
                zx7 zx7Var2 = this.b;
                String str2 = this.c;
                p4a p4aVar = zx7Var2.h;
                int i = zx7Var2.n.s;
                p4aVar.g(str2, true, (i == 1 || i == 3) ? false : false, true, false, 0L, false, 0, 0);
                Utilities.g.b(new fj7(zx7Var2, str2, new ArrayList(zx7Var2.n.x), (byte) 19));
                return;
        }
    }
}
