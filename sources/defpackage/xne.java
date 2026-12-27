package defpackage;
public abstract class xne {
    public final yne a = new yne();

    public final void a() {
        yne yneVar = this.a;
        if (!yneVar.d) {
            yneVar.d = true;
            synchronized (yneVar.a) {
                for (AutoCloseable autoCloseable : yneVar.b.values()) {
                    yne.a(autoCloseable);
                }
                for (AutoCloseable autoCloseable2 : yneVar.c) {
                    yne.a(autoCloseable2);
                }
                yneVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
