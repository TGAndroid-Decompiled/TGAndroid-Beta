package defpackage;

import java.io.FileOutputStream;
public final class yg4 extends ez2 {
    public FileOutputStream a;
    public FileOutputStream b;
    public Object c;
    public final zg4 d;
    public int e;

    public yg4(zg4 zg4Var, ez2 ez2Var) {
        super(ez2Var);
        this.d = zg4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(null, this);
    }
}
