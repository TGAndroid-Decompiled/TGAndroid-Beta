package defpackage;
public final class zi9 implements Runnable {
    public final byte a;
    public final ek9 b;
    public final fhc[] c;
    public final ny5 d;

    public zi9(ek9 ek9Var, fhc[] fhcVarArr, ny5 ny5Var, byte b) {
        this.a = b;
        this.b = ek9Var;
        this.c = fhcVarArr;
        this.d = ny5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ny5 ny5Var = this.d;
        fhc[] fhcVarArr = this.c;
        ek9 ek9Var = this.b;
        switch (b) {
            case 0:
                vj9 vj9Var = ek9Var.e;
                if (!vj9Var.l.isEmpty()) {
                    vj9Var.l.clear();
                    vj9Var.p();
                    fhc fhcVar = fhcVarArr[0];
                    if (fhcVar != null) {
                        fhcVar.g3.O(true);
                    }
                    ny5Var.F0 = true;
                    return;
                }
                return;
            case 1:
                vj9 vj9Var2 = ek9Var.e;
                if (!vj9Var2.k.isEmpty()) {
                    vj9Var2.k.clear();
                    vj9Var2.p();
                    fhc fhcVar2 = fhcVarArr[0];
                    if (fhcVar2 != null) {
                        fhcVar2.g3.O(true);
                    }
                    ny5Var.F0 = true;
                    return;
                }
                return;
            default:
                vj9 vj9Var3 = ek9Var.e;
                if (!vj9Var3.m.isEmpty()) {
                    vj9Var3.m.clear();
                    vj9Var3.p();
                    fhc fhcVar3 = fhcVarArr[0];
                    if (fhcVar3 != null) {
                        fhcVar3.g3.O(true);
                    }
                    ny5Var.F0 = true;
                    return;
                }
                return;
        }
    }
}
