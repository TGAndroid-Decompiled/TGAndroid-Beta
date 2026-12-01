package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;
public final class y8d {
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
        f = unsafe.objectFieldOffset(y8d.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(y8d.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(y8d.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(y8d.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(y8d.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(y8d.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return dx.a.getIntVolatile(this, g) - dx.a.getIntVolatile(this, e);
    }

    public final yob b() {
        yob yobVar;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            y8d y8dVar = this;
            if (unsafe.compareAndSwapInt(y8dVar, j, intVolatile, intVolatile + 1) && (yobVar = (yob) y8dVar.a.getAndSet(i, null)) != null) {
                if (yobVar.b) {
                    c.decrementAndGet(y8dVar);
                }
                return yobVar;
            }
            this = y8dVar;
        }
    }

    public final yob c(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        yob yobVar = (yob) atomicReferenceArray.get(i2);
        if (yobVar == null || yobVar.b != z) {
            return null;
        }
        while (!atomicReferenceArray.compareAndSet(i2, yobVar, null)) {
            if (atomicReferenceArray.get(i2) != yobVar) {
                return null;
            }
        }
        if (z) {
            c.decrementAndGet(this);
        }
        return yobVar;
    }
}
