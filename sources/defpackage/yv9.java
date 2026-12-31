package defpackage;

import java.nio.ByteBuffer;
public final class yv9 extends lh0 {
    public int d;

    @Override
    public final void b(ByteBuffer byteBuffer) {
        this.d = i1i.a(byteBuffer.get());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && yv9.class == obj.getClass() && this.d == ((yv9) obj).d) {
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
