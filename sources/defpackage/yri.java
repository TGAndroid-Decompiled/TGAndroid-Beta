package defpackage;
public final class yri implements iti {
    public static final yri b = new yri((byte) 0);
    public final byte a;

    public yri(byte b2) {
        this.a = b2;
    }

    @Override
    public final xti zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (asi.class.isAssignableFrom(cls)) {
                    try {
                        return (xti) asi.k(cls.asSubclass(asi.class)).h(3, null);
                    } catch (Exception e) {
                        v8f.h("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                qf6.j("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return asi.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
