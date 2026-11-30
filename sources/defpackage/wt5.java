package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class wt5 extends AbstractOwnableSynchronizer implements Runnable {
    public final eac a;

    public wt5(eac eacVar) {
        this.a = eacVar;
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
