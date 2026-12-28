package defpackage;
public final class ye3 implements qnb {
    public final byte a;
    public final Object b;

    public ye3(Object obj, byte b) {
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
                    return (z57) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    t6a.q(e);
                    return null;
                }
            case 1:
                return (ve3) obj;
            case 2:
                return (af3) obj;
            case 3:
                return (gg3) obj;
            case 4:
                return (hf3) obj;
            default:
                return (xi9) obj;
        }
    }
}
