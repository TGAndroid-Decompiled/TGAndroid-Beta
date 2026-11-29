package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class x32 implements Runnable {
    public final byte a;
    public final y32 b;
    public final String c;
    public final int d;

    public x32(y32 y32Var, String str, int i, byte b) {
        this.a = b;
        this.b = y32Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                y32 y32Var = this.b;
                String str = this.c;
                int i = this.d;
                y32Var.getClass();
                hm.c3(new x32(y32Var, str, i, (byte) 1));
                return;
            default:
                y32 y32Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                y32Var2.getClass();
                int i3 = aec.t0;
                Utilities.g.c(new i01(y32Var2, str2, new ArrayList(rw2.r(i3).Z.values()), new ArrayList(rw2.r(i3).f0), i3, i2));
                return;
        }
    }
}
