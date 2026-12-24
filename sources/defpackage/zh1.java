package defpackage;

import java.util.concurrent.CountDownLatch;
public final class zh1 implements Runnable {
    public final byte a;
    public final ci1 b;

    public zh1(ci1 ci1Var, byte b) {
        this.a = b;
        this.b = ci1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ci1 ci1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                ci1Var.a(countDownLatch, null);
                ci1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                bm.g3(new zh1(ci1Var, (byte) 3));
                return;
            case 1:
                ci1Var.H = false;
                ci1Var.d(true);
                return;
            case 2:
                ci1Var.H = false;
                ci1Var.d(true);
                return;
            default:
                ci1Var.H = false;
                ci1Var.d(true);
                return;
        }
    }
}
