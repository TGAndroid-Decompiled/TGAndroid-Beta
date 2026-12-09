package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class xja {
    public final g0c a;
    public final x93 b;
    public final AtomicReference c;

    public xja(tz2 tz2Var, g0c g0cVar, x93 x93Var) {
        tz2Var.getClass();
        g0cVar.getClass();
        x93Var.getClass();
        this.a = g0cVar;
        this.b = x93Var;
        this.c = new AtomicReference();
        x3e.b(vne.a(tz2Var), new vja(this, null, (byte) 0));
    }

    public final lha a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = s3e.a(new vja(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (lha) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l != null && num != null) {
            this.a.getClass();
            if (g0c.a().c - l.longValue() < num.intValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final java.lang.Object c(defpackage.lha r5, defpackage.hz2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xja.c(lha, hz2):java.lang.Object");
    }
}
