package defpackage;
public final class vxf implements fzf {
    public static final vxf b = new vxf((byte) 0);
    public final byte a;

    public vxf(byte b2) {
        this.a = b2;
    }

    @Override
    public final uzf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (xxf.class.isAssignableFrom(cls)) {
                    try {
                        return (uzf) xxf.k(cls.asSubclass(xxf.class)).h(3, null);
                    } catch (Exception e) {
                        xhc.h("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                vi6.i("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return xxf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
