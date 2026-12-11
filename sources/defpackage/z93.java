package defpackage;

import java.io.Serializable;
import java.util.Iterator;
public final class z93 extends hob implements dv4 {
    public Object a;
    public Serializable b;
    public Object c;
    public Object d;
    public Iterator e;
    public int f;
    public byte h;
    public final va3 n;
    public final mga r;

    public z93(va3 va3Var, mga mgaVar, dz2 dz2Var) {
        super(1, dz2Var);
        this.n = va3Var;
        this.r = mgaVar;
    }

    @Override
    public final dz2 create(dz2 dz2Var) {
        return new z93(this.n, this.r, dz2Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((z93) create((dz2) obj)).invokeSuspend(mhc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z93.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
