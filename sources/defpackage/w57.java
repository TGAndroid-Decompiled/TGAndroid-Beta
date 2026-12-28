package defpackage;
public final class w57 extends cne {
    public final cne e;
    public final uu5 f;
    public final uu5 g;

    public w57(cne cneVar, uu5 uu5Var, uu5 uu5Var2) {
        this.e = cneVar;
        this.f = uu5Var;
        this.g = uu5Var2;
    }

    @Override
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        cne cneVar = this.e;
        if (z && (obj2 = ((nh9) this.g).n.get(obj)) != null) {
            return cneVar.b(obj2);
        }
        return cneVar.b(obj);
    }

    @Override
    public final int c(boolean z) {
        return this.e.c(z);
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        return this.e.e(i, i2, z);
    }

    @Override
    public final zme f(int i, zme zmeVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, zmeVar, z);
        if (z) {
            Object obj = zmeVar.a;
            uu5 uu5Var = this.g;
            if (obj != null && (str2 = (String) uu5Var.get(obj)) != null) {
                zmeVar.a = str2;
            }
            Object obj2 = zmeVar.b;
            if (obj2 != null && (str = (String) uu5Var.get(obj2)) != null) {
                zmeVar.b = str;
            }
        }
        return zmeVar;
    }

    @Override
    public final int h() {
        return this.e.h();
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        return this.e.k(i, i2, z);
    }

    @Override
    public final Object l(int i) {
        Object l = this.e.l(i);
        String str = (String) this.g.get(l);
        if (str == null) {
            return l;
        }
        return str;
    }

    @Override
    public final bne m(int i, bne bneVar, long j) {
        String str;
        this.e.m(i, bneVar, j);
        Object obj = bneVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            bneVar.a = str;
        }
        return bneVar;
    }

    @Override
    public final int o() {
        return this.e.o();
    }
}
