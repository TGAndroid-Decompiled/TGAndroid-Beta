package defpackage;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
public final class xsf implements trf {
    public final kf6 a;
    public final orf b;

    public xsf(Context context, orf orfVar) {
        this.b = orfVar;
        r81 r81Var = r81.e;
        fpc.b(context);
        dpc c = fpc.a().c(r81Var);
        if (r81.d.contains(new pa4("json"))) {
            new kf6(new opf(c, (byte) 2));
        }
        this.a = new kf6(new opf(c, (byte) 3));
    }

    @Override
    public final void a(t7b t7bVar) {
        kzd kzdVar;
        k68 k68Var;
        orf orfVar = this.b;
        orfVar.getClass();
        epc epcVar = (epc) this.a.get();
        orfVar.getClass();
        h5g h5gVar = h5g.n;
        x3e x3eVar = (x3e) t7bVar.b;
        ((ujf) t7bVar.c).h = false;
        ujf ujfVar = (ujf) t7bVar.c;
        ujfVar.f = Boolean.FALSE;
        x3eVar.b = new tnf(ujfVar);
        try {
            ntf.N1();
            kdf kdfVar = new kdf(x3eVar);
            t7b t7bVar2 = new t7b((byte) 16);
            h5gVar.a(t7bVar2);
            HashMap hashMap = new HashMap((HashMap) t7bVar2.b);
            HashMap hashMap2 = new HashMap((HashMap) t7bVar2.c);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                kzdVar = new kzd(byteArrayOutputStream, hashMap, hashMap2);
                k68Var = (k68) hashMap.get(kdf.class);
            } catch (IOException unused) {
            }
            if (k68Var != null) {
                k68Var.a(kdfVar, kzdVar);
                epcVar.a(new jc0(null, byteArrayOutputStream.toByteArray(), v29.b, null), new qac((byte) 10));
                return;
            }
            throw new RuntimeException("No encoder for ".concat(String.valueOf(kdf.class)));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
