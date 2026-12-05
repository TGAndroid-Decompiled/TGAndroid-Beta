package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class xv5 extends AbstractOwnableSynchronizer implements Runnable {
    public final udc a;

    public xv5(udc udcVar) {
        this.a = udcVar;
    }

    public final void a(Thread thread) {
        setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override
    public final void run() {
    }
}
