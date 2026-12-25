package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public class xla {
    public static final AtomicLongFieldUpdater b;
    public static final AtomicLongFieldUpdater c;
    public static final AtomicIntegerFieldUpdater d;
    public static final long e;
    public static final long f;
    public static final long g;
    private volatile int _availablePermits$volatile;
    public final wd1 a;
    private volatile long deqIdx$volatile;
    private volatile long enqIdx$volatile;
    private volatile Object head$volatile;
    private volatile Object tail$volatile;

    static {
        Unsafe unsafe = ez.a;
        f = unsafe.objectFieldOffset(xla.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(xla.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(xla.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(xla.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(xla.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(xla.class.getDeclaredField("_availablePermits$volatile"));
    }

    public xla() {
        zla zlaVar = new zla(0L, null, 2);
        this.head$volatile = zlaVar;
        this.tail$volatile = zlaVar;
        this._availablePermits$volatile = 1;
        this.a = new wd1(this, (byte) 2);
    }

    public final void a(defpackage.hx7 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xla.a(hx7):void");
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xla.b():void");
    }
}
