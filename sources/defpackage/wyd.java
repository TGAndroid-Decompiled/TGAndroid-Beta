package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
public abstract class wyd {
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
                throw n0e.a();
            }
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } catch (n0e e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static nyd a(Object obj, Object obj2) {
        nyd nydVar = (nyd) ((apd) obj);
        lyd lydVar = (lyd) nydVar.a(5);
        lydVar.a(nydVar);
        apd apdVar = (apd) obj2;
        if (lydVar.a.getClass().isInstance(apdVar)) {
            lydVar.a((nyd) apdVar);
            return lydVar.c();
        }
        gi6.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
