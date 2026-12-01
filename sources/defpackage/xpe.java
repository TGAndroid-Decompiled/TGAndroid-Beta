package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
public abstract class xpe implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static xpe d(byte... bArr) {
        bArr.getClass();
        mqe mqeVar = new mqe(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return ucf.a(mqeVar);
        } finally {
            try {
                mqeVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final xpe b(Class cls) {
        if (cls.isInstance(this)) {
            return (xpe) cls.cast(this);
        }
        throw new Exception(nf4.r("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
