package defpackage;

import java.nio.ByteBuffer;
public final class yh0 extends rb3 {
    public long r;
    public int s;
    public byte w;

    @Override
    public final void clear() {
        super.clear();
        this.s = 0;
    }

    public final boolean d(rb3 rb3Var) {
        ByteBuffer byteBuffer;
        q4f.f(!rb3Var.getFlag(1073741824));
        q4f.f(!rb3Var.hasSupplementalData());
        q4f.f(!rb3Var.isEndOfStream());
        if (e()) {
            if (this.s < this.w) {
                ByteBuffer byteBuffer2 = rb3Var.c;
                if (byteBuffer2 != null && (byteBuffer = this.c) != null) {
                    if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                        return false;
                    }
                }
            } else {
                return false;
            }
        }
        int i = this.s;
        this.s = i + 1;
        if (i == 0) {
            this.e = rb3Var.e;
            if (rb3Var.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer3 = rb3Var.c;
        if (byteBuffer3 != null) {
            b(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.r = rb3Var.e;
        return true;
    }

    public final boolean e() {
        if (this.s > 0) {
            return true;
        }
        return false;
    }
}
