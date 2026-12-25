package defpackage;

import java.io.IOException;
public abstract class zie {
    protected int zza;

    public final byte[] a() {
        try {
            jte jteVar = (jte) this;
            int e = jteVar.e();
            byte[] bArr = new byte[e];
            jne jneVar = new jne(e, bArr);
            g2f a = o1f.c.a(jteVar.getClass());
            mkd mkdVar = jneVar.a;
            if (mkdVar == null) {
                mkdVar = new mkd(jneVar);
            }
            a.a(jteVar, mkdVar);
            if (e - jneVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            qac.h(jz6.n("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(g2f g2fVar);
}
