package defpackage;
public final class xxb extends zxb {
    public final zxb c;
    public final zxb d;
    public final double[] e;
    public final zxb[] f;

    public xxb(zxb zxbVar, zxb zxbVar2, double[] dArr, zxb[] zxbVarArr) {
        this.c = zxbVar;
        this.d = zxbVar2;
        this.e = dArr;
        this.f = zxbVarArr;
    }

    @Override
    public final Object c(m65 m65Var) {
        float f = zxb.f(this.c.c(m65Var), 0.0f);
        zxb zxbVar = this.d;
        int i = 0;
        while (true) {
            double[] dArr = this.e;
            if (i >= dArr.length || f < dArr[i]) {
                break;
            }
            zxbVar = this.f[i];
            i++;
        }
        return zxbVar.c(m65Var);
    }
}
