package defpackage;

import java.util.HashMap;
public final class zcc {
    public final wb0 a;
    public final String b;
    public final v54 c;
    public final qac d;
    public final adc e;

    public zcc(wb0 wb0Var, String str, v54 v54Var, qac qacVar, adc adcVar) {
        this.a = wb0Var;
        this.b = str;
        this.c = v54Var;
        this.d = qacVar;
        this.e = adcVar;
    }

    public final void a(sa0 sa0Var, bdc bdcVar) {
        qac qacVar = this.d;
        if (qacVar != null) {
            adc adcVar = this.e;
            we3 we3Var = adcVar.c;
            wb0 b = this.a.b(sa0Var.c);
            ?? obj = new Object();
            obj.h = new HashMap();
            obj.f = Long.valueOf(adcVar.a.d());
            obj.g = Long.valueOf(adcVar.b.d());
            obj.a = this.b;
            obj.e = new r54(this.c, (byte[]) qacVar.apply(sa0Var.b));
            obj.c = sa0Var.a;
            mb0 mb0Var = sa0Var.d;
            if (mb0Var != null) {
                obj.d = mb0Var.a;
            }
            we3Var.b.execute(new jp1(we3Var, b, bdcVar, obj.b(), (byte) 12));
            return;
        }
        i8d.i("Null transformer");
    }
}
