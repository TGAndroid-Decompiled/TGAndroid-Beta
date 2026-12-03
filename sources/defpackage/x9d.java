package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;
public final class x9d {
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
        f = unsafe.objectFieldOffset(x9d.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(x9d.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(x9d.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(x9d.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(x9d.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(x9d.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return qx.a.getIntVolatile(this, g) - qx.a.getIntVolatile(this, e);
    }

    public final rpb b() {
        rpb rpbVar;
        while (true) {
            Unsafe unsafe = qx.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            x9d x9dVar = this;
            if (unsafe.compareAndSwapInt(x9dVar, j, intVolatile, intVolatile + 1) && (rpbVar = (rpb) x9dVar.a.getAndSet(i, null)) != null) {
                if (rpbVar.b) {
                    c.decrementAndGet(x9dVar);
                }
                return rpbVar;
            }
            this = x9dVar;
        }
    }

    public final rpb c(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        rpb rpbVar = (rpb) atomicReferenceArray.get(i2);
        if (rpbVar == null || rpbVar.b != z) {
            return null;
        }
        while (!atomicReferenceArray.compareAndSet(i2, rpbVar, null)) {
            if (atomicReferenceArray.get(i2) != rpbVar) {
                return null;
            }
        }
        if (z) {
            c.decrementAndGet(this);
        }
        return rpbVar;
    }
}
