package defpackage;
public final class x13 extends hv4 implements vu4 {
    public final byte a;

    public x13(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.a = b;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((t23) this.receiver).getClass();
                return t23.a((String) obj, (String) obj2);
            case 1:
                ((t23) this.receiver).getClass();
                return t23.b((String) obj, (String) obj2);
            case 2:
                ((t23) this.receiver).getClass();
                return t23.a((String) obj, (String) obj2);
            case 3:
                ((t23) this.receiver).getClass();
                return t23.b((String) obj, (String) obj2);
            default:
                ((t23) this.receiver).getClass();
                return t23.b((String) obj, (String) obj2);
        }
    }
}
