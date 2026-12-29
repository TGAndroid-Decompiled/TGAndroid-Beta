package defpackage;
public abstract class x4i {
    public static final Object a(i4a i4aVar, i4a i4aVar2, lx4 lx4Var) {
        Object vr2Var;
        Object C;
        try {
            k6f.a(2, lx4Var);
            vr2Var = lx4Var.invoke(i4aVar2, i4aVar);
        } catch (Throwable th) {
            vr2Var = new vr2(th, false);
        }
        sz2 sz2Var = sz2.a;
        if (vr2Var != sz2Var && (C = i4aVar.C(vr2Var)) != ogg.b) {
            if (!(C instanceof vr2)) {
                return ogg.a(C);
            }
            throw ((vr2) C).a;
        }
        return sz2Var;
    }
}
