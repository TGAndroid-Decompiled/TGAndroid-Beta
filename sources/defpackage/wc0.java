package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class wc0 extends jw5 {
    public static final long n = ex.a.objectFieldOffset(wc0.class.getDeclaredField("_disposer$volatile"));
    private volatile Object _disposer$volatile;
    public final xa1 e;
    public op3 f;
    public final yc0 h;

    public wc0(yc0 yc0Var, xa1 xa1Var) {
        this.h = yc0Var;
        this.e = xa1Var;
    }

    @Override
    public final void l(Throwable th) {
        xa1 xa1Var = this.e;
        if (th != null) {
            px5 E = xa1Var.E(new hq2(th, false), null);
            if (E != null) {
                xa1Var.e(E);
                xc0 xc0Var = (xc0) ex.a.getObjectVolatile(this, n);
                if (xc0Var != null) {
                    xc0Var.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = yc0.b;
        yc0 yc0Var = this.h;
        if (atomicIntegerFieldUpdater.decrementAndGet(yc0Var) == 0) {
            ae3[] ae3VarArr = yc0Var.a;
            ArrayList arrayList = new ArrayList(ae3VarArr.length);
            for (ae3 ae3Var : ae3VarArr) {
                arrayList.add(ae3Var.getCompleted());
            }
            xa1Var.resumeWith(arrayList);
        }
    }
}
