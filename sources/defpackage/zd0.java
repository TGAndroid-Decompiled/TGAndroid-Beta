package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class zd0 extends vz5 {
    public static final long n = wx.a.objectFieldOffset(zd0.class.getDeclaredField("_disposer$volatile"));
    private volatile Object _disposer$volatile;
    public final bc1 e;
    public lr3 f;
    public final be0 h;

    public zd0(be0 be0Var, bc1 bc1Var) {
        this.h = be0Var;
        this.e = bc1Var;
    }

    @Override
    public final void l(Throwable th) {
        bc1 bc1Var = this.e;
        if (th != null) {
            xu5 E = bc1Var.E(new tr2(th, false), null);
            if (E != null) {
                bc1Var.e(E);
                ae0 ae0Var = (ae0) wx.a.getObjectVolatile(this, n);
                if (ae0Var != null) {
                    ae0Var.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = be0.b;
        be0 be0Var = this.h;
        if (atomicIntegerFieldUpdater.decrementAndGet(be0Var) == 0) {
            xf3[] xf3VarArr = be0Var.a;
            ArrayList arrayList = new ArrayList(xf3VarArr.length);
            for (xf3 xf3Var : xf3VarArr) {
                arrayList.add(xf3Var.getCompleted());
            }
            bc1Var.resumeWith(arrayList);
        }
    }
}
