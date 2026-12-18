package defpackage;

import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class xb3 extends gyb implements l05 {
    public final byte a;
    public Object b;
    public final Object c;

    public xb3(Object obj, v03 v03Var, byte b) {
        super(2, v03Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final v03 create(Object obj, v03 v03Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                xb3 xb3Var = new xb3((aib) obj2, v03Var, (byte) 0);
                xb3Var.b = obj;
                return xb3Var;
            case 1:
                xb3 xb3Var2 = new xb3((wt2) obj2, v03Var, (byte) 1);
                xb3Var2.b = obj;
                return xb3Var2;
            case 2:
                xb3 xb3Var3 = new xb3((xz4) obj2, v03Var, (byte) 2);
                xb3Var3.b = obj;
                return xb3Var3;
            default:
                xb3 xb3Var4 = new xb3((Set) obj2, v03Var, (byte) 3);
                xb3Var4.b = obj;
                return xb3Var4;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        switch (b) {
            case 0:
                return ((xb3) create((aib) obj, (v03) obj2)).invokeSuspend(fscVar);
            case 1:
                ((xb3) create((q13) obj, (v03) obj2)).invokeSuspend(fscVar);
                return fscVar;
            case 2:
                ((xb3) create((fw7) obj, (v03) obj2)).invokeSuspend(fscVar);
                return fscVar;
            default:
                return ((xb3) create((fw7) obj, (v03) obj2)).invokeSuspend(fscVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                wjf.b(obj);
                aib aibVar = (aib) this.b;
                if ((aibVar instanceof la3) && aibVar.a <= ((aib) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                wjf.b(obj);
                i13 c = ((q13) this.b).c();
                wt2 wt2Var = (wt2) obj2;
                try {
                    w9c w9cVar = new w9c();
                    w9cVar.f = ddf.c(ddf.b(c), true, w9cVar);
                    while (true) {
                        Unsafe unsafe = ey.a;
                        long j = w9c.h;
                        int intVolatile = unsafe.getIntVolatile(w9cVar, j);
                        if (intVolatile != 0) {
                            if (intVolatile != 2 && intVolatile != 3) {
                                w9c.n(intVolatile);
                                throw null;
                            }
                        } else if (unsafe.compareAndSwapInt(w9cVar, j, intVolatile, 0)) {
                        }
                    }
                    wt2Var.invoke();
                    w9cVar.m();
                    return fscVar;
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                wjf.b(obj);
                ((xz4) obj2).invoke((fw7) this.b);
                return fscVar;
            default:
                wjf.b(obj);
                Set<nz8> keySet = ((fw7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(jp2.c(keySet, 10));
                for (nz8 nz8Var : keySet) {
                    arrayList.add(nz8Var.a);
                }
                Set<String> set = (Set) obj2;
                if (set != w0b.a) {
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
