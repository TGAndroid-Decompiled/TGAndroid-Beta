package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
public final class xe0 {
    public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(xe0.class, "notCompletedCount$volatile");
    public final ch3[] a;
    private volatile int notCompletedCount$volatile;

    public xe0(ch3[] ch3VarArr) {
        this.a = ch3VarArr;
        this.notCompletedCount$volatile = ch3VarArr.length;
    }
}
