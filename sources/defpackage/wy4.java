package defpackage;
public final class wy4 implements ma7 {
    public static final wy4 b = new wy4((byte) 0);
    public final byte a;

    public wy4(byte b2) {
        this.a = b2;
    }

    @Override
    public final xb9 a(Class cls) {
        switch (this.a) {
            case 0:
                if (zy4.class.isAssignableFrom(cls)) {
                    try {
                        return (xb9) zy4.d(cls.asSubclass(zy4.class)).c(3);
                    } catch (Exception e) {
                        nfc.h("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                gi6.j("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return zy4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
