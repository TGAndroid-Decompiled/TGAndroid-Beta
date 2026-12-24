package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public class xma {
    public static final AtomicLongFieldUpdater b;
    public static final AtomicLongFieldUpdater c;
    public static final AtomicIntegerFieldUpdater d;
    public static final long e;
    public static final long f;
    public static final long g;
    private volatile int _availablePermits$volatile;
    public final yd1 a;
    private volatile long deqIdx$volatile;
    private volatile long enqIdx$volatile;
    private volatile Object head$volatile;
    private volatile Object tail$volatile;

    static {
        Unsafe unsafe = ez.a;
        f = unsafe.objectFieldOffset(xma.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(xma.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(xma.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(xma.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(xma.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(xma.class.getDeclaredField("_availablePermits$volatile"));
    }

    public xma() {
        zma zmaVar = new zma(0L, null, 2);
        this.head$volatile = zmaVar;
        this.tail$volatile = zmaVar;
        this._availablePermits$volatile = 1;
        this.a = new yd1(this, (byte) 2);
    }

    public final void a(defpackage.vx7 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xma.a(vx7):void");
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xma.b():void");
    }
}
