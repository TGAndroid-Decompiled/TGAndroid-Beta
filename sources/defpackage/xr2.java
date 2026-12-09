package defpackage;
public final class xr2 implements gz2 {
    public static final xr2 b = new xr2((byte) 0);
    public static final xr2 c = new xr2((byte) 1);
    public final byte a;

    public xr2(byte b2) {
        this.a = b2;
    }

    @Override
    public final tz2 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return g54.a;
        }
    }

    @Override
    public final void resumeWith(Object obj) {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "This continuation is already complete";
            default:
                return super.toString();
        }
    }

    private final void a(Object obj) {
    }
}
