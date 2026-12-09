package defpackage;

import java.io.FileOutputStream;
public final class zg4 extends hz2 {
    public FileOutputStream a;
    public FileOutputStream b;
    public Object c;
    public final ah4 d;
    public int e;

    public zg4(ah4 ah4Var, hz2 hz2Var) {
        super(hz2Var);
        this.d = ah4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(null, this);
    }
}
