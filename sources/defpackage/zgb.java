package defpackage;
public final class zgb extends bhb {
    public final bhb c;
    public final bhb d;
    public final double[] e;
    public final bhb[] f;

    public zgb(bhb bhbVar, bhb bhbVar2, double[] dArr, bhb[] bhbVarArr) {
        this.c = bhbVar;
        this.d = bhbVar2;
        this.e = dArr;
        this.f = bhbVarArr;
    }

    @Override
    public final Object c(wz4 wz4Var) {
        float f = bhb.f(this.c.c(wz4Var), 0.0f);
        bhb bhbVar = this.d;
        int i = 0;
        while (true) {
            double[] dArr = this.e;
            if (i >= dArr.length || f < dArr[i]) {
                break;
            }
            bhbVar = this.f[i];
            i++;
        }
        return bhbVar.c(wz4Var);
    }
}
