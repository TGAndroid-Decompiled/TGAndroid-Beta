package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class yva implements ux5 {
    public final gq7 a = new gq7();
    public final rjd b = new rjd((byte) 7);
    public final uz8 c = new uz8(new spb(2, null), (byte) 9);

    public yva(String str) {
    }

    @Override
    public final Object a(ib3 ib3Var) {
        return new Integer(((AtomicInteger) this.b.a).incrementAndGet());
    }

    @Override
    public final Object b(qz2 qz2Var) {
        return new Integer(((AtomicInteger) this.b.a).get());
    }

    @Override
    public final java.lang.Object c(defpackage.qv4 r7, defpackage.qz2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yva.c(qv4, qz2):java.lang.Object");
    }

    @Override
    public final hq4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.ew4 r6, defpackage.qz2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yva.e(ew4, qz2):java.lang.Object");
    }
}
