package defpackage;
public final class z75 implements pic {
    public final n85 a;
    public final boolean[] b;
    public final a61 c;
    public final a61 d;
    public final r85 e;
    public final uo7 f;
    public final boolean[] g;
    public final rtb h;

    public z75(n85 n85Var, boolean[] zArr, a61 a61Var, a61 a61Var2, r85 r85Var, uo7 uo7Var, boolean[] zArr2, rtb rtbVar) {
        this.a = n85Var;
        this.b = zArr;
        this.c = a61Var;
        this.d = a61Var2;
        this.e = r85Var;
        this.f = uo7Var;
        this.g = zArr2;
        this.h = rtbVar;
    }

    @Override
    public final void a(Object obj) {
        a61 a61Var;
        Boolean bool = (Boolean) obj;
        n85 n85Var = this.a;
        if (!n85Var.m && !n85Var.n) {
            boolean booleanValue = bool.booleanValue();
            boolean[] zArr = this.b;
            if (booleanValue || zArr[0]) {
                a61 a61Var2 = this.c;
                a61Var2.setEnabled(false);
                a61 a61Var3 = this.d;
                a61Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    a61Var = a61Var3;
                } else {
                    a61Var = a61Var2;
                }
                a61Var.setLoading(true);
                this.e.e(n85Var, bool.booleanValue(), new d85(a61Var2, a61Var3, this.f, this.g, this.h, n85Var, zArr));
            }
        }
    }
}
