package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class woa implements ns5 {
    public final hl7 a = new hl7();
    public final wbd b = new wbd((byte) 7);
    public final t29 c = new t29(new oib(2, null), (byte) 6);

    public woa(String str) {
    }

    @Override
    public final Object a(w83 w83Var) {
        return new Integer(((AtomicInteger) this.b.b).incrementAndGet());
    }

    @Override
    public final Object b(ix2 ix2Var) {
        return new Integer(((AtomicInteger) this.b.b).get());
    }

    @Override
    public final java.lang.Object c(defpackage.rs4 r7, defpackage.ix2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.woa.c(rs4, ix2):java.lang.Object");
    }

    @Override
    public final jn4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.ft4 r6, defpackage.ix2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.woa.e(ft4, ix2):java.lang.Object");
    }
}
