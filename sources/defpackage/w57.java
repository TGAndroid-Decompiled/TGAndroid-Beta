package defpackage;
public final class w57 extends j2c {
    public final j2c e;
    public final pu5 f;
    public final pu5 g;

    public w57(j2c j2cVar, pu5 pu5Var, pu5 pu5Var2) {
        this.e = j2cVar;
        this.f = pu5Var;
        this.g = pu5Var2;
    }

    @Override
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        j2c j2cVar = this.e;
        if (z && (obj2 = ((ii9) this.g).n.get(obj)) != null) {
            return j2cVar.b(obj2);
        }
        return j2cVar.b(obj);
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
    public final g2c f(int i, g2c g2cVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, g2cVar, z);
        if (z) {
            Object obj = g2cVar.a;
            pu5 pu5Var = this.g;
            if (obj != null && (str2 = (String) pu5Var.get(obj)) != null) {
                g2cVar.a = str2;
            }
            Object obj2 = g2cVar.b;
            if (obj2 != null && (str = (String) pu5Var.get(obj2)) != null) {
                g2cVar.b = str;
            }
        }
        return g2cVar;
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
    public final i2c m(int i, i2c i2cVar, long j) {
        String str;
        this.e.m(i, i2cVar, j);
        Object obj = i2cVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            i2cVar.a = str;
        }
        return i2cVar;
    }

    @Override
    public final int o() {
        return this.e.o();
    }
}
