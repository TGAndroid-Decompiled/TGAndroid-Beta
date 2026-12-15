package defpackage;

import android.content.Context;
public final class zdf implements vcf {
    public final v86 a;
    public final nbf b;

    public zdf(Context context, nbf nbfVar) {
        this.b = nbfVar;
        c71 c71Var = c71.e;
        ifc.b(context);
        ffc c = ifc.a().c(c71Var);
        if (c71.d.contains(new l64("json"))) {
            new v86(new pdf(c, (byte) 0));
        }
        this.a = new v86(new pdf(c, (byte) 1));
    }

    @Override
    public final void a(oy oyVar) {
        ya0 ya0Var;
        this.b.getClass();
        hfc hfcVar = (hfc) this.a.get();
        if (oyVar.b) {
            ya0Var = ya0.a(oyVar.k());
        } else {
            ya0Var = new ya0(null, oyVar.k(), jv8.b, null);
        }
        hfcVar.a(ya0Var, new gfc((byte) 0));
    }
}
