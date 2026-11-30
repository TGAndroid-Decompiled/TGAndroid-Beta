package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class wc0 extends mx5 {
    public static final long n = ex.a.objectFieldOffset(wc0.class.getDeclaredField("_disposer$volatile"));
    private volatile Object _disposer$volatile;
    public final xa1 e;
    public rp3 f;
    public final yc0 h;

    public wc0(yc0 yc0Var, xa1 xa1Var) {
        this.h = yc0Var;
        this.e = xa1Var;
    }

    @Override
    public final void l(Throwable th) {
        xa1 xa1Var = this.e;
        if (th != null) {
            sy5 E = xa1Var.E(new iq2(th, false), null);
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
            de3[] de3VarArr = yc0Var.a;
            ArrayList arrayList = new ArrayList(de3VarArr.length);
            for (de3 de3Var : de3VarArr) {
                arrayList.add(de3Var.getCompleted());
            }
            xa1Var.resumeWith(arrayList);
        }
    }
}
