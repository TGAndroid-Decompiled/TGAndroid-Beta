package defpackage;

import java.io.FileInputStream;
public final class zj4 extends w03 {
    public Object a;
    public FileInputStream b;
    public Object c;
    public final ak4 d;
    public int e;

    public zj4(ak4 ak4Var, w03 w03Var) {
        super(w03Var);
        this.d = ak4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return ak4.a(this.d, this);
    }
}
