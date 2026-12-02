package defpackage;

import java.util.concurrent.CountDownLatch;
public final class yo0 implements Runnable {
    public final byte a;
    public final ip0 b;

    public yo0(ip0 ip0Var, byte b) {
        this.a = b;
        this.b = ip0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ip0 ip0Var = this.b;
        switch (b) {
            case 0:
                ip0Var.h0 = false;
                ip0Var.J0(true);
                return;
            case 1:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                ip0Var.F0(countDownLatch, null);
                ip0Var.G0(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                es7.f(ip0Var.T).d(new yo0(ip0Var, (byte) 4));
                return;
            case 2:
                ip0Var.h0 = false;
                ip0Var.J0(true);
                return;
            case 3:
                ip0Var.h0 = false;
                ip0Var.J0(true);
                return;
            default:
                ol.d3(new yo0(ip0Var, (byte) 0));
                return;
        }
    }
}
