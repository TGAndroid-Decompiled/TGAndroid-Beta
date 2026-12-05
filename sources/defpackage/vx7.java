package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
public final class vx7 extends h36 implements vu4 {
    public final byte b;
    public final cy7 c;

    public vx7(cy7 cy7Var, byte b) {
        super(1);
        this.b = b;
        this.c = cy7Var;
    }

    @Override
    public final Object invoke(Object obj) {
        Object obj2;
        byte b = this.b;
        vgc vgcVar = vgc.a;
        cy7 cy7Var = this.c;
        Object obj3 = null;
        switch (b) {
            case 0:
                ((fe0) obj).getClass();
                xs xsVar = cy7Var.b;
                ListIterator listIterator = xsVar.listIterator(xsVar.c);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object previous = listIterator.previous();
                        if (((dt4) previous).a) {
                            obj3 = previous;
                        }
                    }
                }
                dt4 dt4Var = (dt4) obj3;
                cy7Var.c = dt4Var;
                if (dt4Var != null) {
                    lt4 lt4Var = dt4Var.d;
                    if (lt4.K(3)) {
                        Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + lt4Var);
                    }
                    lt4Var.x();
                    lt4Var.y(new kt4(lt4Var), false);
                }
                return vgcVar;
            default:
                fe0 fe0Var = (fe0) obj;
                fe0Var.getClass();
                dt4 dt4Var2 = cy7Var.c;
                if (dt4Var2 == null) {
                    xs xsVar2 = cy7Var.b;
                    ListIterator listIterator2 = xsVar2.listIterator(xsVar2.c);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj2 = listIterator2.previous();
                            if (((dt4) obj2).a) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    dt4Var2 = (dt4) obj2;
                }
                if (dt4Var2 != null) {
                    lt4 lt4Var2 = dt4Var2.d;
                    if (lt4.K(2)) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + lt4Var2);
                    }
                    if (lt4Var2.h != null) {
                        Iterator it = lt4Var2.f(0, 1, new ArrayList(Collections.singletonList(lt4Var2.h))).iterator();
                        while (it.hasNext()) {
                            se3 se3Var = (se3) it.next();
                            se3Var.getClass();
                            if (lt4.K(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + fe0Var.c);
                            }
                            ArrayList arrayList = se3Var.c;
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj4 = arrayList.get(i);
                                i++;
                                ((vva) obj4).getClass();
                                pn2.d(null, arrayList2);
                            }
                            List k = jn2.k(jn2.m(arrayList2));
                            int size2 = k.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((uva) k.get(i2)).b(fe0Var, se3Var.a);
                            }
                        }
                        Iterator it2 = lt4Var2.n.iterator();
                        if (it2.hasNext()) {
                            throw wx6.l(it2);
                        }
                    }
                }
                return vgcVar;
        }
    }
}
