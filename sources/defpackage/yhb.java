package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class yhb implements View.OnClickListener {
    public final byte a;
    public final fib b;

    public yhb(fib fibVar, byte b) {
        this.a = b;
        this.b = fibVar;
    }

    @Override
    public final void onClick(View view) {
        iib iibVar;
        byte b = this.a;
        fib fibVar = this.b;
        switch (b) {
            case 0:
                HashMap hashMap = fibVar.d;
                wn6 wn6Var = fibVar.b;
                ArrayList arrayList = fibVar.c;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    wn6Var.k(((Long) obj).longValue(), Boolean.FALSE);
                }
                for (ArrayList arrayList2 : hashMap.values()) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        wn6Var.k(((Long) obj2).longValue(), Boolean.FALSE);
                    }
                }
                arrayList.clear();
                hashMap.clear();
                fibVar.a0.z1.clear();
                fibVar.y.d.a();
                fibVar.g(true);
                fibVar.f(true);
                return;
            case 1:
                HashMap hashMap2 = fibVar.d;
                ArrayList arrayList3 = fibVar.c;
                kib kibVar = fibVar.a0;
                l61 l61Var = fibVar.w;
                if (!l61Var.R) {
                    int i3 = kib.T1;
                    int i4 = kibVar.a;
                    HashMap hashMap3 = kibVar.k1;
                    ArrayList arrayList4 = kibVar.j1;
                    HashMap hashMap4 = kibVar.o1;
                    ArrayList arrayList5 = kibVar.n1;
                    xi7 s1 = xi7.s1(i4);
                    int i5 = fibVar.a;
                    if (i5 == 5) {
                        xhb xhbVar = kibVar.L1;
                        if (xhbVar != null) {
                            xhbVar.a(arrayList3);
                        }
                        kibVar.dismiss();
                        return;
                    } else if (i5 == 1) {
                        TLRPC.TL_editCloseFriends tL_editCloseFriends = new TLRPC.TL_editCloseFriends();
                        tL_editCloseFriends.id.addAll(arrayList3);
                        l61Var.setLoading(true);
                        ConnectionsManager.getInstance(kibVar.a).sendRequest(tL_editCloseFriends, new u0b(fibVar, s1, (byte) 11));
                        return;
                    } else if (i5 == 0) {
                        int i6 = kibVar.D1;
                        if (i6 == 3) {
                            iibVar = new iib(kibVar.D1, kibVar.a, new ArrayList(kib.H0(arrayList5, hashMap4)));
                            ArrayList arrayList6 = iibVar.c;
                            arrayList6.clear();
                            arrayList6.addAll(arrayList5);
                            HashMap hashMap5 = iibVar.d;
                            hashMap5.clear();
                            hashMap5.putAll(hashMap4);
                        } else if (i6 == 2) {
                            iibVar = new iib(i6, kibVar.a, kibVar.m1);
                        } else if (i6 == 4) {
                            iibVar = new iib(kibVar.D1, kibVar.a, new ArrayList(kib.H0(arrayList4, hashMap3)));
                            ArrayList arrayList7 = iibVar.c;
                            arrayList7.clear();
                            arrayList7.addAll(arrayList4);
                            HashMap hashMap6 = iibVar.d;
                            hashMap6.clear();
                            hashMap6.putAll(hashMap3);
                        } else {
                            iibVar = new iib(i6, kibVar.a, (ArrayList) null);
                        }
                        kibVar.B0(iibVar, new vd8(kibVar, (byte) 1), false);
                        return;
                    } else if (i5 == 2) {
                        if (kibVar.P1) {
                            kibVar.A0();
                            kibVar.B0(new iib(2, kibVar.a, arrayList3), new vd8(kibVar, (byte) 1), false);
                            return;
                        }
                        kibVar.A0();
                        kibVar.h1.E(0);
                        return;
                    } else if (i5 == 3) {
                        if (kibVar.P1) {
                            HashSet H0 = kib.H0(arrayList3, hashMap2);
                            if (!H0.isEmpty()) {
                                kibVar.A0();
                                iib iibVar2 = new iib(3, kibVar.a, new ArrayList(H0));
                                ArrayList arrayList8 = iibVar2.c;
                                arrayList8.clear();
                                arrayList8.addAll(arrayList3);
                                HashMap hashMap7 = iibVar2.d;
                                hashMap7.clear();
                                hashMap7.putAll(hashMap2);
                                kibVar.B0(iibVar2, new vhb(fibVar, (byte) 1), false);
                                return;
                            }
                            return;
                        } else if (!kib.H0(arrayList3, hashMap2).isEmpty()) {
                            kibVar.D1 = 3;
                            kibVar.A0();
                            kibVar.h1.E(0);
                            return;
                        } else {
                            return;
                        }
                    } else if (i5 == 6) {
                        HashSet H02 = kib.H0(arrayList3, hashMap2);
                        l61Var.setLoading(true);
                        reb O1 = xi7.s1(kibVar.a).O1();
                        vhb vhbVar = new vhb(fibVar, (byte) 2);
                        int i7 = O1.a;
                        TLRPC.TL_contacts_setBlocked tL_contacts_setBlocked = new TLRPC.TL_contacts_setBlocked();
                        tL_contacts_setBlocked.my_stories_from = true;
                        HashSet hashSet = O1.L;
                        tL_contacts_setBlocked.limit = hashSet.size();
                        int size3 = O1.N - hashSet.size();
                        O1.N = size3;
                        if (size3 < 0) {
                            O1.N = 0;
                        }
                        hashSet.clear();
                        Iterator it = H02.iterator();
                        while (it.hasNext()) {
                            Long l = (Long) it.next();
                            TLRPC.InputPeer j1 = xi7.s1(i7).j1(l.longValue());
                            if (!(j1 instanceof TLRPC.TL_inputPeerEmpty)) {
                                hashSet.add(l);
                                tL_contacts_setBlocked.id.add(j1);
                            }
                        }
                        O1.N = hashSet.size() + O1.N;
                        tL_contacts_setBlocked.limit = Math.max(tL_contacts_setBlocked.limit, hashSet.size());
                        ConnectionsManager.getInstance(i7).sendRequest(tL_contacts_setBlocked, new uu9(vhbVar, (byte) 10));
                        return;
                    } else {
                        kibVar.D1 = i5;
                        kibVar.A0();
                        kibVar.h1.E(0);
                        return;
                    }
                }
                return;
            default:
                kib kibVar2 = fibVar.a0;
                if (kibVar2.E1) {
                    kibVar2.C1 = 5;
                    kibVar2.h1.E(1);
                    return;
                }
                kib kibVar3 = new kib(fibVar.getContext(), kibVar2.H0);
                kibVar3.L1 = new xhb(fibVar, (byte) 1);
                kibVar3.G1 = kibVar2.G1;
                kibVar3.show();
                return;
        }
    }
}
