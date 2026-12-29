package defpackage;

import java.util.concurrent.ThreadFactory;
public final class wl9 implements ThreadFactory {
    @Override
    public final Thread newThread(Runnable runnable) {
        return new vl9(runnable);
    }
}
