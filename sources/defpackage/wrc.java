package defpackage;
public abstract class wrc {
    public final xrc a = new xrc();

    public final void a() {
        xrc xrcVar = this.a;
        if (!xrcVar.d) {
            xrcVar.d = true;
            synchronized (xrcVar.a) {
                for (AutoCloseable autoCloseable : xrcVar.b.values()) {
                    xrc.a(autoCloseable);
                }
                for (AutoCloseable autoCloseable2 : xrcVar.c) {
                    xrc.a(autoCloseable2);
                }
                xrcVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
