package defpackage;

import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class zc3 extends bzb implements o15 {
    public final byte a;
    public Object b;
    public final Object c;

    public zc3(Object obj, v13 v13Var, byte b) {
        super(2, v13Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final v13 create(Object obj, v13 v13Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                zc3 zc3Var = new zc3((zib) obj2, v13Var, (byte) 0);
                zc3Var.b = obj;
                return zc3Var;
            case 1:
                zc3 zc3Var2 = new zc3((xu2) obj2, v13Var, (byte) 1);
                zc3Var2.b = obj;
                return zc3Var2;
            case 2:
                zc3 zc3Var3 = new zc3((a15) obj2, v13Var, (byte) 2);
                zc3Var3.b = obj;
                return zc3Var3;
            default:
                zc3 zc3Var4 = new zc3((Set) obj2, v13Var, (byte) 3);
                zc3Var4.b = obj;
                return zc3Var4;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        etc etcVar = etc.a;
        switch (b) {
            case 0:
                return ((zc3) create((zib) obj, (v13) obj2)).invokeSuspend(etcVar);
            case 1:
                ((zc3) create((q23) obj, (v13) obj2)).invokeSuspend(etcVar);
                return etcVar;
            case 2:
                ((zc3) create((cx7) obj, (v13) obj2)).invokeSuspend(etcVar);
                return etcVar;
            default:
                return ((zc3) create((cx7) obj, (v13) obj2)).invokeSuspend(etcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        etc etcVar = etc.a;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                blf.b(obj);
                zib zibVar = (zib) this.b;
                if ((zibVar instanceof nb3) && zibVar.a <= ((zib) obj2).a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                blf.b(obj);
                i23 c = ((q23) this.b).c();
                xu2 xu2Var = (xu2) obj2;
                try {
                    pac pacVar = new pac();
                    pacVar.f = ief.c(ief.b(c), true, pacVar);
                    while (true) {
                        Unsafe unsafe = ez.a;
                        long j = pac.h;
                        int intVolatile = unsafe.getIntVolatile(pacVar, j);
                        if (intVolatile != 0) {
                            if (intVolatile != 2 && intVolatile != 3) {
                                pac.n(intVolatile);
                                throw null;
                            }
                        } else if (unsafe.compareAndSwapInt(pacVar, j, intVolatile, 0)) {
                        }
                    }
                    xu2Var.invoke();
                    pacVar.m();
                    return etcVar;
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 2:
                blf.b(obj);
                ((a15) obj2).invoke((cx7) this.b);
                return etcVar;
            default:
                blf.b(obj);
                Set<b09> keySet = ((cx7) this.b).a().keySet();
                ArrayList arrayList = new ArrayList(jq2.c(keySet, 10));
                for (b09 b09Var : keySet) {
                    arrayList.add(b09Var.a);
                }
                Set<String> set = (Set) obj2;
                if (set != k1b.a) {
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
