package defpackage;
public final class zn4 extends dob implements kx4 {
    public final byte a;
    public byte b;
    public Object c;
    public final Object d;

    public zn4(Object obj, Object obj2, uy2 uy2Var, byte b) {
        super(2, uy2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final uy2 create(Object obj, uy2 uy2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new zn4((ao4) this.c, (fja) obj2, uy2Var, (byte) 0);
            case 1:
                return new zn4((mra) this.c, (uha) obj2, uy2Var, (byte) 1);
            default:
                return new zn4((fha) obj2, uy2Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        pz2 pz2Var = (pz2) obj;
        uy2 uy2Var = (uy2) obj2;
        switch (b) {
            case 0:
                return ((zn4) create(pz2Var, uy2Var)).invokeSuspend(j4fVar);
            case 1:
                return ((zn4) create(pz2Var, uy2Var)).invokeSuspend(j4fVar);
            default:
                return ((zn4) create(pz2Var, uy2Var)).invokeSuspend(j4fVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zn4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public zn4(fha fhaVar, uy2 uy2Var) {
        super(2, uy2Var);
        this.a = (byte) 2;
        this.d = fhaVar;
    }
}
