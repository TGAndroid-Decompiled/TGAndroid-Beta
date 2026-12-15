package defpackage;
public final class ztf implements jvf {
    public static final ztf b = new ztf((byte) 0);
    public final byte a;

    public ztf(byte b2) {
        this.a = b2;
    }

    @Override
    public final yvf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (buf.class.isAssignableFrom(cls)) {
                    try {
                        return (yvf) buf.k(cls.asSubclass(buf.class)).h(3, null);
                    } catch (Exception e) {
                        gfc.h("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                ei6.j("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return buf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
