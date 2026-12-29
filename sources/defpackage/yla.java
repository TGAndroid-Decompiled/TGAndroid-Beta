package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class yla {
    public final upe a;
    public final p93 b;
    public final AtomicReference c;

    public yla(jz2 jz2Var, upe upeVar, p93 p93Var) {
        jz2Var.getClass();
        upeVar.getClass();
        p93Var.getClass();
        this.a = upeVar;
        this.b = p93Var;
        this.c = new AtomicReference();
        uwg.b(pih.a(jz2Var), new wla(this, null, (byte) 0));
    }

    public final lja a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = rwg.a(new wla(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (lja) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l != null && num != null) {
            this.a.getClass();
            if (upe.a().c - l.longValue() < num.intValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final java.lang.Object c(defpackage.lja r5, defpackage.xy2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yla.c(lja, xy2):java.lang.Object");
    }
}
