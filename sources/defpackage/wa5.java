package defpackage;
public final class wa5 implements cqc {
    public final lb5 a;
    public final boolean[] b;
    public final l61 c;
    public final l61 d;
    public final pb5 e;
    public final ls7 f;
    public final boolean[] g;
    public final k0c h;

    public wa5(lb5 lb5Var, boolean[] zArr, l61 l61Var, l61 l61Var2, pb5 pb5Var, ls7 ls7Var, boolean[] zArr2, k0c k0cVar) {
        this.a = lb5Var;
        this.b = zArr;
        this.c = l61Var;
        this.d = l61Var2;
        this.e = pb5Var;
        this.f = ls7Var;
        this.g = zArr2;
        this.h = k0cVar;
    }

    @Override
    public final void a(Object obj) {
        l61 l61Var;
        Boolean bool = (Boolean) obj;
        lb5 lb5Var = this.a;
        if (!lb5Var.m && !lb5Var.n) {
            boolean booleanValue = bool.booleanValue();
            boolean[] zArr = this.b;
            if (booleanValue || zArr[0]) {
                l61 l61Var2 = this.c;
                l61Var2.setEnabled(false);
                l61 l61Var3 = this.d;
                l61Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    l61Var = l61Var3;
                } else {
                    l61Var = l61Var2;
                }
                l61Var.setLoading(true);
                this.e.e(lb5Var, bool.booleanValue(), new bb5(l61Var2, l61Var3, this.f, this.g, this.h, lb5Var, zArr));
            }
        }
    }
}
