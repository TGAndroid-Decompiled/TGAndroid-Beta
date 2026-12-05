package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class wd0 {
    public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(wd0.class, "notCompletedCount$volatile");
    public final rf3[] a;
    private volatile int notCompletedCount$volatile;

    public wd0(rf3[] rf3VarArr) {
        this.a = rf3VarArr;
        this.notCompletedCount$volatile = rf3VarArr.length;
    }
}
