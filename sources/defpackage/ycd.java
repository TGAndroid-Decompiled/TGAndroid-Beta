package defpackage;
public final class ycd implements Runnable {
    public final byte a;
    public final bdd b;

    public ycd(bdd bddVar, byte b) {
        this.a = b;
        this.b = bddVar;
    }

    private final void a() {
        bdd bddVar = this.b;
        bddVar.g();
        synchronized (bddVar.a) {
            if (bddVar.u) {
                return;
            }
            bm.h3(new ycd(bddVar, (byte) 2), 1000L);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ycd.run():void");
    }
}
