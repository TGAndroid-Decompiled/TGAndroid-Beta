package defpackage;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
public final class wkf implements sjf {
    public final m96 a;
    public final njf b;

    public wkf(Context context, njf njfVar) {
        this.b = njfVar;
        z61 z61Var = z61.e;
        iic.b(context);
        gic c = iic.a().c(z61Var);
        if (z61.d.contains(new m64("json"))) {
            new m96(new mhf(c, (byte) 2));
        }
        this.a = new m96(new mhf(c, (byte) 3));
    }

    @Override
    public final void a(zob zobVar) {
        drd drdVar;
        m08 m08Var;
        njf njfVar = this.b;
        njfVar.getClass();
        hic hicVar = (hic) this.a.get();
        njfVar.getClass();
        llf llfVar = llf.n;
        b0e b0eVar = (b0e) zobVar.b;
        ((sbf) zobVar.c).h = false;
        sbf sbfVar = (sbf) zobVar.c;
        sbfVar.f = Boolean.FALSE;
        b0eVar.b = new sff(sbfVar);
        try {
            llf.M3();
            i5f i5fVar = new i5f(b0eVar);
            t79 t79Var = new t79();
            llfVar.f(t79Var);
            HashMap hashMap = new HashMap(t79Var.a);
            HashMap hashMap2 = new HashMap(t79Var.b);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                drdVar = new drd(byteArrayOutputStream, hashMap, hashMap2);
                m08Var = (m08) hashMap.get(i5f.class);
            } catch (IOException unused) {
            }
            if (m08Var != null) {
                m08Var.a(i5fVar, drdVar);
                hicVar.a(new ya0(null, byteArrayOutputStream.toByteArray(), fx8.b, null), new xhc((byte) 1));
                return;
            }
            throw new RuntimeException("No encoder for ".concat(String.valueOf(i5f.class)));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
