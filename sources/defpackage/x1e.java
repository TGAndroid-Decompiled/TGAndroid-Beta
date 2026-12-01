package defpackage;

import java.io.IOException;
public abstract class x1e {
    protected int zza;

    public final byte[] a() {
        try {
            ice iceVar = (ice) this;
            int e = iceVar.e();
            byte[] bArr = new byte[e];
            i6e i6eVar = new i6e(e, bArr);
            gle a = oke.c.a(iceVar.getClass());
            xb9 xb9Var = i6eVar.a;
            if (xb9Var == null) {
                xb9Var = new xb9(i6eVar);
            }
            a.c(iceVar, xb9Var);
            if (e - i6eVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            hic.g(rw6.o("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(gle gleVar);
}
