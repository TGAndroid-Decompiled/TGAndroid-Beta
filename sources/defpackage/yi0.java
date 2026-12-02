package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class yi0 implements Runnable {
    public final byte a;
    public final AtomicInteger b;
    public final AtomicInteger c;
    public final aw6 d;

    public yi0(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, aw6 aw6Var, byte b) {
        this.a = b;
        this.b = atomicInteger;
        this.c = atomicInteger2;
        this.d = aw6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        aw6 aw6Var = this.d;
        AtomicInteger atomicInteger = this.c;
        AtomicInteger atomicInteger2 = this.b;
        switch (b) {
            case 0:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && aw6Var != null) {
                    aw6Var.run();
                    return;
                }
                return;
            case 1:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && aw6Var != null) {
                    aw6Var.run();
                    return;
                }
                return;
            default:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && aw6Var != null) {
                    aw6Var.run();
                    return;
                }
                return;
        }
    }
}
