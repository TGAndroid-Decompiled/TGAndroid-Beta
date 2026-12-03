package defpackage;

import java.io.FileOutputStream;
public final class xm7 extends yy2 {
    public FileOutputStream a;
    public long b;
    public Object c;
    public final khe d;
    public int e;

    public xm7(khe kheVar, xy2 xy2Var) {
        super(xy2Var);
        this.d = kheVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.i(null, this);
    }
}
