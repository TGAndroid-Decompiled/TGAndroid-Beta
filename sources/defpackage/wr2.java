package defpackage;
public final class wr2 implements dz2 {
    public static final wr2 b = new wr2((byte) 0);
    public static final wr2 c = new wr2((byte) 1);
    public final byte a;

    public wr2(byte b2) {
        this.a = b2;
    }

    @Override
    public final qz2 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return e54.a;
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
