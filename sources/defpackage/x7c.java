package defpackage;

import java.util.HashMap;
public final class x7c {
    public final ta0 a;
    public final String b;
    public final w34 c;
    public final p5c d;
    public final y7c e;

    public x7c(ta0 ta0Var, String str, w34 w34Var, p5c p5cVar, y7c y7cVar) {
        this.a = ta0Var;
        this.b = str;
        this.c = w34Var;
        this.d = p5cVar;
        this.e = y7cVar;
    }

    public final void a(p90 p90Var, z7c z7cVar) {
        p5c p5cVar = this.d;
        if (p5cVar != null) {
            y7c y7cVar = this.e;
            ad3 ad3Var = y7cVar.c;
            ta0 b = this.a.b(p90Var.c);
            ?? obj = new Object();
            obj.h = new HashMap();
            obj.f = Long.valueOf(y7cVar.a.e());
            obj.g = Long.valueOf(y7cVar.b.e());
            obj.a = this.b;
            obj.e = new s34(this.c, (byte[]) p5cVar.apply(p90Var.b));
            obj.c = p90Var.a;
            ja0 ja0Var = p90Var.d;
            if (ja0Var != null) {
                obj.d = ja0Var.a;
            }
            ad3Var.b.execute(new co1(ad3Var, b, z7cVar, obj.b(), (byte) 12));
            return;
        }
        m6d.h("Null transformer");
    }
}
