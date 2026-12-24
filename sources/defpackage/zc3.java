package defpackage;
public final class zc3 extends i0c implements q15 {
    public final byte a;
    public boolean b;
    public final Object c;

    public zc3(Object obj, x13 x13Var, byte b) {
        super(2, x13Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final x13 create(Object obj, x13 x13Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new zc3((td3) obj2, x13Var, (byte) 0);
            default:
                return new zc3((d86) obj2, x13Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        switch (b) {
            case 0:
                return ((zc3) create((jv4) obj, (x13) obj2)).invokeSuspend(nucVar);
            default:
                return ((zc3) create((s23) obj, (x13) obj2)).invokeSuspend(nucVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        t23 t23Var = t23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        jmf.b(obj);
                    } else {
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    jmf.b(obj);
                    this.b = true;
                    if (((td3) obj2).e(this) == t23Var) {
                        return t23Var;
                    }
                }
                return nuc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        jmf.b(obj);
                    } else {
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    jmf.b(obj);
                    iv4 data = ((d86) obj2).c.a.getData();
                    this.b = true;
                    obj = obf.b(data, this);
                    if (obj == t23Var) {
                        return t23Var;
                    }
                }
                qx7 qx7Var = (qx7) obj;
                if (qx7Var != null) {
                    return qx7Var.a();
                }
                return z94.a;
        }
    }
}
