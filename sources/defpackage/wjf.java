package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class wjf extends AbstractOwnableSynchronizer implements Runnable {
    public final x8c a;

    public wjf(x8c x8cVar) {
        this.a = x8cVar;
    }

    public static void a(wjf wjfVar, Thread thread) {
        wjfVar.setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override
    public final void run() {
    }
}
