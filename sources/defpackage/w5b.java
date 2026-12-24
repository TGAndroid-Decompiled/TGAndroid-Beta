package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class w5b implements j46 {
    public final wx7 a = new wx7();
    public final fxd b = new fxd((byte) 7);
    public final r39 c = new r39(new i0c(2, null), (byte) 10);

    public w5b(String str) {
    }

    @Override
    public final Object a(sd3 sd3Var) {
        return new Integer(((AtomicInteger) this.b.b).incrementAndGet());
    }

    @Override
    public final Object b(x13 x13Var) {
        return new Integer(((AtomicInteger) this.b.b).get());
    }

    @Override
    public final java.lang.Object c(defpackage.c15 r7, defpackage.x13 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w5b.c(c15, x13):java.lang.Object");
    }

    @Override
    public final iv4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.q15 r6, defpackage.x13 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w5b.e(q15, x13):java.lang.Object");
    }
}
