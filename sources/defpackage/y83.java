package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class y83 extends alb implements tt4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final u93 n;
    public final rda r;

    public y83(u93 u93Var, rda rdaVar, dy2 dy2Var) {
        super(1, dy2Var);
        this.n = u93Var;
        this.r = rdaVar;
    }

    @Override
    public final dy2 create(dy2 dy2Var) {
        return new y83(this.n, this.r, dy2Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((y83) create((dy2) obj)).invokeSuspend(jec.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y83.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
