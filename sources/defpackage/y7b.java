package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class y7b implements RequestDelegate {
    public final byte a;
    public final t8b b;

    public y7b(t8b t8bVar, byte b) {
        this.a = b;
        this.b = t8bVar;
    }

    @Override
    public final void run(final TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        final t8b t8bVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        boolean z = true;
                        TLObject tLObject2 = tLObject;
                        t8b t8bVar2 = t8bVar;
                        switch (b2) {
                            case 0:
                                HashSet hashSet = t8bVar2.L;
                                int i = t8bVar2.a;
                                if (tLObject2 instanceof zhd) {
                                    zhd zhdVar = (zhd) tLObject2;
                                    gg7.w1(i).o4(zhdVar.users, false);
                                    gg7.w1(i).h4(zhdVar.chats, false);
                                    hashSet.clear();
                                    ArrayList<cnc> arrayList = zhdVar.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        cnc cncVar = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(nth.n(cncVar.peer_id)));
                                    }
                                    t8bVar2.N = Math.max(hashSet.size(), zhdVar.count);
                                    t8bVar2.O = true;
                                } else if (tLObject2 instanceof aid) {
                                    aid aidVar = (aid) tLObject2;
                                    gg7.w1(i).o4(aidVar.users, false);
                                    gg7.w1(i).h4(aidVar.chats, false);
                                    ArrayList<cnc> arrayList2 = aidVar.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        cnc cncVar2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(nth.n(cncVar2.peer_id)));
                                    }
                                    t8bVar2.N = aidVar.count;
                                    if (hashSet.size() < t8bVar2.N) {
                                        z = false;
                                    }
                                    t8bVar2.O = z;
                                } else {
                                    return;
                                }
                                ws7.f(i).k(200, new Object[0]);
                                t8bVar2.P = false;
                                t8bVar2.Q = System.currentTimeMillis();
                                return;
                            default:
                                int i4 = t8bVar2.a;
                                ArrayList arrayList3 = t8bVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLObject());
                                if (tLObject2 instanceof wld) {
                                    ArrayList<iqb> arrayList4 = ((wld) tLObject2).chats;
                                    gg7.w1(i4).h4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        iqb iqbVar = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(gg7.o1(iqbVar));
                                    }
                                }
                                t8bVar2.U = false;
                                t8bVar2.V = true;
                                ws7.f(i4).k(202, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 1:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        boolean z = true;
                        TLObject tLObject2 = tLObject;
                        t8b t8bVar2 = t8bVar;
                        switch (b2) {
                            case 0:
                                HashSet hashSet = t8bVar2.L;
                                int i = t8bVar2.a;
                                if (tLObject2 instanceof zhd) {
                                    zhd zhdVar = (zhd) tLObject2;
                                    gg7.w1(i).o4(zhdVar.users, false);
                                    gg7.w1(i).h4(zhdVar.chats, false);
                                    hashSet.clear();
                                    ArrayList<cnc> arrayList = zhdVar.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        cnc cncVar = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(nth.n(cncVar.peer_id)));
                                    }
                                    t8bVar2.N = Math.max(hashSet.size(), zhdVar.count);
                                    t8bVar2.O = true;
                                } else if (tLObject2 instanceof aid) {
                                    aid aidVar = (aid) tLObject2;
                                    gg7.w1(i).o4(aidVar.users, false);
                                    gg7.w1(i).h4(aidVar.chats, false);
                                    ArrayList<cnc> arrayList2 = aidVar.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        cnc cncVar2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(nth.n(cncVar2.peer_id)));
                                    }
                                    t8bVar2.N = aidVar.count;
                                    if (hashSet.size() < t8bVar2.N) {
                                        z = false;
                                    }
                                    t8bVar2.O = z;
                                } else {
                                    return;
                                }
                                ws7.f(i).k(200, new Object[0]);
                                t8bVar2.P = false;
                                t8bVar2.Q = System.currentTimeMillis();
                                return;
                            default:
                                int i4 = t8bVar2.a;
                                ArrayList arrayList3 = t8bVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLObject());
                                if (tLObject2 instanceof wld) {
                                    ArrayList<iqb> arrayList4 = ((wld) tLObject2).chats;
                                    gg7.w1(i4).h4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        iqb iqbVar = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(gg7.o1(iqbVar));
                                    }
                                }
                                t8bVar2.U = false;
                                t8bVar2.V = true;
                                ws7.f(i4).k(202, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 2:
                t8bVar.getClass();
                pm.h3(new x7b(t8bVar, (byte) 1));
                return;
            case 3:
                t8bVar.getClass();
                if (jxbVar == null) {
                    pm.h3(new x7b(t8bVar, (byte) 1));
                    return;
                }
                return;
            case 4:
                g8d g8dVar = (g8d) tLObject;
                if (g8dVar != null) {
                    gg7.w1(t8bVar.a).c4(g8dVar.updates, g8dVar.users, g8dVar.chats, false, g8dVar.date);
                    pm.h3(new x7b(t8bVar, (byte) 0));
                    return;
                }
                return;
            default:
                pm.h3(new w7b(t8bVar, tLObject, jxbVar, (byte) 0));
                return;
        }
    }
}
