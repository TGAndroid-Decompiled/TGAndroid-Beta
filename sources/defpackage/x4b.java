package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class x4b implements g46 {
    public final ix7 a = new ix7();
    public final wvd b = new wvd((byte) 7);
    public final r29 c = new r29(new bzb(2, null), (byte) 10);

    public x4b(String str) {
    }

    @Override
    public final Object a(qd3 qd3Var) {
        return new Integer(((AtomicInteger) this.b.b).incrementAndGet());
    }

    @Override
    public final Object b(v13 v13Var) {
        return new Integer(((AtomicInteger) this.b.b).get());
    }

    @Override
    public final java.lang.Object c(defpackage.a15 r7, defpackage.v13 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x4b.c(a15, v13):java.lang.Object");
    }

    @Override
    public final gv4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.o15 r6, defpackage.v13 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x4b.e(o15, v13):java.lang.Object");
    }
}
