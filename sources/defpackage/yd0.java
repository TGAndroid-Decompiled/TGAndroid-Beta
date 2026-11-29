package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class yd0 {
    public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(yd0.class, "notCompletedCount$volatile");
    public final bf3[] a;
    private volatile int notCompletedCount$volatile;

    public yd0(bf3[] bf3VarArr) {
        this.a = bf3VarArr;
        this.notCompletedCount$volatile = bf3VarArr.length;
    }
}
