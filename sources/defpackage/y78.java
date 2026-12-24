package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
public final class y78 extends dc6 implements c15 {
    public final byte b;
    public final f88 c;

    public y78(f88 f88Var, byte b) {
        super(1);
        this.b = b;
        this.c = f88Var;
    }

    @Override
    public final Object invoke(Object obj) {
        Object obj2;
        byte b = this.b;
        nuc nucVar = nuc.a;
        f88 f88Var = this.c;
        Object obj3 = null;
        switch (b) {
            case 0:
                ((bg0) obj).getClass();
                lu luVar = f88Var.b;
                ListIterator listIterator = luVar.listIterator(luVar.c);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object previous = listIterator.previous();
                        if (((zy4) previous).a) {
                            obj3 = previous;
                        }
                    }
                }
                zy4 zy4Var = (zy4) obj3;
                f88Var.c = zy4Var;
                if (zy4Var != null) {
                    hz4 hz4Var = zy4Var.d;
                    if (hz4.K(3)) {
                        Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + hz4Var);
                    }
                    hz4Var.x();
                    hz4Var.y(new gz4(hz4Var), false);
                }
                return nucVar;
            default:
                bg0 bg0Var = (bg0) obj;
                bg0Var.getClass();
                zy4 zy4Var2 = f88Var.c;
                if (zy4Var2 == null) {
                    lu luVar2 = f88Var.b;
                    ListIterator listIterator2 = luVar2.listIterator(luVar2.c);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj2 = listIterator2.previous();
                            if (((zy4) obj2).a) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    zy4Var2 = (zy4) obj2;
                }
                if (zy4Var2 != null) {
                    hz4 hz4Var2 = zy4Var2.d;
                    if (hz4.K(2)) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + hz4Var2);
                    }
                    if (hz4Var2.h != null) {
                        Iterator it = hz4Var2.f(0, 1, new ArrayList(Collections.singletonList(hz4Var2.h))).iterator();
                        while (it.hasNext()) {
                            ri3 ri3Var = (ri3) it.next();
                            ri3Var.getClass();
                            if (hz4.K(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + bg0Var.c);
                            }
                            ArrayList arrayList = ri3Var.c;
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj4 = arrayList.get(i);
                                i++;
                                ((a8b) obj4).getClass();
                                pq2.d(null, arrayList2);
                            }
                            List k = jq2.k(jq2.m(arrayList2));
                            int size2 = k.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((z7b) k.get(i2)).b(bg0Var, ri3Var.a);
                            }
                        }
                        Iterator it2 = hz4Var2.n.iterator();
                        if (it2.hasNext()) {
                            throw yz6.j(it2);
                        }
                    }
                }
                return nucVar;
        }
    }
}
