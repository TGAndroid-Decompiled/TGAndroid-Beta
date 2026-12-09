package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
public final class xr8 extends lob implements tv4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final tv4 d;

    public xr8(tv4 tv4Var, gz2 gz2Var, byte b) {
        super(2, gz2Var);
        this.a = b;
        this.d = tv4Var;
    }

    @Override
    public final gz2 create(Object obj, gz2 gz2Var) {
        byte b = this.a;
        tv4 tv4Var = this.d;
        switch (b) {
            case 0:
                xr8 xr8Var = new xr8(tv4Var, gz2Var, (byte) 0);
                xr8Var.c = obj;
                return xr8Var;
            default:
                xr8 xr8Var2 = new xr8(tv4Var, gz2Var, (byte) 1);
                xr8Var2.c = obj;
                return xr8Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        whc whcVar = whc.a;
        rp7 rp7Var = (rp7) obj;
        gz2 gz2Var = (gz2) obj2;
        switch (b) {
            case 0:
                return ((xr8) create(rp7Var, gz2Var)).invokeSuspend(whcVar);
            default:
                return ((xr8) create(rp7Var, gz2Var)).invokeSuspend(whcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        tv4 tv4Var = this.d;
        c03 c03Var = c03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        f7f.b(obj);
                    } else {
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    f7f.b(obj);
                    this.b = true;
                    obj = tv4Var.invoke((rp7) this.c, this);
                    if (obj == c03Var) {
                        return c03Var;
                    }
                }
                rp7 rp7Var = (rp7) obj;
                rp7Var.getClass();
                ((AtomicBoolean) rp7Var.b.a).set(true);
                return rp7Var;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        rp7 rp7Var2 = (rp7) this.c;
                        f7f.b(obj);
                        return rp7Var2;
                    }
                    bqb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f7f.b(obj);
                rp7 rp7Var3 = new rp7(new LinkedHashMap(((rp7) this.c).a()), false);
                this.c = rp7Var3;
                this.b = true;
                if (tv4Var.invoke(rp7Var3, this) == c03Var) {
                    return c03Var;
                }
                return rp7Var3;
        }
    }
}
