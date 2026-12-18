package defpackage;

import java.util.concurrent.ThreadFactory;
public final class xr9 implements ThreadFactory {
    @Override
    public final Thread newThread(Runnable runnable) {
        return new wr9(runnable);
    }
}
