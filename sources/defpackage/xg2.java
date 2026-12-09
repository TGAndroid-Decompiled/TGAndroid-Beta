package defpackage;

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class xg2 implements ResultCallback {
    public final qxb a;
    public final sm1 b;

    public xg2(qxb qxbVar, sm1 sm1Var) {
        this.a = qxbVar;
        this.b = sm1Var;
    }

    @Override
    public final void onComplete(Object obj) {
        sm1 sm1Var;
        r14 r14Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            sm1Var = this.b;
            if (hasNext) {
                r14Var = (r14) it.next();
            } else {
                sm1Var.onComplete(null);
                return;
            }
        } while (!this.a.equals(r14Var.c));
        r14Var.k();
        sm1Var.onComplete(r14Var);
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override
    public final void onError(Throwable th) {
    }
}
