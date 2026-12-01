package defpackage;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
public final class ybf implements taf {
    public final k56 a;
    public final paf b;

    public ybf(Context context, paf pafVar) {
        this.b = pafVar;
        c61 c61Var = c61.e;
        hac.b(context);
        fac c = hac.a().c(c61Var);
        if (c61.d.contains(new v44("json"))) {
            new k56(new o8f(c, (byte) 2));
        }
        this.a = new k56(new o8f(c, (byte) 3));
    }

    @Override
    public final void a(mob mobVar) {
        gid gidVar;
        dv7 dv7Var;
        paf pafVar = this.b;
        pafVar.getClass();
        gac gacVar = (gac) this.a.get();
        pafVar.getClass();
        ncf ncfVar = ncf.n;
        jxd jxdVar = (jxd) mobVar.b;
        ((v2f) mobVar.c).h = false;
        v2f v2fVar = (v2f) mobVar.c;
        v2fVar.f = Boolean.FALSE;
        jxdVar.b = new u6f(v2fVar);
        try {
            ncf.O3();
            lwe lweVar = new lwe(jxdVar);
            mob mobVar2 = new mob((byte) 11);
            ncfVar.j(mobVar2);
            HashMap hashMap = new HashMap((HashMap) mobVar2.b);
            HashMap hashMap2 = new HashMap((HashMap) mobVar2.c);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                gidVar = new gid(byteArrayOutputStream, hashMap, hashMap2);
                dv7Var = (dv7) hashMap.get(lwe.class);
            } catch (IOException unused) {
            }
            if (dv7Var != null) {
                dv7Var.a(lweVar, gidVar);
                gacVar.a(new z90(null, byteArrayOutputStream.toByteArray(), dr8.b, null), new nmb((byte) 21));
                return;
            }
            throw new RuntimeException("No encoder for ".concat(String.valueOf(lwe.class)));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
