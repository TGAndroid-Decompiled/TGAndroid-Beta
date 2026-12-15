package defpackage;

import java.nio.ByteBuffer;
public abstract class y9f {
    public final hm7 a(jm7 jm7Var) {
        boolean z;
        ByteBuffer byteBuffer = jm7Var.c;
        byteBuffer.getClass();
        if (byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            z = true;
        } else {
            z = false;
        }
        a7f.f(z);
        return b(jm7Var, byteBuffer);
    }

    public abstract hm7 b(jm7 jm7Var, ByteBuffer byteBuffer);
}
