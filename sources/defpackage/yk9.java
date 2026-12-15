package defpackage;

import java.util.concurrent.ThreadFactory;
public final class yk9 implements ThreadFactory {
    @Override
    public final Thread newThread(Runnable runnable) {
        return new xk9(runnable);
    }
}
