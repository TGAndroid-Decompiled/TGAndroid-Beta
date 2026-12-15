package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;
public final class wdd {
    public static final AtomicIntegerFieldUpdater b;
    public static final AtomicIntegerFieldUpdater c;
    public static final long d;
    public static final long e;
    public static final long f;
    public static final long g;
    public final AtomicReferenceArray a = new AtomicReferenceArray(128);
    private volatile int blockingTasksInBuffer$volatile;
    private volatile int consumerIndex$volatile;
    private volatile Object lastScheduledTask$volatile;
    private volatile int producerIndex$volatile;

    static {
        Unsafe unsafe = cy.a;
        f = unsafe.objectFieldOffset(wdd.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(wdd.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(wdd.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(wdd.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(wdd.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(wdd.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return cy.a.getIntVolatile(this, g) - cy.a.getIntVolatile(this, e);
    }

    public final ptb b() {
        ptb ptbVar;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            wdd wddVar = this;
            if (unsafe.compareAndSwapInt(wddVar, j, intVolatile, intVolatile + 1) && (ptbVar = (ptb) wddVar.a.getAndSet(i, null)) != null) {
                if (ptbVar.b) {
                    c.decrementAndGet(wddVar);
                }
                return ptbVar;
            }
            this = wddVar;
        }
    }

    public final ptb c(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        ptb ptbVar = (ptb) atomicReferenceArray.get(i2);
        if (ptbVar == null || ptbVar.b != z) {
            return null;
        }
        while (!atomicReferenceArray.compareAndSet(i2, ptbVar, null)) {
            if (atomicReferenceArray.get(i2) != ptbVar) {
                return null;
            }
        }
        if (z) {
            c.decrementAndGet(this);
        }
        return ptbVar;
    }
}
