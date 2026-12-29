package defpackage;
public final class zz4 implements pb7 {
    public static final zz4 b = new zz4((byte) 0);
    public final byte a;

    public zz4(byte b2) {
        this.a = b2;
    }

    @Override
    public final dd9 a(Class cls) {
        switch (this.a) {
            case 0:
                if (c05.class.isAssignableFrom(cls)) {
                    try {
                        return (dd9) c05.d(cls.asSubclass(c05.class)).c(3);
                    } catch (Exception e) {
                        cze.g("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                ej6.j("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return c05.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
