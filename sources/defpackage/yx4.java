package defpackage;
public final class yx4 implements q87 {
    public static final yx4 b = new yx4((byte) 0);
    public final byte a;

    public yx4(byte b2) {
        this.a = b2;
    }

    @Override
    public final o99 a(Class cls) {
        switch (this.a) {
            case 0:
                if (by4.class.isAssignableFrom(cls)) {
                    try {
                        return (o99) by4.d(cls.asSubclass(by4.class)).c(3);
                    } catch (Exception e) {
                        ucc.g("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                zf6.i("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return by4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
