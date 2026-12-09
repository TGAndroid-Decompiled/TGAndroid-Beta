package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class wua implements ax5 {
    public final xp7 a = new xp7();
    public final fid b = new fid((byte) 6);
    public final n19 c = new n19(new lob(2, null), (byte) 8);

    public wua(String str) {
    }

    @Override
    public final Object a(wa3 wa3Var) {
        return new Integer(((AtomicInteger) this.b.b).incrementAndGet());
    }

    @Override
    public final Object b(gz2 gz2Var) {
        return new Integer(((AtomicInteger) this.b.b).get());
    }

    @Override
    public final java.lang.Object c(defpackage.fv4 r7, defpackage.gz2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wua.c(fv4, gz2):java.lang.Object");
    }

    @Override
    public final wp4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.tv4 r6, defpackage.gz2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wua.e(tv4, gz2):java.lang.Object");
    }
}
