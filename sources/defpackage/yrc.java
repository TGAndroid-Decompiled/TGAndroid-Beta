package defpackage;
public abstract class yrc {
    public final zrc a = new zrc();

    public final void a() {
        zrc zrcVar = this.a;
        if (!zrcVar.d) {
            zrcVar.d = true;
            synchronized (zrcVar.a) {
                for (AutoCloseable autoCloseable : zrcVar.b.values()) {
                    zrc.a(autoCloseable);
                }
                for (AutoCloseable autoCloseable2 : zrcVar.c) {
                    zrc.a(autoCloseable2);
                }
                zrcVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
