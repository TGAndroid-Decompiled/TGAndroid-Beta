package defpackage;
public final class x33 extends fw4 implements tv4 {
    public final byte a;

    public x33(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.a = b;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((t43) this.receiver).getClass();
                return t43.a((String) obj, (String) obj2);
            case 1:
                ((t43) this.receiver).getClass();
                return t43.b((String) obj, (String) obj2);
            case 2:
                ((t43) this.receiver).getClass();
                return t43.a((String) obj, (String) obj2);
            case 3:
                ((t43) this.receiver).getClass();
                return t43.b((String) obj, (String) obj2);
            default:
                ((t43) this.receiver).getClass();
                return t43.b((String) obj, (String) obj2);
        }
    }
}
