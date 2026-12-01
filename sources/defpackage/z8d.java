package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;
public final class z8d {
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
        Unsafe unsafe = dx.a;
        f = unsafe.objectFieldOffset(z8d.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(z8d.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(z8d.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(z8d.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(z8d.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(z8d.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return dx.a.getIntVolatile(this, g) - dx.a.getIntVolatile(this, e);
    }

    public final zob b() {
        zob zobVar;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            z8d z8dVar = this;
            if (unsafe.compareAndSwapInt(z8dVar, j, intVolatile, intVolatile + 1) && (zobVar = (zob) z8dVar.a.getAndSet(i, null)) != null) {
                if (zobVar.b) {
                    c.decrementAndGet(z8dVar);
                }
                return zobVar;
            }
            this = z8dVar;
        }
    }

    public final zob c(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        zob zobVar = (zob) atomicReferenceArray.get(i2);
        if (zobVar == null || zobVar.b != z) {
            return null;
        }
        while (!atomicReferenceArray.compareAndSet(i2, zobVar, null)) {
            if (atomicReferenceArray.get(i2) != zobVar) {
                return null;
            }
        }
        if (z) {
            c.decrementAndGet(this);
        }
        return zobVar;
    }
}
