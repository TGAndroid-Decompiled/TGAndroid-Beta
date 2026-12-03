package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;
public final class z64 implements ckb, n39 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public z64(Executor executor) {
        this.c = executor;
    }

    public final void a(el4 el4Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(r83.class)) {
                this.a.put(r83.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(r83.class)).put(el4Var, executor);
        }
    }
}
