package defpackage;
public final class z35 implements hh7 {
    public static final z35 b = new z35((byte) 0);
    public final byte a;

    public z35(byte b2) {
        this.a = b2;
    }

    @Override
    public final lk9 a(Class cls) {
        switch (this.a) {
            case 0:
                if (c45.class.isAssignableFrom(cls)) {
                    try {
                        return (lk9) c45.d(cls.asSubclass(c45.class)).c(3);
                    } catch (Exception e) {
                        zwd.h("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                po6.j("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return c45.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
