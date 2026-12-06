package defpackage;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
public final class wef implements sdf {
    public final u66 a;
    public final ndf b;

    public wef(Context context, ndf ndfVar) {
        this.b = ndfVar;
        u61 u61Var = u61.e;
        adc.b(context);
        ycc c = adc.a().c(u61Var);
        if (u61.d.contains(new v54("json"))) {
            new u66(new mbf(c, (byte) 2));
        }
        this.a = new u66(new mbf(c, (byte) 3));
    }

    @Override
    public final void a(bec becVar) {
        dld dldVar;
        nx7 nx7Var;
        ndf ndfVar = this.b;
        ndfVar.getClass();
        zcc zccVar = (zcc) this.a.get();
        ndfVar.getClass();
        lff lffVar = lff.n;
        g0e g0eVar = (g0e) becVar.b;
        ((r5f) becVar.c).h = false;
        r5f r5fVar = (r5f) becVar.c;
        r5fVar.f = Boolean.FALSE;
        g0eVar.b = new r9f(r5fVar);
        try {
            lff.L3();
            hze hzeVar = new hze(g0eVar);
            r39 r39Var = new r39();
            lffVar.i(r39Var);
            HashMap hashMap = new HashMap(r39Var.a);
            HashMap hashMap2 = new HashMap(r39Var.b);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                dldVar = new dld(byteArrayOutputStream, hashMap, hashMap2);
                nx7Var = (nx7) hashMap.get(hze.class);
            } catch (IOException unused) {
            }
            if (nx7Var != null) {
                nx7Var.a(hzeVar, dldVar);
                zccVar.a(new sa0(null, byteArrayOutputStream.toByteArray(), mt8.b, null), new fpb((byte) 26));
                return;
            }
            throw new RuntimeException("No encoder for ".concat(String.valueOf(hze.class)));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
