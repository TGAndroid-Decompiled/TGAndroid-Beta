package defpackage;

import java.util.concurrent.Executor;
public final class ye2 implements Executor {
    public final byte a;
    public final Object b;

    public ye2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((dp3) obj).c(runnable);
                return;
            case 1:
                ((njb) obj).e(runnable);
                return;
            case 2:
                ((u05) obj).post(runnable);
                return;
            case 3:
                xec.X(((cz6) obj).l, runnable);
                return;
            case 4:
                ((uz6) obj).m0(runnable);
                return;
            case 5:
                ((w07) obj).R(runnable);
                return;
            case 6:
                ((au9) obj).b.post(runnable);
                return;
            default:
                ((ep3) obj).postRunnable(runnable);
                return;
        }
    }
}
