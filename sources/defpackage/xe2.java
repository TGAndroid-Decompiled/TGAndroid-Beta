package defpackage;

import java.util.concurrent.Executor;
public final class xe2 implements Executor {
    public final byte a;
    public final Object b;

    public xe2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((tq3) obj).b(runnable);
                return;
            case 1:
                ((q45) obj).post(runnable);
                return;
            case 2:
                pjf.c0(((n17) obj).l, runnable);
                return;
            case 3:
                ((g27) obj).m0(runnable);
                return;
            case 4:
                ((i37) obj).R(runnable);
                return;
            case 5:
                ((qv9) obj).b.post(runnable);
                return;
            default:
                ((uq3) obj).postRunnable(runnable);
                return;
        }
    }
}
