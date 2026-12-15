package defpackage;

import java.util.concurrent.ThreadFactory;
public final class xk9 implements ThreadFactory {
    @Override
    public final Thread newThread(Runnable runnable) {
        return new wk9(runnable);
    }
}
