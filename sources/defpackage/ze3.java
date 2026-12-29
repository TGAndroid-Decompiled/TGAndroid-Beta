package defpackage;
public final class ze3 implements ypb {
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
                    return (g77) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    xha.p(e);
                    return null;
                }
            case 1:
                return (we3) obj;
            case 2:
                return (bf3) obj;
            case 3:
                return (hg3) obj;
            case 4:
                return (if3) obj;
            default:
                return (pk9) obj;
        }
    }
}
