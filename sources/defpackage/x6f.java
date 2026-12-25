package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
public abstract class x6f implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static x6f d(byte... bArr) {
        bArr.getClass();
        m7f m7fVar = new m7f(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return nvf.a(m7fVar);
        } finally {
            try {
                m7fVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final x6f b(Class cls) {
        if (cls.isInstance(this)) {
            return (x6f) cls.cast(this);
        }
        throw new Exception(jz6.o("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
