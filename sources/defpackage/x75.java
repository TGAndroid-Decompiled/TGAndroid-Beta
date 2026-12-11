package defpackage;

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class x75 implements Runnable, nu7 {
    public boolean a;
    public final ru7 b;
    public final jn6 c;
    public final c d;

    public x75(ru7 ru7Var, jn6 jn6Var, c cVar) {
        this.b = ru7Var;
        this.c = jn6Var;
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
                    if (((f85) obj).d) {
                        return;
                    }
                }
                run();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.e4) {
            a();
        }
    }

    @Override
    public final void run() {
        if (this.a) {
            return;
        }
        this.a = true;
        am.r(this);
        this.b.n(this, ru7.e4);
        this.c.run();
    }
}
