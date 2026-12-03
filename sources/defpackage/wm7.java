package defpackage;

import java.io.FileOutputStream;
public final class wm7 extends xy2 {
    public FileOutputStream a;
    public long b;
    public Object c;
    public final khe d;
    public int e;

    public wm7(khe kheVar, wy2 wy2Var) {
        super(wy2Var);
        this.d = kheVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.i(null, this);
    }
}
