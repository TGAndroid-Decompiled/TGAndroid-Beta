package defpackage;
public final class xa3 extends lsb implements aw4 {
    public Throwable a;
    public byte b;
    public final eb3 c;

    public xa3(eb3 eb3Var, nz2 nz2Var) {
        super(1, nz2Var);
        this.c = eb3Var;
    }

    @Override
    public final nz2 create(nz2 nz2Var) {
        return new xa3(this.c, nz2Var);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((xa3) create((nz2) obj)).invokeSuspend(emc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
