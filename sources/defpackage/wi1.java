package defpackage;

import java.util.concurrent.CountDownLatch;
public final class wi1 implements Runnable {
    public final byte a;
    public final zi1 b;

    public wi1(zi1 zi1Var, byte b) {
        this.a = b;
        this.b = zi1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zi1 zi1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                zi1Var.a(countDownLatch, null);
                zi1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                cm.f3(new wi1(zi1Var, (byte) 3));
                return;
            case 1:
                zi1Var.K = false;
                zi1Var.d(true);
                return;
            case 2:
                zi1Var.K = false;
                zi1Var.d(true);
                return;
            default:
                zi1Var.K = false;
                zi1Var.d(true);
                return;
        }
    }
}
