package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class vua {
    public final ncc a;
    public final tc3 b;
    public final AtomicReference c;

    public vua(k23 k23Var, ncc nccVar, tc3 tc3Var) {
        k23Var.getClass();
        nccVar.getClass();
        tc3Var.getClass();
        this.a = nccVar;
        this.b = tc3Var;
        this.c = new AtomicReference();
        bje.b(v3f.a(k23Var), new tua(this, null, (byte) 0));
    }

    public final hsa a() {
        AtomicReference atomicReference = this.c;
        if (atomicReference.get() == null) {
            Object a = yie.a(new tua(this, null, (byte) 1));
            while (!atomicReference.compareAndSet(null, a) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (hsa) obj;
    }

    public final boolean b() {
        Long l = a().e;
        Integer num = a().d;
        if (l != null && num != null) {
            this.a.getClass();
            if (ncc.a().c - l.longValue() < num.intValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final java.lang.Object c(defpackage.hsa r5, defpackage.y13 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vua.c(hsa, y13):java.lang.Object");
    }
}
