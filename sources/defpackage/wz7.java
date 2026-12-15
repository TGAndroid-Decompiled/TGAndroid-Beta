package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
public final class wz7 extends n56 implements sv4 {
    public final byte b;
    public final d08 c;

    public wz7(d08 d08Var, byte b) {
        super(1);
        this.b = b;
        this.c = d08Var;
    }

    @Override
    public final Object invoke(Object obj) {
        Object obj2;
        byte b = this.b;
        mjc mjcVar = mjc.a;
        d08 d08Var = this.c;
        Object obj3 = null;
        switch (b) {
            case 0:
                ((qe0) obj).getClass();
                kt ktVar = d08Var.b;
                ListIterator listIterator = ktVar.listIterator(ktVar.c);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object previous = listIterator.previous();
                        if (((zt4) previous).a) {
                            obj3 = previous;
                        }
                    }
                }
                zt4 zt4Var = (zt4) obj3;
                d08Var.c = zt4Var;
                if (zt4Var != null) {
                    hu4 hu4Var = zt4Var.d;
                    if (hu4.K(3)) {
                        Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + hu4Var);
                    }
                    hu4Var.x();
                    hu4Var.y(new gu4(hu4Var), false);
                }
                return mjcVar;
            default:
                qe0 qe0Var = (qe0) obj;
                qe0Var.getClass();
                zt4 zt4Var2 = d08Var.c;
                if (zt4Var2 == null) {
                    kt ktVar2 = d08Var.b;
                    ListIterator listIterator2 = ktVar2.listIterator(ktVar2.c);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj2 = listIterator2.previous();
                            if (((zt4) obj2).a) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    zt4Var2 = (zt4) obj2;
                }
                if (zt4Var2 != null) {
                    hu4 hu4Var2 = zt4Var2.d;
                    if (hu4.K(2)) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + hu4Var2);
                    }
                    if (hu4Var2.h != null) {
                        Iterator it = hu4Var2.f(0, 1, new ArrayList(Collections.singletonList(hu4Var2.h))).iterator();
                        while (it.hasNext()) {
                            of3 of3Var = (of3) it.next();
                            of3Var.getClass();
                            if (hu4.K(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + qe0Var.c);
                            }
                            ArrayList arrayList = of3Var.c;
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj4 = arrayList.get(i);
                                i++;
                                ((fya) obj4).getClass();
                                ko2.d(null, arrayList2);
                            }
                            List k = eo2.k(eo2.m(arrayList2));
                            int size2 = k.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((eya) k.get(i2)).b(qe0Var, of3Var.a);
                            }
                        }
                        Iterator it2 = hu4Var2.n.iterator();
                        if (it2.hasNext()) {
                            throw d37.l(it2);
                        }
                    }
                }
                return mjcVar;
        }
    }
}
