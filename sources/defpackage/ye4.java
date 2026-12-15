package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ye4 implements Runnable {
    public final byte a;
    public final hf4 b;
    public final if4 c;

    public ye4(hf4 hf4Var, if4 if4Var, byte b) {
        this.a = b;
        this.b = hf4Var;
        this.c = if4Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                hf4 hf4Var = this.b;
                if4 if4Var = this.c;
                ArrayList arrayList = hf4Var.m;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    hf4Var.m = arrayList;
                }
                if (if4Var != null && !arrayList.contains(if4Var)) {
                    hf4Var.m.add(if4Var);
                }
                if (!hf4Var.m.isEmpty()) {
                    Utilities.d.a(hf4Var.f1);
                }
                if (if4Var != null && hf4Var.Y != 1 && hf4Var.Y != 0) {
                    if4Var.a();
                    return;
                }
                return;
            default:
                hf4 hf4Var2 = this.b;
                if4 if4Var2 = this.c;
                if (hf4Var2.m != null) {
                    cg4.d("FileLoadOperation " + hf4Var2.r + " removing stream listener " + if4Var2);
                    hf4Var2.m.remove(if4Var2);
                    return;
                }
                return;
        }
    }
}
