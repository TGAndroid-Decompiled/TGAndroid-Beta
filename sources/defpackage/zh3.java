package defpackage;
public final class zh3 implements oyb {
    public final byte a;
    public final Object b;

    public zh3(Object obj, byte b) {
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
                    return (pc7) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    wfa.q(e);
                    return null;
                }
            case 1:
                return (wh3) obj;
            case 2:
                return (bi3) obj;
            case 3:
                return (ij3) obj;
            case 4:
                return (ii3) obj;
            default:
                return (ir9) obj;
        }
    }
}
