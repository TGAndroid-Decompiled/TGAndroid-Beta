package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class xr7 implements Runnable {
    public final byte a;
    public final yr7 b;
    public final String c;

    public xr7(yr7 yr7Var, String str, byte b) {
        this.a = b;
        this.b = yr7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z = true;
        switch (this.a) {
            case 0:
                yr7 yr7Var = this.b;
                String str = this.c;
                yr7Var.getClass();
                hm.c3(new xr7(yr7Var, str, (byte) 1));
                return;
            default:
                yr7 yr7Var2 = this.b;
                String str2 = this.c;
                ky9 ky9Var = yr7Var2.h;
                int i = yr7Var2.n.s;
                ky9Var.g(str2, true, (i == 1 || i == 3) ? false : false, true, false, 0L, false, 0, 0);
                Utilities.g.c(new kf7((Object) yr7Var2, (Object) str2, new ArrayList(yr7Var2.n.x), (byte) 12));
                return;
        }
    }
}
