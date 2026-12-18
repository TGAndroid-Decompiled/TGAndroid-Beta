package defpackage;
public final class xg3 implements sxb {
    public final byte a;
    public final Object b;

    public xg3(Object obj, byte b) {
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
                    return (rb7) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    ffa.o(e);
                    return null;
                }
            case 1:
                return (ug3) obj;
            case 2:
                return (zg3) obj;
            case 3:
                return (fi3) obj;
            case 4:
                return (gh3) obj;
            default:
                return (qq9) obj;
        }
    }
}
