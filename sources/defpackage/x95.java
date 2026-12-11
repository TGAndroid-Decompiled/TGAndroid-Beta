package defpackage;
public final class x95 implements xkc {
    public final byte a = 1;
    public final l61 b;
    public final l61 c;
    public final hq7 d;
    public final ewb e;
    public final ha5 f;
    public final Object g;
    public final Object h;

    public x95(l61 l61Var, l61 l61Var2, la5 la5Var, ha5 ha5Var, hq7 hq7Var, ewb ewbVar, qi4 qi4Var) {
        this.b = l61Var;
        this.c = l61Var2;
        this.g = la5Var;
        this.f = ha5Var;
        this.d = hq7Var;
        this.e = ewbVar;
        this.h = qi4Var;
    }

    @Override
    public final void a(Object obj) {
        l61 l61Var;
        boolean z;
        byte b = this.a;
        boolean z2 = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                la5 la5Var = (la5) obj3;
                qi4 qi4Var = (qi4) obj2;
                Boolean bool = (Boolean) obj;
                l61 l61Var2 = this.b;
                l61Var2.setEnabled(false);
                l61 l61Var3 = this.c;
                l61Var3.setEnabled(false);
                if (bool.booleanValue()) {
                    l61Var = l61Var3;
                } else {
                    l61Var = l61Var2;
                }
                l61Var.setLoading(true);
                boolean booleanValue = bool.booleanValue();
                hq7 hq7Var = this.d;
                ewb ewbVar = this.e;
                ha5 ha5Var = this.f;
                la5Var.e(ha5Var, booleanValue, new z95(l61Var2, l61Var3, hq7Var, ewbVar, qi4Var, ha5Var));
                return;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                l61 l61Var4 = this.b;
                l61Var4.setLoading(false);
                l61 l61Var5 = this.c;
                l61Var5.setLoading(false);
                hq7 hq7Var2 = this.d;
                if (str == null) {
                    hq7Var2.dismiss();
                    return;
                } else if (zArr[0]) {
                    m41.c0(str);
                    return;
                } else {
                    m41.d0(str, hq7Var2.E, this.e);
                    ha5 ha5Var2 = this.f;
                    if (!ha5Var2.n && zArr2[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    l61Var4.setEnabled(z);
                    if (!ha5Var2.n && !ha5Var2.o) {
                        z2 = true;
                    }
                    l61Var5.setEnabled(z2);
                    return;
                }
        }
    }

    public x95(l61 l61Var, l61 l61Var2, hq7 hq7Var, boolean[] zArr, ewb ewbVar, ha5 ha5Var, boolean[] zArr2) {
        this.b = l61Var;
        this.c = l61Var2;
        this.d = hq7Var;
        this.g = zArr;
        this.e = ewbVar;
        this.f = ha5Var;
        this.h = zArr2;
    }
}
