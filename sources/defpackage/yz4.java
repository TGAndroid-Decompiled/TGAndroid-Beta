package defpackage;
public final class yz4 implements ja7 {
    public static final yz4 b = new yz4((byte) 0);
    public final byte a;

    public yz4(byte b2) {
        this.a = b2;
    }

    @Override
    public final kb9 a(Class cls) {
        switch (this.a) {
            case 0:
                if (b05.class.isAssignableFrom(cls)) {
                    try {
                        return (kb9) b05.d(cls.asSubclass(b05.class)).c(3);
                    } catch (Exception e) {
                        wte.i("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                ji6.l("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return b05.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
