package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class xc3 extends i0c implements c15 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final td3 n;
    public final qra r;

    public xc3(td3 td3Var, qra qraVar, x13 x13Var) {
        super(1, x13Var);
        this.n = td3Var;
        this.r = qraVar;
    }

    @Override
    public final x13 create(x13 x13Var) {
        return new xc3(this.n, this.r, x13Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((xc3) create((x13) obj)).invokeSuspend(nuc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
