package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;
public final class y9d {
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
        Unsafe unsafe = qx.a;
        f = unsafe.objectFieldOffset(y9d.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(y9d.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(y9d.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(y9d.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(y9d.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(y9d.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return qx.a.getIntVolatile(this, g) - qx.a.getIntVolatile(this, e);
    }

    public final spb b() {
        spb spbVar;
        while (true) {
            Unsafe unsafe = qx.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            y9d y9dVar = this;
            if (unsafe.compareAndSwapInt(y9dVar, j, intVolatile, intVolatile + 1) && (spbVar = (spb) y9dVar.a.getAndSet(i, null)) != null) {
                if (spbVar.b) {
                    c.decrementAndGet(y9dVar);
                }
                return spbVar;
            }
            this = y9dVar;
        }
    }

    public final spb c(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        spb spbVar = (spb) atomicReferenceArray.get(i2);
        if (spbVar == null || spbVar.b != z) {
            return null;
        }
        while (!atomicReferenceArray.compareAndSet(i2, spbVar, null)) {
            if (atomicReferenceArray.get(i2) != spbVar) {
                return null;
            }
        }
        if (z) {
            c.decrementAndGet(this);
        }
        return spbVar;
    }
}
