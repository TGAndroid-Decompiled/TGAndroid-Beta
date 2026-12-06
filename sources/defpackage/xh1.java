package defpackage;

import java.util.concurrent.CountDownLatch;
public final class xh1 implements Runnable {
    public final byte a;
    public final ai1 b;

    public xh1(ai1 ai1Var, byte b) {
        this.a = b;
        this.b = ai1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ai1 ai1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                ai1Var.a(countDownLatch, null);
                ai1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                ul.e3(new xh1(ai1Var, (byte) 3));
                return;
            case 1:
                ai1Var.H = false;
                ai1Var.d(true);
                return;
            case 2:
                ai1Var.H = false;
                ai1Var.d(true);
                return;
            default:
                ai1Var.H = false;
                ai1Var.d(true);
                return;
        }
    }
}
