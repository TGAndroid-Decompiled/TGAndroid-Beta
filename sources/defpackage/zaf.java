package defpackage;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
public final class zaf implements u9f {
    public final n46 a;
    public final q9f b;

    public zaf(Context context, q9f q9fVar) {
        this.b = q9fVar;
        r51 r51Var = r51.e;
        f9c.b(context);
        d9c c = f9c.a().c(r51Var);
        if (r51.d.contains(new z34("json"))) {
            new n46(new p7f(c, (byte) 2));
        }
        this.a = new n46(new p7f(c, (byte) 3));
    }

    @Override
    public final void a(ylc ylcVar) {
        ghd ghdVar;
        cu7 cu7Var;
        q9f q9fVar = this.b;
        q9fVar.getClass();
        e9c e9cVar = (e9c) this.a.get();
        q9fVar.getClass();
        obf obfVar = obf.n;
        jwd jwdVar = (jwd) ylcVar.b;
        ((w1f) ylcVar.c).h = false;
        w1f w1fVar = (w1f) ylcVar.c;
        w1fVar.f = Boolean.FALSE;
        jwdVar.b = new v5f(w1fVar);
        try {
            obf.O3();
            mve mveVar = new mve(jwdVar);
            ylc ylcVar2 = new ylc((byte) 9);
            obfVar.j(ylcVar2);
            HashMap hashMap = new HashMap((HashMap) ylcVar2.b);
            HashMap hashMap2 = new HashMap((HashMap) ylcVar2.c);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                ghdVar = new ghd(byteArrayOutputStream, hashMap, hashMap2);
                cu7Var = (cu7) hashMap.get(mve.class);
            } catch (IOException unused) {
            }
            if (cu7Var != null) {
                cu7Var.a(mveVar, ghdVar);
                e9cVar.a(new p90(null, byteArrayOutputStream.toByteArray(), cq8.b, null), new llb((byte) 21));
                return;
            }
            throw new RuntimeException("No encoder for ".concat(String.valueOf(mve.class)));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
