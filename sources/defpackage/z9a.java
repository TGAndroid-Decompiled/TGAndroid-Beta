package defpackage;

import java.nio.ByteBuffer;
public final class z9a extends ni0 {
    public int d;

    @Override
    public final void b(ByteBuffer byteBuffer) {
        this.d = qef.a(byteBuffer.get());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && z9a.class == obj.getClass() && this.d == ((z9a) obj).d) {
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
