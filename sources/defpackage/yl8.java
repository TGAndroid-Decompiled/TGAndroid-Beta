package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
public final class yl8 extends oib implements ft4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final ft4 d;

    public yl8(ft4 ft4Var, ix2 ix2Var, byte b) {
        super(2, ix2Var);
        this.a = b;
        this.d = ft4Var;
    }

    @Override
    public final ix2 create(Object obj, ix2 ix2Var) {
        byte b = this.a;
        ft4 ft4Var = this.d;
        switch (b) {
            case 0:
                yl8 yl8Var = new yl8(ft4Var, ix2Var, (byte) 0);
                yl8Var.c = obj;
                return yl8Var;
            default:
                yl8 yl8Var2 = new yl8(ft4Var, ix2Var, (byte) 1);
                yl8Var2.c = obj;
                return yl8Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        bl7 bl7Var = (bl7) obj;
        ix2 ix2Var = (ix2) obj2;
        switch (b) {
            case 0:
                return ((yl8) create(bl7Var, ix2Var)).invokeSuspend(xbcVar);
            default:
                return ((yl8) create(bl7Var, ix2Var)).invokeSuspend(xbcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        ft4 ft4Var = this.d;
        ey2 ey2Var = ey2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        k0f.b(obj);
                    } else {
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    k0f.b(obj);
                    this.b = true;
                    obj = ft4Var.invoke((bl7) this.c, this);
                    if (obj == ey2Var) {
                        return ey2Var;
                    }
                }
                bl7 bl7Var = (bl7) obj;
                bl7Var.getClass();
                ((AtomicBoolean) bl7Var.b.b).set(true);
                return bl7Var;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        bl7 bl7Var2 = (bl7) this.c;
                        k0f.b(obj);
                        return bl7Var2;
                    }
                    wtb.i("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                k0f.b(obj);
                bl7 bl7Var3 = new bl7(new LinkedHashMap(((bl7) this.c).a()), false);
                this.c = bl7Var3;
                this.b = true;
                if (ft4Var.invoke(bl7Var3, this) == ey2Var) {
                    return ey2Var;
                }
                return bl7Var3;
        }
    }
}
