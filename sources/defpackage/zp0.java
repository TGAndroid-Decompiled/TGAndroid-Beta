package defpackage;

import java.util.concurrent.CountDownLatch;
public final class zp0 implements Runnable {
    public final byte a;
    public final hq0 b;

    public zp0(hq0 hq0Var, byte b) {
        this.a = b;
        this.b = hq0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hq0 hq0Var = this.b;
        switch (b) {
            case 0:
                hq0Var.k0 = false;
                hq0Var.R0(true);
                return;
            case 1:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                hq0Var.N0(countDownLatch, null);
                hq0Var.O0(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                yv7.f(hq0Var.W).d(new zp0(hq0Var, (byte) 4));
                return;
            case 2:
                hq0Var.k0 = false;
                hq0Var.R0(true);
                return;
            case 3:
                hq0Var.k0 = false;
                hq0Var.R0(true);
                return;
            default:
                nm.h3(new zp0(hq0Var, (byte) 0));
                return;
        }
    }
}
