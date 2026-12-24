package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
public final class x09 extends i0c implements q15 {
    public final byte a;
    public boolean b;
    public Object c;
    public final q15 d;

    public x09(q15 q15Var, x13 x13Var, byte b) {
        super(2, x13Var);
        this.a = b;
        this.d = q15Var;
    }

    @Override
    public final x13 create(Object obj, x13 x13Var) {
        byte b = this.a;
        q15 q15Var = this.d;
        switch (b) {
            case 0:
                x09 x09Var = new x09(q15Var, x13Var, (byte) 0);
                x09Var.c = obj;
                return x09Var;
            default:
                x09 x09Var2 = new x09(q15Var, x13Var, (byte) 1);
                x09Var2.c = obj;
                return x09Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        qx7 qx7Var = (qx7) obj;
        x13 x13Var = (x13) obj2;
        switch (b) {
            case 0:
                return ((x09) create(qx7Var, x13Var)).invokeSuspend(nucVar);
            default:
                return ((x09) create(qx7Var, x13Var)).invokeSuspend(nucVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        q15 q15Var = this.d;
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
                    obj = q15Var.invoke((qx7) this.c, this);
                    if (obj == t23Var) {
                        return t23Var;
                    }
                }
                qx7 qx7Var = (qx7) obj;
                qx7Var.getClass();
                ((AtomicBoolean) qx7Var.b.a).set(true);
                return qx7Var;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        qx7 qx7Var2 = (qx7) this.c;
                        jmf.b(obj);
                        return qx7Var2;
                    }
                    w5c.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jmf.b(obj);
                qx7 qx7Var3 = new qx7(new LinkedHashMap(((qx7) this.c).a()), false);
                this.c = qx7Var3;
                this.b = true;
                if (q15Var.invoke(qx7Var3, this) == t23Var) {
                    return t23Var;
                }
                return qx7Var3;
        }
    }
}
