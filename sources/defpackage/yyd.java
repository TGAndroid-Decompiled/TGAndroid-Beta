package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class yyd {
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
                if ((0 - 0) + length <= Integer.MAX_VALUE) {
                    return;
                }
                throw p0e.a();
            }
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } catch (p0e e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static pyd a(Object obj, Object obj2) {
        pyd pydVar = (pyd) ((cpd) obj);
        nyd nydVar = (nyd) pydVar.a(5);
        nydVar.a(pydVar);
        cpd cpdVar = (cpd) obj2;
        if (nydVar.a.getClass().isInstance(cpdVar)) {
            nydVar.a((pyd) cpdVar);
            return nydVar.c();
        }
        hi6.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
