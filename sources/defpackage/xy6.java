package defpackage;
public final class xy6 {
    public final Object a;
    public final byte b;

    public xy6(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof xz6) {
            this.b = (byte) 2;
        } else {
            h58.d();
            throw null;
        }
    }
}
