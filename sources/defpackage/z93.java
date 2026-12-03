package defpackage;

import java.io.File;
public final class z93 extends tlb implements zu4 {
    public final byte a;
    public byte b;
    public Object c;
    public Object d;
    public final Object e;

    public z93(Object obj, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.e = obj;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                z93 z93Var = new z93((na3) obj2, wy2Var, (byte) 0);
                z93Var.c = obj;
                return z93Var;
            default:
                z93 z93Var2 = new z93((File) obj2, wy2Var, (byte) 1);
                z93Var2.c = obj;
                return z93Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        switch (b) {
            case 0:
                return ((z93) create((fp4) obj, (wy2) obj2)).invokeSuspend(ffcVar);
            default:
                return ((z93) create((au8) obj, (wy2) obj2)).invokeSuspend(ffcVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z93.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
