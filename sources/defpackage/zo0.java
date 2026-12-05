package defpackage;

import java.util.concurrent.CountDownLatch;
public final class zo0 implements Runnable {
    public final byte a;
    public final jp0 b;

    public zo0(jp0 jp0Var, byte b) {
        this.a = b;
        this.b = jp0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jp0 jp0Var = this.b;
        switch (b) {
            case 0:
                jp0Var.h0 = false;
                jp0Var.J0(true);
                return;
            case 1:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                jp0Var.F0(countDownLatch, null);
                jp0Var.G0(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                rt7.f(jp0Var.T).d(new zo0(jp0Var, (byte) 4));
                return;
            case 2:
                jp0Var.h0 = false;
                jp0Var.J0(true);
                return;
            case 3:
                jp0Var.h0 = false;
                jp0Var.J0(true);
                return;
            default:
                pl.e3(new zo0(jp0Var, (byte) 0));
                return;
        }
    }
}
