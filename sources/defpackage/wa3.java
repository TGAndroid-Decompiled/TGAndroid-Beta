package defpackage;
public final class wa3 extends lob implements tv4 {
    public qg9 a;
    public byte b;
    public Object c;
    public final qg9 d;
    public final xa3 e;
    public final Object f;
    public final boolean h;

    public wa3(qg9 qg9Var, xa3 xa3Var, Object obj, boolean z, gz2 gz2Var) {
        super(2, gz2Var);
        this.d = qg9Var;
        this.e = xa3Var;
        this.f = obj;
        this.h = z;
    }

    @Override
    public final gz2 create(Object obj, gz2 gz2Var) {
        wa3 wa3Var = new wa3(this.d, this.e, this.f, this.h, gz2Var);
        wa3Var.c = obj;
        return wa3Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((wa3) create((ah4) obj, (gz2) obj2)).invokeSuspend(whc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
