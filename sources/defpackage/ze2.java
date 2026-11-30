package defpackage;

import java.util.concurrent.Executor;
public final class ze2 implements Executor {
    public final byte a;
    public final Object b;

    public ze2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((gp3) obj).c(runnable);
                return;
            case 1:
                ((ukb) obj).e(runnable);
                return;
            case 2:
                ((p15) obj).post(runnable);
                return;
            case 3:
                egc.X(((d07) obj).l, runnable);
                return;
            case 4:
                ((v07) obj).m0(runnable);
                return;
            case 5:
                ((x17) obj).R(runnable);
                return;
            case 6:
                ((jv9) obj).b.post(runnable);
                return;
            default:
                ((hp3) obj).postRunnable(runnable);
                return;
        }
    }
}
