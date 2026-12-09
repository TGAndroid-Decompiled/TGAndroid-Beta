package defpackage;
public final class y95 implements glc {
    public final byte a = 0;
    public final l61 b;
    public final l61 c;
    public final uq7 d;
    public final iwb e;
    public final ia5 f;
    public final Object g;
    public final Object h;

    public y95(l61 l61Var, l61 l61Var2, ma5 ma5Var, ia5 ia5Var, uq7 uq7Var, iwb iwbVar, ii4 ii4Var) {
        this.b = l61Var;
        this.c = l61Var2;
        this.g = ma5Var;
        this.f = ia5Var;
        this.d = uq7Var;
        this.e = iwbVar;
        this.h = ii4Var;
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
                ma5 ma5Var = (ma5) obj3;
                ii4 ii4Var = (ii4) obj2;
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
                uq7 uq7Var = this.d;
                iwb iwbVar = this.e;
                ia5 ia5Var = this.f;
                ma5Var.e(ia5Var, booleanValue, new aa5(l61Var2, l61Var3, uq7Var, iwbVar, ii4Var, ia5Var));
                return;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                l61 l61Var4 = this.b;
                l61Var4.setLoading(false);
                l61 l61Var5 = this.c;
                l61Var5.setLoading(false);
                uq7 uq7Var2 = this.d;
                if (str == null) {
                    uq7Var2.dismiss();
                    return;
                } else if (zArr[0]) {
                    m41.c0(str);
                    return;
                } else {
                    m41.d0(str, uq7Var2.E, this.e);
                    ia5 ia5Var2 = this.f;
                    if (!ia5Var2.n && zArr2[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    l61Var4.setEnabled(z);
                    if (!ia5Var2.n && !ia5Var2.o) {
                        z2 = true;
                    }
                    l61Var5.setEnabled(z2);
                    return;
                }
        }
    }

    public y95(l61 l61Var, l61 l61Var2, uq7 uq7Var, boolean[] zArr, iwb iwbVar, ia5 ia5Var, boolean[] zArr2) {
        this.b = l61Var;
        this.c = l61Var2;
        this.d = uq7Var;
        this.g = zArr;
        this.e = iwbVar;
        this.f = ia5Var;
        this.h = zArr2;
    }
}
