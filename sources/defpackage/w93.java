package defpackage;

import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class w93 extends ulb implements bv4 {
    public final byte a;
    public Object b;
    public final Object c;

    public w93(Object obj, xy2 xy2Var, byte b) {
        super(2, xy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final xy2 create(Object obj, xy2 xy2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                w93 w93Var = new w93((a6b) obj2, xy2Var, (byte) 0);
                w93Var.b = obj;
                return w93Var;
            case 1:
                w93 w93Var2 = new w93((xr2) obj2, xy2Var, (byte) 1);
                w93Var2.b = obj;
                return w93Var2;
            case 2:
                w93 w93Var3 = new w93((nu4) obj2, xy2Var, (byte) 2);
                w93Var3.b = obj;
                return w93Var3;
            default:
                w93 w93Var4 = new w93((Set) obj2, xy2Var, (byte) 3);
                w93Var4.b = obj;
                return w93Var4;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        switch (b) {
            case 0:
                return ((w93) create((a6b) obj, (xy2) obj2)).invokeSuspend(gfcVar);
            case 1:
                ((w93) create((sz2) obj, (xy2) obj2)).invokeSuspend(gfcVar);
                return gfcVar;
            case 2:
                ((w93) create((tn7) obj, (xy2) obj2)).invokeSuspend(gfcVar);
                return gfcVar;
            default:
                return ((w93) create((tn7) obj, (xy2) obj2)).invokeSuspend(gfcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                j4f.b(obj);
                a6b a6bVar = (a6b) this.b;
                if ((a6bVar instanceof k83) && a6bVar.a <= ((a6b) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                j4f.b(obj);
                kz2 c = ((sz2) this.b).c();
                xr2 xr2Var = (xr2) obj2;
                try {
                    cxb cxbVar = new cxb();
                    cxbVar.f = cxe.c(cxe.b(c), true, cxbVar);
                    while (true) {
                        Unsafe unsafe = rx.a;
                        long j = cxb.h;
                        int intVolatile = unsafe.getIntVolatile(cxbVar, j);
                        if (intVolatile != 0) {
                            if (intVolatile != 2 && intVolatile != 3) {
                                cxb.n(intVolatile);
                                throw null;
                            }
                        } else if (unsafe.compareAndSwapInt(cxbVar, j, intVolatile, 0)) {
                        }
                    }
                    xr2Var.invoke();
                    cxbVar.m();
                    return gfcVar;
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                j4f.b(obj);
                ((nu4) obj2).invoke((tn7) this.b);
                return gfcVar;
            default:
                j4f.b(obj);
                Set<fp8> keySet = ((tn7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(mn2.c(keySet, 10));
                for (fp8 fp8Var : keySet) {
                    arrayList.add(fp8Var.a);
                }
                Set<String> set = (Set) obj2;
                if (set != fpa.a) {
                    if (!set.isEmpty()) {
                        for (String str : set) {
                            if (!arrayList.contains(str)) {
                                z = true;
                            }
                        }
                    }
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
