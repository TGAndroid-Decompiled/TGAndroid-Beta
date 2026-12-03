package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class zra implements hv5 {
    public final yn7 a = new yn7();
    public final rfd b = new rfd((byte) 7);
    public final u59 c = new u59(new tlb(2, null), (byte) 6);

    public zra(String str) {
    }

    @Override
    public final Object a(ma3 ma3Var) {
        return new Integer(((AtomicInteger) this.b.a).incrementAndGet());
    }

    @Override
    public final Object b(wy2 wy2Var) {
        return new Integer(((AtomicInteger) this.b.a).get());
    }

    @Override
    public final java.lang.Object c(defpackage.lu4 r7, defpackage.wy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zra.c(lu4, wy2):java.lang.Object");
    }

    @Override
    public final ep4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.zu4 r6, defpackage.wy2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zra.e(zu4, wy2):java.lang.Object");
    }
}
