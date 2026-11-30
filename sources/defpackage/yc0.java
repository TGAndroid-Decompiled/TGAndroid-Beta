package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class yc0 {
    public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(yc0.class, "notCompletedCount$volatile");
    public final ae3[] a;
    private volatile int notCompletedCount$volatile;

    public yc0(ae3[] ae3VarArr) {
        this.a = ae3VarArr;
        this.notCompletedCount$volatile = ae3VarArr.length;
    }
}
