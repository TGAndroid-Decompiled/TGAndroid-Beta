package defpackage;

import java.util.concurrent.Executor;
public final class wg2 implements Executor {
    public final byte a;
    public final Object b;

    public wg2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((tr3) obj).b(runnable);
                return;
            case 1:
                ((erb) obj).e(runnable);
                return;
            case 2:
                ((v55) obj).post(runnable);
                return;
            case 3:
                smc.X(((g47) obj).l, runnable);
                return;
            case 4:
                ((x47) obj).m0(runnable);
                return;
            case 5:
                ((z57) obj).R(runnable);
                return;
            case 6:
                ((r0a) obj).b.post(runnable);
                return;
            default:
                ((ur3) obj).postRunnable(runnable);
                return;
        }
    }
}
