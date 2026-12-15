package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
public final class zrf extends AbstractOwnableSynchronizer implements Runnable {
    public final ogc a;

    public zrf(ogc ogcVar) {
        this.a = ogcVar;
    }

    public static void a(zrf zrfVar, Thread thread) {
        zrfVar.setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override
    public final void run() {
    }
}
