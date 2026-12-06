package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class w93 extends pnb implements av4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final sa3 n;
    public final zfa r;

    public w93(sa3 sa3Var, zfa zfaVar, bz2 bz2Var) {
        super(1, bz2Var);
        this.n = sa3Var;
        this.r = zfaVar;
    }

    @Override
    public final bz2 create(bz2 bz2Var) {
        return new w93(this.n, this.r, bz2Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((w93) create((bz2) obj)).invokeSuspend(chc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w93.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
