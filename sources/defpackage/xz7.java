package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
public final class xz7 extends o56 implements tv4 {
    public final byte b;
    public final e08 c;

    public xz7(e08 e08Var, byte b) {
        super(1);
        this.b = b;
        this.c = e08Var;
    }

    @Override
    public final Object invoke(Object obj) {
        Object obj2;
        byte b = this.b;
        ojc ojcVar = ojc.a;
        e08 e08Var = this.c;
        Object obj3 = null;
        switch (b) {
            case 0:
                ((qe0) obj).getClass();
                kt ktVar = e08Var.b;
                ListIterator listIterator = ktVar.listIterator(ktVar.c);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object previous = listIterator.previous();
                        if (((au4) previous).a) {
                            obj3 = previous;
                        }
                    }
                }
                au4 au4Var = (au4) obj3;
                e08Var.c = au4Var;
                if (au4Var != null) {
                    iu4 iu4Var = au4Var.d;
                    if (iu4.K(3)) {
                        Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + iu4Var);
                    }
                    iu4Var.x();
                    iu4Var.y(new hu4(iu4Var), false);
                }
                return ojcVar;
            default:
                qe0 qe0Var = (qe0) obj;
                qe0Var.getClass();
                au4 au4Var2 = e08Var.c;
                if (au4Var2 == null) {
                    kt ktVar2 = e08Var.b;
                    ListIterator listIterator2 = ktVar2.listIterator(ktVar2.c);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj2 = listIterator2.previous();
                            if (((au4) obj2).a) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    au4Var2 = (au4) obj2;
                }
                if (au4Var2 != null) {
                    iu4 iu4Var2 = au4Var2.d;
                    if (iu4.K(2)) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + iu4Var2);
                    }
                    if (iu4Var2.h != null) {
                        Iterator it = iu4Var2.f(0, 1, new ArrayList(Collections.singletonList(iu4Var2.h))).iterator();
                        while (it.hasNext()) {
                            of3 of3Var = (of3) it.next();
                            of3Var.getClass();
                            if (iu4.K(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + qe0Var.c);
                            }
                            ArrayList arrayList = of3Var.c;
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj4 = arrayList.get(i);
                                i++;
                                ((gya) obj4).getClass();
                                ko2.d(null, arrayList2);
                            }
                            List k = eo2.k(eo2.m(arrayList2));
                            int size2 = k.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((fya) k.get(i2)).b(qe0Var, of3Var.a);
                            }
                        }
                        Iterator it2 = iu4Var2.n.iterator();
                        if (it2.hasNext()) {
                            throw e37.l(it2);
                        }
                    }
                }
                return ojcVar;
        }
    }
}
