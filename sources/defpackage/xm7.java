package defpackage;

import java.io.FileOutputStream;
public final class xm7 extends xy2 {
    public FileOutputStream a;
    public long b;
    public Object c;
    public final lhe d;
    public int e;

    public xm7(lhe lheVar, wy2 wy2Var) {
        super(wy2Var);
        this.d = lheVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.i(null, this);
    }
}
