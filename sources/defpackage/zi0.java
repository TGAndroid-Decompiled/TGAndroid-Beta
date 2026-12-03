package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class zi0 implements Runnable {
    public final byte a;
    public final AtomicInteger b;
    public final AtomicInteger c;
    public final bw6 d;

    public zi0(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, bw6 bw6Var, byte b) {
        this.a = b;
        this.b = atomicInteger;
        this.c = atomicInteger2;
        this.d = bw6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bw6 bw6Var = this.d;
        AtomicInteger atomicInteger = this.c;
        AtomicInteger atomicInteger2 = this.b;
        switch (b) {
            case 0:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && bw6Var != null) {
                    bw6Var.run();
                    return;
                }
                return;
            case 1:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && bw6Var != null) {
                    bw6Var.run();
                    return;
                }
                return;
            default:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && bw6Var != null) {
                    bw6Var.run();
                    return;
                }
                return;
        }
    }
}
