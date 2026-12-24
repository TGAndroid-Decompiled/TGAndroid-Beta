package defpackage;
public final class ze3 implements zrb {
    public final byte a;
    public final Object b;

    public ze3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (e77) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    ila.m(e);
                    return null;
                }
            case 1:
                return (we3) obj;
            case 2:
                return (eg3) obj;
            case 3:
                return (gf3) obj;
            default:
                return (h2a) obj;
        }
    }
}
