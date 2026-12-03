package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;
public final class y64 implements bkb, m39 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public y64(Executor executor) {
        this.c = executor;
    }

    public final void a(dl4 dl4Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(q83.class)) {
                this.a.put(q83.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(q83.class)).put(dl4Var, executor);
        }
    }
}
