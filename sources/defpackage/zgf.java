package defpackage;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
public final class zgf implements vff {
    public final v86 a;
    public final qff b;

    public zgf(Context context, qff qffVar) {
        this.b = qffVar;
        c71 c71Var = c71.e;
        ifc.b(context);
        ffc c = ifc.a().c(c71Var);
        if (c71.d.contains(new l64("json"))) {
            new v86(new pdf(c, (byte) 2));
        }
        this.a = new v86(new pdf(c, (byte) 3));
    }

    @Override
    public final void a(bza bzaVar) {
        ind indVar;
        cz7 cz7Var;
        qff qffVar = this.b;
        qffVar.getClass();
        hfc hfcVar = (hfc) this.a.get();
        qffVar.getClass();
        ohf ohfVar = ohf.n;
        pxd pxdVar = (pxd) bzaVar.b;
        ((v7f) bzaVar.c).h = false;
        v7f v7fVar = (v7f) bzaVar.c;
        v7fVar.f = Boolean.FALSE;
        pxdVar.b = new vbf(v7fVar);
        try {
            ohf.M3();
            l1f l1fVar = new l1f(pxdVar);
            bza bzaVar2 = new bza((byte) 15);
            ohfVar.f(bzaVar2);
            HashMap hashMap = new HashMap((HashMap) bzaVar2.b);
            HashMap hashMap2 = new HashMap((HashMap) bzaVar2.c);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                indVar = new ind(byteArrayOutputStream, hashMap, hashMap2);
                cz7Var = (cz7) hashMap.get(l1f.class);
            } catch (IOException unused) {
            }
            if (cz7Var != null) {
                cz7Var.a(l1fVar, indVar);
                hfcVar.a(new ya0(null, byteArrayOutputStream.toByteArray(), jv8.b, null), new gfc((byte) 0));
                return;
            }
            throw new RuntimeException("No encoder for ".concat(String.valueOf(l1f.class)));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
