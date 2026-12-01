package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
public final class wv7 extends c26 implements st4 {
    public final byte b;
    public final dw7 c;

    public wv7(dw7 dw7Var, byte b) {
        super(1);
        this.b = b;
        this.c = dw7Var;
    }

    @Override
    public final Object invoke(Object obj) {
        Object obj2;
        byte b = this.b;
        lec lecVar = lec.a;
        dw7 dw7Var = this.c;
        Object obj3 = null;
        switch (b) {
            case 0:
                ((rd0) obj).getClass();
                js jsVar = dw7Var.b;
                ListIterator listIterator = jsVar.listIterator(jsVar.c);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object previous = listIterator.previous();
                        if (((as4) previous).a) {
                            obj3 = previous;
                        }
                    }
                }
                as4 as4Var = (as4) obj3;
                dw7Var.c = as4Var;
                if (as4Var != null) {
                    is4 is4Var = as4Var.d;
                    if (is4.K(3)) {
                        Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + is4Var);
                    }
                    is4Var.x();
                    is4Var.y(new hs4(is4Var), false);
                }
                return lecVar;
            default:
                rd0 rd0Var = (rd0) obj;
                rd0Var.getClass();
                as4 as4Var2 = dw7Var.c;
                if (as4Var2 == null) {
                    js jsVar2 = dw7Var.b;
                    ListIterator listIterator2 = jsVar2.listIterator(jsVar2.c);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj2 = listIterator2.previous();
                            if (((as4) obj2).a) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    as4Var2 = (as4) obj2;
                }
                if (as4Var2 != null) {
                    is4 is4Var2 = as4Var2.d;
                    if (is4.K(2)) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + is4Var2);
                    }
                    if (is4Var2.h != null) {
                        Iterator it = is4Var2.f(0, 1, new ArrayList(Collections.singletonList(is4Var2.h))).iterator();
                        while (it.hasNext()) {
                            zd3 zd3Var = (zd3) it.next();
                            zd3Var.getClass();
                            if (is4.K(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + rd0Var.c);
                            }
                            ArrayList arrayList = zd3Var.c;
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj4 = arrayList.get(i);
                                i++;
                                ((pta) obj4).getClass();
                                bn2.d(null, arrayList2);
                            }
                            List k = vm2.k(vm2.m(arrayList2));
                            int size2 = k.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((ota) k.get(i2)).b(rd0Var, zd3Var.a);
                            }
                        }
                        Iterator it2 = is4Var2.n.iterator();
                        if (it2.hasNext()) {
                            throw rw6.l(it2);
                        }
                    }
                }
                return lecVar;
        }
    }
}
