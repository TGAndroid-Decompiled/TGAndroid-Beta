package defpackage;
public final class z53 extends b63 {
    public static final z53 c = new z53("", (byte) 0);
    public static final z53 d = new z53("", (byte) 1);
    public final byte b;

    public z53(Comparable comparable, byte b) {
        super(comparable);
        this.b = b;
    }

    @Override
    public final int a(b63 b63Var) {
        switch (this.b) {
            case 0:
                if (b63Var == this) {
                    return 0;
                }
                return 1;
            case 1:
                if (b63Var == this) {
                    return 0;
                }
                return -1;
            default:
                return super.compareTo(b63Var);
        }
    }

    @Override
    public final void b(StringBuilder sb) {
        switch (this.b) {
            case 0:
                throw new AssertionError();
            case 1:
                sb.append("(-∞");
                return;
            default:
                sb.append('[');
                sb.append(this.a);
                return;
        }
    }

    @Override
    public final void c(StringBuilder sb) {
        switch (this.b) {
            case 0:
                sb.append("+∞)");
                return;
            case 1:
                throw new AssertionError();
            default:
                sb.append(this.a);
                sb.append(')');
                return;
        }
    }

    @Override
    public final int compareTo(Object obj) {
        switch (this.b) {
            case 0:
                if (((b63) obj) == this) {
                    return 0;
                }
                return 1;
            case 1:
                if (((b63) obj) == this) {
                    return 0;
                }
                return -1;
            default:
                return super.compareTo(obj);
        }
    }

    @Override
    public final Comparable d() {
        switch (this.b) {
            case 0:
                throw new IllegalStateException("range unbounded on this side");
            case 1:
                throw new IllegalStateException("range unbounded on this side");
            default:
                return super.d();
        }
    }

    @Override
    public final boolean e(Comparable comparable) {
        switch (this.b) {
            case 0:
                return false;
            case 1:
                return true;
            default:
                int i = l79.c;
                if (this.a.compareTo(comparable) > 0) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final int hashCode() {
        switch (this.b) {
            case 0:
                return System.identityHashCode(this);
            case 1:
                return System.identityHashCode(this);
            default:
                return this.a.hashCode();
        }
    }

    public final String toString() {
        switch (this.b) {
            case 0:
                return "+∞";
            case 1:
                return "-∞";
            default:
                return "\\" + this.a + "/";
        }
    }
}
