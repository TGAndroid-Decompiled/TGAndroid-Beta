package defpackage;
public final class ygb extends bhb {
    public final bhb c;
    public final Object[][] d;
    public final bhb[] e;
    public final bhb f;

    public ygb(bhb bhbVar, Object[][] objArr, bhb[] bhbVarArr, bhb bhbVar2) {
        this.c = bhbVar;
        this.d = objArr;
        this.e = bhbVarArr;
        this.f = bhbVar2;
    }

    @Override
    public final Object c(wz4 wz4Var) {
        Object c = this.c.c(wz4Var);
        if (c != null) {
            int i = 0;
            while (true) {
                Object[][] objArr = this.d;
                if (i >= objArr.length) {
                    break;
                }
                for (Object obj : objArr[i]) {
                    if (bhb.b(c, obj)) {
                        return this.e[i].c(wz4Var);
                    }
                }
                i++;
            }
        }
        return this.f.c(wz4Var);
    }
}
