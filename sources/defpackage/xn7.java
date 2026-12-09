package defpackage;

import j$.util.Objects;
public final class xn7 {
    public final bac a;
    public final kac b;
    public final jac c;
    public final sec d;
    public final boolean e;
    public final boolean f;
    public int g;
    public ur4 h;

    public xn7(bac bacVar, kac kacVar, jac jacVar) {
        boolean z;
        sec secVar;
        this.a = bacVar;
        this.b = kacVar;
        this.c = jacVar;
        int i = bacVar.b;
        ur4 ur4Var = bacVar.g;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.f = Objects.equals(ur4Var.t, "application/x-itut-t35");
        if ("audio/true-hd".equals(ur4Var.t)) {
            secVar = new sec();
        } else {
            secVar = null;
        }
        this.d = secVar;
    }
}
