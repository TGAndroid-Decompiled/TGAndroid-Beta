package defpackage;

import java.nio.ByteBuffer;
public abstract class w1f {
    public final ch7 a(eh7 eh7Var) {
        boolean z;
        ByteBuffer byteBuffer = eh7Var.c;
        byteBuffer.getClass();
        if (byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            z = true;
        } else {
            z = false;
        }
        yye.f(z);
        return b(eh7Var, byteBuffer);
    }

    public abstract ch7 b(eh7 eh7Var, ByteBuffer byteBuffer);
}
