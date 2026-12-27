package defpackage;

import java.io.FileInputStream;
public final class wk4 extends q13 {
    public Object a;
    public FileInputStream b;
    public Object c;
    public final xk4 d;
    public int e;

    public wk4(xk4 xk4Var, q13 q13Var) {
        super(q13Var);
        this.d = xk4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return xk4.a(this.d, this);
    }
}
