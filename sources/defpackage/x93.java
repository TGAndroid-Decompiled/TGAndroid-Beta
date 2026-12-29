package defpackage;

import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class x93 extends lqb implements lx4 {
    public final byte a;
    public Object b;
    public final Object c;

    public x93(Object obj, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                x93 x93Var = new x93((gab) obj2, wy2Var, (byte) 0);
                x93Var.b = obj;
                return x93Var;
            case 1:
                x93 x93Var2 = new x93((ds2) obj2, wy2Var, (byte) 1);
                x93Var2.b = obj;
                return x93Var2;
            case 2:
                x93 x93Var3 = new x93((xw4) obj2, wy2Var, (byte) 2);
                x93Var3.b = obj;
                return x93Var3;
            default:
                x93 x93Var4 = new x93((Set) obj2, wy2Var, (byte) 3);
                x93Var4.b = obj;
                return x93Var4;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        switch (b) {
            case 0:
                return ((x93) create((gab) obj, (wy2) obj2)).invokeSuspend(a8fVar);
            case 1:
                ((x93) create((rz2) obj, (wy2) obj2)).invokeSuspend(a8fVar);
                return a8fVar;
            case 2:
                ((x93) create((nr7) obj, (wy2) obj2)).invokeSuspend(a8fVar);
                return a8fVar;
            default:
                return ((x93) create((nr7) obj, (wy2) obj2)).invokeSuspend(a8fVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                wzh.b(obj);
                gab gabVar = (gab) this.b;
                if ((gabVar instanceof l83) && gabVar.a <= ((gab) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                wzh.b(obj);
                jz2 c = ((rz2) this.b).c();
                ds2 ds2Var = (ds2) obj2;
                try {
                    fpe fpeVar = new fpe();
                    fpeVar.f = mth.c(mth.b(c), true, fpeVar);
                    while (true) {
                        Unsafe unsafe = ny.a;
                        long j = fpe.h;
                        int intVolatile = unsafe.getIntVolatile(fpeVar, j);
                        if (intVolatile != 0) {
                            if (intVolatile != 2 && intVolatile != 3) {
                                fpe.n(intVolatile);
                                throw null;
                            }
                        } else if (unsafe.compareAndSwapInt(fpeVar, j, intVolatile, 0)) {
                        }
                    }
                    ds2Var.invoke();
                    fpeVar.m();
                    return a8fVar;
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                wzh.b(obj);
                ((xw4) obj2).invoke((nr7) this.b);
                return a8fVar;
            default:
                wzh.b(obj);
                Set<eu8> keySet = ((nr7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(pn2.c(keySet, 10));
                for (eu8 eu8Var : keySet) {
                    arrayList.add(eu8Var.a);
                }
                Set<String> set = (Set) obj2;
                if (set != xsa.a) {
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
