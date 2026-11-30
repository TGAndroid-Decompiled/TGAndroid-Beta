package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class yc0 {
    public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(yc0.class, "notCompletedCount$volatile");
    public final de3[] a;
    private volatile int notCompletedCount$volatile;

    public yc0(de3[] de3VarArr) {
        this.a = de3VarArr;
        this.notCompletedCount$volatile = de3VarArr.length;
    }
}
