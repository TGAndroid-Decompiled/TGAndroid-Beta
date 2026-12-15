package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
public final class ygd implements Runnable {
    public final bhd a;
    public final byte b;
    public final bhd c;
    public final Object d;

    public ygd(bhd bhdVar, Object obj, byte b) {
        this.b = b;
        this.c = bhdVar;
        this.a = bhdVar;
        this.d = obj;
    }

    public final void a() {
        jua juaVar;
        Set set;
        byte b = this.b;
        int i = 0;
        Object obj = this.d;
        bhd bhdVar = this.c;
        switch (b) {
            case 0:
                f65 f65Var = bhdVar.d;
                chd chdVar = bhdVar.a.e;
                Context context = bhdVar.c;
                sgc sgcVar = new sgc(f65Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = (HashMap) obj;
                for (z55 z55Var : hashMap.keySet()) {
                    if (z55Var.v() && !((wgd) hashMap.get(z55Var)).c) {
                        arrayList.add(z55Var);
                    } else {
                        arrayList2.add(z55Var);
                    }
                }
                int i2 = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        i2 = sgcVar.y(context, (z55) arrayList2.get(i));
                        i++;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        i2 = sgcVar.y(context, (z55) arrayList.get(i));
                        i++;
                        if (i2 != 0) {
                        }
                    }
                }
                if (i2 != 0) {
                    chdVar.sendMessage(chdVar.obtainMessage(1, new xgd(this, bhdVar, new mv2(i2, null, null))));
                    return;
                }
                if (bhdVar.y && (juaVar = bhdVar.w) != null) {
                    juaVar.a(new qh0(juaVar));
                }
                for (z55 z55Var2 : hashMap.keySet()) {
                    ph0 ph0Var = (ph0) hashMap.get(z55Var2);
                    if (z55Var2.v() && sgcVar.y(context, z55Var2) != 0) {
                        chdVar.sendMessage(chdVar.obtainMessage(1, new ugd(this, bhdVar, ph0Var)));
                    } else {
                        z55Var2.a(ph0Var);
                    }
                }
                return;
            default:
                jhd jhdVar = bhdVar.a;
                ehd ehdVar = jhdVar.o;
                hh4 hh4Var = bhdVar.I;
                if (hh4Var == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) hh4Var.b);
                    Map map = (Map) hh4Var.d;
                    for (ap apVar : map.keySet()) {
                        if (!jhdVar.i.containsKey(apVar.b)) {
                            map.get(apVar).getClass();
                            pfc.e();
                            return;
                        }
                    }
                    set = hashSet;
                }
                ehdVar.G = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i < size3) {
                    ((z55) arrayList3.get(i)).j(bhdVar.F, jhdVar.o.G);
                    i++;
                }
                return;
        }
    }

    @Override
    public final void run() {
        bhd bhdVar = this.a;
        ReentrantLock reentrantLock = bhdVar.b;
        reentrantLock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e) {
                chd chdVar = bhdVar.a.e;
                chdVar.sendMessage(chdVar.obtainMessage(2, e));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
