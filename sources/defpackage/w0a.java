package defpackage;

import java.nio.ByteBuffer;
public final class w0a extends bh0 {
    public int d;

    @Override
    public final void b(ByteBuffer byteBuffer) {
        this.d = i1f.a(byteBuffer.get());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && w0a.class == obj.getClass() && this.d == ((w0a) obj).d) {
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
