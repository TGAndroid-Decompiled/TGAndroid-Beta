package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class yw7 implements Runnable {
    public final byte a;
    public final zw7 b;
    public final String c;

    public yw7(zw7 zw7Var, String str, byte b) {
        this.a = b;
        this.b = zw7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z = true;
        switch (this.a) {
            case 0:
                zw7 zw7Var = this.b;
                String str = this.c;
                zw7Var.getClass();
                am.f3(new yw7(zw7Var, str, (byte) 1));
                return;
            default:
                zw7 zw7Var2 = this.b;
                String str2 = this.c;
                g3a g3aVar = zw7Var2.h;
                int i = zw7Var2.n.s;
                g3aVar.g(str2, true, (i == 1 || i == 3) ? false : false, true, false, 0L, false, 0, 0);
                Utilities.g.b(new fi7(zw7Var2, str2, new ArrayList(zw7Var2.n.x), (byte) 19));
                return;
        }
    }
}
