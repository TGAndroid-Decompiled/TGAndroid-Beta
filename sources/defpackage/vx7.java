package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class vx7 implements Runnable {
    public final byte a;
    public final wx7 b;
    public final String c;

    public vx7(wx7 wx7Var, String str, byte b) {
        this.a = b;
        this.b = wx7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z = true;
        switch (this.a) {
            case 0:
                wx7 wx7Var = this.b;
                String str = this.c;
                wx7Var.getClass();
                bm.f3(new vx7(wx7Var, str, (byte) 1));
                return;
            default:
                wx7 wx7Var2 = this.b;
                String str2 = this.c;
                m4a m4aVar = wx7Var2.h;
                int i = wx7Var2.n.s;
                m4aVar.g(str2, true, (i == 1 || i == 3) ? false : false, true, false, 0L, false, 0, 0);
                Utilities.g.b(new cj7(wx7Var2, str2, new ArrayList(wx7Var2.n.x), (byte) 19));
                return;
        }
    }
}
