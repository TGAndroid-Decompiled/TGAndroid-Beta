package defpackage;
public final class zy4 implements pa7 {
    public static final zy4 b = new zy4((byte) 0);
    public final byte a;

    public zy4(byte b2) {
        this.a = b2;
    }

    @Override
    public final ac9 a(Class cls) {
        switch (this.a) {
            case 0:
                if (cz4.class.isAssignableFrom(cls)) {
                    try {
                        return (ac9) cz4.d(cls.asSubclass(cz4.class)).c(3);
                    } catch (Exception e) {
                        rfc.h("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                ji6.j("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return cz4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
