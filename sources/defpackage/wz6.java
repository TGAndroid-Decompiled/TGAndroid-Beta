package defpackage;
public final class wz6 {
    public final Object a;
    public final byte b;

    public wz6(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof x07) {
            this.b = (byte) 2;
        } else {
            hb8.i();
            throw null;
        }
    }
}
