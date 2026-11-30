package defpackage;

import java.util.concurrent.Executor;
public final class xo3 implements Executor {
    public static final xo3 b = new xo3((byte) 0);
    public static final xo3 c = new xo3((byte) 1);
    public static final xo3 d = new xo3((byte) 2);
    public static final xo3 e = new xo3((byte) 3);
    public final byte a;

    public xo3(byte b2) {
        this.a = b2;
    }

    @Override
    public final void execute(Runnable runnable) {
        switch (this.a) {
            case 0:
                runnable.run();
                return;
            case 1:
                runnable.run();
                return;
            case 2:
                runnable.run();
                return;
            default:
                runnable.run();
                return;
        }
    }
}
