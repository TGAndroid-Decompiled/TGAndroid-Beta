package defpackage;

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class wg2 implements ResultCallback {
    public final mxb a;
    public final pm1 b;

    public wg2(mxb mxbVar, pm1 pm1Var) {
        this.a = mxbVar;
        this.b = pm1Var;
    }

    @Override
    public final void onComplete(Object obj) {
        pm1 pm1Var;
        p14 p14Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            pm1Var = this.b;
            if (hasNext) {
                p14Var = (p14) it.next();
            } else {
                pm1Var.onComplete(null);
                return;
            }
        } while (!this.a.equals(p14Var.c));
        p14Var.k();
        pm1Var.onComplete(p14Var);
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override
    public final void onError(Throwable th) {
    }
}
