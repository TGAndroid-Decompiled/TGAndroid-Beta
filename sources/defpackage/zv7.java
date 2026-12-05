package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class zv7 implements Runnable {
    public final byte a;
    public final aw7 b;
    public final String c;

    public zv7(aw7 aw7Var, String str, byte b) {
        this.a = b;
        this.b = aw7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z = true;
        switch (this.a) {
            case 0:
                aw7 aw7Var = this.b;
                String str = this.c;
                aw7Var.getClass();
                pl.e3(new zv7(aw7Var, str, (byte) 1));
                return;
            default:
                aw7 aw7Var2 = this.b;
                String str2 = this.c;
                j2a j2aVar = aw7Var2.h;
                int i = aw7Var2.n.s;
                j2aVar.g(str2, true, (i == 1 || i == 3) ? false : false, true, false, 0L, false, 0, 0);
                Utilities.g.b(new wh7((Object) aw7Var2, (Object) str2, new ArrayList(aw7Var2.n.x), (byte) 18));
                return;
        }
    }
}
