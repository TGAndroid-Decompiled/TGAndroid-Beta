package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class wk0 implements Runnable {
    public final byte a;
    public final AtomicInteger b;
    public final AtomicInteger c;
    public final o57 d;

    public wk0(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, o57 o57Var, byte b) {
        this.a = b;
        this.b = atomicInteger;
        this.c = atomicInteger2;
        this.d = o57Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o57 o57Var = this.d;
        AtomicInteger atomicInteger = this.c;
        AtomicInteger atomicInteger2 = this.b;
        switch (b) {
            case 0:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && o57Var != null) {
                    o57Var.run();
                    return;
                }
                return;
            case 1:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && o57Var != null) {
                    o57Var.run();
                    return;
                }
                return;
            default:
                if (atomicInteger2.incrementAndGet() == atomicInteger.get() && o57Var != null) {
                    o57Var.run();
                    return;
                }
                return;
        }
    }
}
