package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class xe0 {
    public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(xe0.class, "notCompletedCount$volatile");
    public final dh3[] a;
    private volatile int notCompletedCount$volatile;

    public xe0(dh3[] dh3VarArr) {
        this.a = dh3VarArr;
        this.notCompletedCount$volatile = dh3VarArr.length;
    }
}
