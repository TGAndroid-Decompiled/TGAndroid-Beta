package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class yt7 implements Runnable {
    public final byte a;
    public final zt7 b;
    public final String c;

    public yt7(zt7 zt7Var, String str, byte b) {
        this.a = b;
        this.b = zt7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z = true;
        switch (this.a) {
            case 0:
                zt7 zt7Var = this.b;
                String str = this.c;
                zt7Var.getClass();
                gl.d3(new yt7(zt7Var, str, (byte) 1));
                return;
            default:
                zt7 zt7Var2 = this.b;
                String str2 = this.c;
                l0a l0aVar = zt7Var2.h;
                int i = zt7Var2.n.s;
                l0aVar.g(str2, true, (i == 1 || i == 3) ? false : false, true, false, 0L, false, 0, 0);
                Utilities.g.c(new zg7(zt7Var2, str2, new ArrayList(zt7Var2.n.x), (byte) 16));
                return;
        }
    }
}
