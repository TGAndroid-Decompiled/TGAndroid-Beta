package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class zt7 implements Runnable {
    public final byte a;
    public final au7 b;
    public final String c;

    public zt7(au7 au7Var, String str, byte b) {
        this.a = b;
        this.b = au7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z = true;
        switch (this.a) {
            case 0:
                au7 au7Var = this.b;
                String str = this.c;
                au7Var.getClass();
                gl.d3(new zt7(au7Var, str, (byte) 1));
                return;
            default:
                au7 au7Var2 = this.b;
                String str2 = this.c;
                m0a m0aVar = au7Var2.h;
                int i = au7Var2.n.s;
                m0aVar.g(str2, true, (i == 1 || i == 3) ? false : false, true, false, 0L, false, 0, 0);
                Utilities.g.c(new ah7(au7Var2, str2, new ArrayList(au7Var2.n.x), (byte) 17));
                return;
        }
    }
}
