package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class y3f {
    public static final Charset a = Charset.forName("UTF-8");
    public static final byte[] b;

    static {
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        b = bArr;
        ByteBuffer.wrap(bArr);
        int length = bArr.length;
        try {
            if (length >= 0) {
                if (length <= Integer.MAX_VALUE) {
                    return;
                }
                throw x4f.a();
            }
            throw x4f.b();
        } catch (x4f e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static f3f b(Object obj, Object obj2) {
        f3f f3fVar = (f3f) ((ite) obj);
        b3f b3fVar = (b3f) f3fVar.d(5);
        b3fVar.a(f3fVar);
        ite iteVar = (ite) obj2;
        if (b3fVar.a.getClass().isInstance(iteVar)) {
            b3fVar.a((f3f) iteVar);
            return b3fVar.e();
        }
        hi6.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
