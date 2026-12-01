package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class wc4 implements Runnable {
    public final byte a;
    public final fd4 b;
    public final gd4 c;

    public wc4(fd4 fd4Var, gd4 gd4Var, byte b) {
        this.a = b;
        this.b = fd4Var;
        this.c = gd4Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                fd4 fd4Var = this.b;
                gd4 gd4Var = this.c;
                ArrayList arrayList = fd4Var.m;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    fd4Var.m = arrayList;
                }
                if (gd4Var != null && !arrayList.contains(gd4Var)) {
                    fd4Var.m.add(gd4Var);
                }
                if (!fd4Var.m.isEmpty()) {
                    Utilities.d.a(fd4Var.f1);
                }
                if (gd4Var != null && fd4Var.Y != 1 && fd4Var.Y != 0) {
                    gd4Var.a();
                    return;
                }
                return;
            default:
                fd4 fd4Var2 = this.b;
                gd4 gd4Var2 = this.c;
                if (fd4Var2.m != null) {
                    ae4.d("FileLoadOperation " + fd4Var2.r + " removing stream listener " + gd4Var2);
                    fd4Var2.m.remove(gd4Var2);
                    return;
                }
                return;
        }
    }
}
