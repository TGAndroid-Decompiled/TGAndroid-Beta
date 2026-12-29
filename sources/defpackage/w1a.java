package defpackage;

import java.nio.ByteBuffer;
public final class w1a extends rh0 {
    public int d;

    @Override
    public final void b(ByteBuffer byteBuffer) {
        this.d = ysh.a(byteBuffer.get());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && w1a.class == obj.getClass() && this.d == ((w1a) obj).d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.d;
    }

    public final String toString() {
        return "SLConfigDescriptor{predefined=" + this.d + '}';
    }
}
