package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;
public final class y0g {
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
        Unsafe unsafe = ny.a;
        f = unsafe.objectFieldOffset(y0g.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(y0g.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(y0g.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(y0g.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(y0g.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(y0g.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return ny.a.getIntVolatile(this, g) - ny.a.getIntVolatile(this, e);
    }

    public final wee b() {
        wee weeVar;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            y0g y0gVar = this;
            if (unsafe.compareAndSwapInt(y0gVar, j, intVolatile, intVolatile + 1) && (weeVar = (wee) y0gVar.a.getAndSet(i, null)) != null) {
                if (weeVar.b) {
                    c.decrementAndGet(y0gVar);
                }
                return weeVar;
            }
            this = y0gVar;
        }
    }

    public final wee c(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        wee weeVar = (wee) atomicReferenceArray.get(i2);
        if (weeVar == null || weeVar.b != z) {
            return null;
        }
        while (!atomicReferenceArray.compareAndSet(i2, weeVar, null)) {
            if (atomicReferenceArray.get(i2) != weeVar) {
                return null;
            }
        }
        if (z) {
            c.decrementAndGet(this);
        }
        return weeVar;
    }
}
