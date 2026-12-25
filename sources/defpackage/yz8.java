package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
public final class yz8 extends bzb implements o15 {
    public final byte a;
    public boolean b;
    public Object c;
    public final o15 d;

    public yz8(o15 o15Var, v13 v13Var, byte b) {
        super(2, v13Var);
        this.a = b;
        this.d = o15Var;
    }

    @Override
    public final v13 create(Object obj, v13 v13Var) {
        byte b = this.a;
        o15 o15Var = this.d;
        switch (b) {
            case 0:
                yz8 yz8Var = new yz8(o15Var, v13Var, (byte) 0);
                yz8Var.c = obj;
                return yz8Var;
            default:
                yz8 yz8Var2 = new yz8(o15Var, v13Var, (byte) 1);
                yz8Var2.c = obj;
                return yz8Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        etc etcVar = etc.a;
        cx7 cx7Var = (cx7) obj;
        v13 v13Var = (v13) obj2;
        switch (b) {
            case 0:
                return ((yz8) create(cx7Var, v13Var)).invokeSuspend(etcVar);
            default:
                return ((yz8) create(cx7Var, v13Var)).invokeSuspend(etcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        o15 o15Var = this.d;
        r23 r23Var = r23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        blf.b(obj);
                    } else {
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    blf.b(obj);
                    this.b = true;
                    obj = o15Var.invoke((cx7) this.c, this);
                    if (obj == r23Var) {
                        return r23Var;
                    }
                }
                cx7 cx7Var = (cx7) obj;
                cx7Var.getClass();
                ((AtomicBoolean) cx7Var.b.a).set(true);
                return cx7Var;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        cx7 cx7Var2 = (cx7) this.c;
                        blf.b(obj);
                        return cx7Var2;
                    }
                    qac.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                blf.b(obj);
                cx7 cx7Var3 = new cx7(new LinkedHashMap(((cx7) this.c).a()), false);
                this.c = cx7Var3;
                this.b = true;
                if (o15Var.invoke(cx7Var3, this) == r23Var) {
                    return r23Var;
                }
                return cx7Var3;
        }
    }
}
