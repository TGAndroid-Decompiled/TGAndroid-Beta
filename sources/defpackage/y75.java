package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class y75 implements Runnable, zu7 {
    public boolean a;
    public final dv7 b;
    public final qn6 c;
    public final c d;

    public y75(dv7 dv7Var, qn6 qn6Var, c cVar) {
        this.b = dv7Var;
        this.c = qn6Var;
        this.d = cVar;
    }

    public final void a() {
        if (!this.a) {
            c cVar = this.d;
            if (cVar.e != null) {
                ArrayList arrayList = cVar.J;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((g85) obj).d) {
                        return;
                    }
                }
                run();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.e4) {
            a();
        }
    }

    @Override
    public final void run() {
        if (this.a) {
            return;
        }
        this.a = true;
        bm.r(this);
        this.b.n(this, dv7.e4);
        this.c.run();
    }
}
