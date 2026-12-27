package defpackage;

import java.io.File;
public final class xc3 extends b0c implements k15 {
    public final byte a;
    public byte b;
    public Object c;
    public Object d;
    public final Object e;

    public xc3(Object obj, p13 p13Var, byte b) {
        super(2, p13Var);
        this.a = b;
        this.e = obj;
    }

    @Override
    public final p13 create(Object obj, p13 p13Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                xc3 xc3Var = new xc3((ld3) obj2, p13Var, (byte) 0);
                xc3Var.c = obj;
                return xc3Var;
            default:
                xc3 xc3Var2 = new xc3((File) obj2, p13Var, (byte) 1);
                xc3Var2.c = obj;
                return xc3Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        rde rdeVar = rde.a;
        switch (b) {
            case 0:
                return ((xc3) create((dv4) obj, (p13) obj2)).invokeSuspend(rdeVar);
            default:
                return ((xc3) create((s59) obj, (p13) obj2)).invokeSuspend(rdeVar);
        }
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
