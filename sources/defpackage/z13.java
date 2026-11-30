package defpackage;
public final class z13 extends wt4 implements kt4 {
    public final byte a;

    public z13(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.a = b;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((w23) this.receiver).getClass();
                return w23.a((String) obj, (String) obj2);
            case 1:
                ((w23) this.receiver).getClass();
                return w23.b((String) obj, (String) obj2);
            case 2:
                ((w23) this.receiver).getClass();
                return w23.a((String) obj, (String) obj2);
            case 3:
                ((w23) this.receiver).getClass();
                return w23.b((String) obj, (String) obj2);
            default:
                ((w23) this.receiver).getClass();
                return w23.b((String) obj, (String) obj2);
        }
    }
}
