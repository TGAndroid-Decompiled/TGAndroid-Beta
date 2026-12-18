package defpackage;

import java.util.concurrent.Executor;
public final class zh2 implements Executor {
    public final byte a;
    public final Object b;

    public zh2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((iu3) obj).b(runnable);
                return;
            case 1:
                ((ia5) obj).post(runnable);
                return;
            case 2:
                ovc.c0(((w97) obj).l, runnable);
                return;
            case 3:
                ((na7) obj).m0(runnable);
                return;
            case 4:
                ((pb7) obj).R(runnable);
                return;
            case 5:
                ((d8a) obj).b.post(runnable);
                return;
            default:
                ((ju3) obj).postRunnable(runnable);
                return;
        }
    }
}
