package defpackage;

import java.util.concurrent.CountDownLatch;
public final class zq0 implements Runnable {
    public final byte a;
    public final jr0 b;

    public zq0(jr0 jr0Var, byte b) {
        this.a = b;
        this.b = jr0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jr0 jr0Var = this.b;
        switch (b) {
            case 0:
                jr0Var.k0 = false;
                jr0Var.R0(true);
                return;
            case 1:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                jr0Var.N0(countDownLatch, null);
                jr0Var.O0(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                v28.f(jr0Var.W).d(new zq0(jr0Var, (byte) 4));
                return;
            case 2:
                jr0Var.k0 = false;
                jr0Var.R0(true);
                return;
            case 3:
                jr0Var.k0 = false;
                jr0Var.R0(true);
                return;
            default:
                cn.g3(new zq0(jr0Var, (byte) 0));
                return;
        }
    }
}
