package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class wd0 {
    public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(wd0.class, "notCompletedCount$volatile");
    public final sf3[] a;
    private volatile int notCompletedCount$volatile;

    public wd0(sf3[] sf3VarArr) {
        this.a = sf3VarArr;
        this.notCompletedCount$volatile = sf3VarArr.length;
    }
}
