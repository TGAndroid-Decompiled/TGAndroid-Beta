package defpackage;

import java.util.concurrent.ThreadFactory;
public final class yi9 implements ThreadFactory {
    @Override
    public final Thread newThread(Runnable runnable) {
        return new xi9(runnable);
    }
}
