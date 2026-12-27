package defpackage;

import java.util.concurrent.CountDownLatch;
public final class wq0 implements Runnable {
    public final byte a;
    public final fr0 b;

    public wq0(fr0 fr0Var, byte b) {
        this.a = b;
        this.b = fr0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fr0 fr0Var = this.b;
        switch (b) {
            case 0:
                fr0Var.k0 = false;
                fr0Var.R0(true);
                return;
            case 1:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                fr0Var.N0(countDownLatch, null);
                fr0Var.O0(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                e38.f(fr0Var.W).d(new wq0(fr0Var, (byte) 4));
                return;
            case 2:
                fr0Var.k0 = false;
                fr0Var.R0(true);
                return;
            case 3:
                fr0Var.k0 = false;
                fr0Var.R0(true);
                return;
            default:
                an.h3(new wq0(fr0Var, (byte) 0));
                return;
        }
    }
}
