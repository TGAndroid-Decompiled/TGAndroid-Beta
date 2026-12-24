package defpackage;
public final class zxb extends gyb {
    public final String c;
    public final gyb[] d;

    public zxb(String str, gyb[] gybVarArr) {
        this.c = str;
        this.d = gybVarArr;
    }

    @Override
    public final java.lang.Object c(defpackage.s65 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zxb.c(s65):java.lang.Object");
    }

    public final Object i(s65 s65Var, int i) {
        gyb[] gybVarArr = this.d;
        if (i < gybVarArr.length) {
            return gybVarArr[i].c(s65Var);
        }
        return null;
    }
}
