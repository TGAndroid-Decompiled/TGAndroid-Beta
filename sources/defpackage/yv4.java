package defpackage;
public final class yv4 implements e67 {
    public static final yv4 b = new yv4((byte) 0);
    public final byte a;

    public yv4(byte b2) {
        this.a = b2;
    }

    @Override
    public final k59 a(Class cls) {
        switch (this.a) {
            case 0:
                if (bw4.class.isAssignableFrom(cls)) {
                    try {
                        return (k59) bw4.d(cls.asSubclass(bw4.class)).c(3);
                    } catch (Exception e) {
                        okb.h("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                no5.i("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return bw4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
