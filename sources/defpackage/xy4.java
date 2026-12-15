package defpackage;
public final class xy4 implements na7 {
    public static final xy4 b = new xy4((byte) 0);
    public final byte a;

    public xy4(byte b2) {
        this.a = b2;
    }

    @Override
    public final yb9 a(Class cls) {
        switch (this.a) {
            case 0:
                if (az4.class.isAssignableFrom(cls)) {
                    try {
                        return (yb9) az4.d(cls.asSubclass(az4.class)).c(3);
                    } catch (Exception e) {
                        pfc.h("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                hi6.j("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return az4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
