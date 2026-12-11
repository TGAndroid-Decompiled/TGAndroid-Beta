package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class wpf extends AbstractOwnableSynchronizer implements Runnable {
    public final oec a;

    public wpf(oec oecVar) {
        this.a = oecVar;
    }

    public static void a(wpf wpfVar, Thread thread) {
        wpfVar.setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override
    public final void run() {
    }
}
