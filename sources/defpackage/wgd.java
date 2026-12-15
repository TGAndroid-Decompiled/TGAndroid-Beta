package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
public final class wgd implements Runnable {
    public final zgd a;
    public final byte b;
    public final zgd c;
    public final Object d;

    public wgd(zgd zgdVar, Object obj, byte b) {
        this.b = b;
        this.c = zgdVar;
        this.a = zgdVar;
        this.d = obj;
    }

    public final void a() {
        iua iuaVar;
        Set set;
        byte b = this.b;
        int i = 0;
        Object obj = this.d;
        zgd zgdVar = this.c;
        switch (b) {
            case 0:
                e65 e65Var = zgdVar.d;
                ahd ahdVar = zgdVar.a.e;
                Context context = zgdVar.c;
                qgc qgcVar = new qgc(e65Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = (HashMap) obj;
                for (y55 y55Var : hashMap.keySet()) {
                    if (y55Var.v() && !((ugd) hashMap.get(y55Var)).c) {
                        arrayList.add(y55Var);
                    } else {
                        arrayList2.add(y55Var);
                    }
                }
                int i2 = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        i2 = qgcVar.y(context, (y55) arrayList2.get(i));
                        i++;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        i2 = qgcVar.y(context, (y55) arrayList.get(i));
                        i++;
                        if (i2 != 0) {
                        }
                    }
                }
                if (i2 != 0) {
                    ahdVar.sendMessage(ahdVar.obtainMessage(1, new vgd(this, zgdVar, new mv2(i2, null, null))));
                    return;
                }
                if (zgdVar.y && (iuaVar = zgdVar.w) != null) {
                    iuaVar.a(new qh0(iuaVar));
                }
                for (y55 y55Var2 : hashMap.keySet()) {
                    ph0 ph0Var = (ph0) hashMap.get(y55Var2);
                    if (y55Var2.v() && qgcVar.y(context, y55Var2) != 0) {
                        ahdVar.sendMessage(ahdVar.obtainMessage(1, new sgd(this, zgdVar, ph0Var)));
                    } else {
                        y55Var2.a(ph0Var);
                    }
                }
                return;
            default:
                hhd hhdVar = zgdVar.a;
                chd chdVar = hhdVar.o;
                gh4 gh4Var = zgdVar.I;
                if (gh4Var == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) gh4Var.b);
                    Map map = (Map) gh4Var.d;
                    for (ap apVar : map.keySet()) {
                        if (!hhdVar.i.containsKey(apVar.b)) {
                            map.get(apVar).getClass();
                            nfc.e();
                            return;
                        }
                    }
                    set = hashSet;
                }
                chdVar.G = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i < size3) {
                    ((y55) arrayList3.get(i)).j(zgdVar.F, hhdVar.o.G);
                    i++;
                }
                return;
        }
    }

    @Override
    public final void run() {
        zgd zgdVar = this.a;
        ReentrantLock reentrantLock = zgdVar.b;
        reentrantLock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e) {
                ahd ahdVar = zgdVar.a.e;
                ahdVar.sendMessage(ahdVar.obtainMessage(2, e));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
