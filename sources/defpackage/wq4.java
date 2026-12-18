package defpackage;
public final class wq4 extends gyb implements l05 {
    public final byte a;
    public byte b;
    public Object c;
    public final Object d;

    public wq4(Object obj, Object obj2, v03 v03Var, byte b) {
        super(2, v03Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final v03 create(Object obj, v03 v03Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new wq4((xq4) this.c, (esa) obj2, v03Var, (byte) 0);
            case 1:
                return new wq4((e1b) this.c, (tqa) obj2, v03Var, (byte) 1);
            default:
                return new wq4((zjd) obj2, v03Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        q13 q13Var = (q13) obj;
        v03 v03Var = (v03) obj2;
        switch (b) {
            case 0:
                return ((wq4) create(q13Var, v03Var)).invokeSuspend(fscVar);
            case 1:
                return ((wq4) create(q13Var, v03Var)).invokeSuspend(fscVar);
            default:
                return ((wq4) create(q13Var, v03Var)).invokeSuspend(fscVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wq4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public wq4(zjd zjdVar, v03 v03Var) {
        super(2, v03Var);
        this.a = (byte) 2;
        this.d = zjdVar;
    }
}
