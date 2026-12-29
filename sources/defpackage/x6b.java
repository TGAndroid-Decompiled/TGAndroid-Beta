package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class x6b {
    public final int a;
    public final long b;
    public boolean c;
    public boolean d;
    public y6b g;
    public boolean j;
    public boolean k;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final HashMap h = new HashMap();
    public int i = -1;

    public x6b(int i, long j) {
        this.a = i;
        this.b = j;
        i();
    }

    public final void a(int i, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        y6b e = e(i);
        int i2 = 0;
        long j = this.b;
        int i3 = this.a;
        if (e != null) {
            e.l.addAll(0, arrayList);
            e.n = arrayList.size() + e.n;
            ex7.f(i3).k(ex7.M3, Long.valueOf(j), e);
            o(i);
        }
        aae aaeVar = new aae();
        aaeVar.peer = mk7.w1(i3).n1(j);
        aaeVar.collection_id = i;
        aaeVar.flags |= 4;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            voc vocVar = (voc) obj;
            m(vocVar, i, true);
            if (vocVar.msg_id > 0) {
                ?? tLObject = new TLObject();
                tLObject.msg_id = vocVar.msg_id;
                aaeVar.add_stargift.add(tLObject);
            } else if (vocVar.saved_id != 0) {
                ?? tLObject2 = new TLObject();
                tLObject2.peer = mk7.w1(i3).n1(j);
                tLObject2.saved_id = vocVar.saved_id;
                aaeVar.add_stargift.add(tLObject2);
            } else {
                ug4.l("can't convert gift to inputgift to add into the collection");
            }
        }
        ConnectionsManager.getInstance(i3).sendRequest(aaeVar, new v6b(this, (byte) 1));
    }

    public final void b(ubf ubfVar, String str) {
        if (this.k) {
            return;
        }
        this.k = true;
        ?? tLObject = new TLObject();
        tLObject.collection_id = -1;
        tLObject.title = str;
        this.e.add(tLObject);
        j();
        int i = this.a;
        long j = this.b;
        y6b y6bVar = new y6b(i, j, false);
        y6bVar.c = true;
        y6bVar.d = -1;
        y6bVar.n = 0;
        y6bVar.j = true;
        this.h.put(-1, y6bVar);
        ?? tLMethod = new TLMethod();
        tLMethod.stargift = new ArrayList<>();
        tLMethod.peer = mk7.w1(i).n1(j);
        tLMethod.title = str;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new rv0(this, (Object) tLObject, y6bVar, ubfVar, (byte) 24));
    }

    public final atc c(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i2 < arrayList.size()) {
                atc atcVar = (atc) arrayList.get(i2);
                if (i == atcVar.collection_id) {
                    return atcVar;
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    public final ArrayList d() {
        if (h()) {
            return this.e;
        }
        return this.f;
    }

    public final y6b e(int i) {
        return (y6b) this.h.get(Integer.valueOf(i));
    }

    public final int f(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i2 < arrayList.size()) {
                if (i == ((atc) arrayList.get(i2)).collection_id) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final void g() {
        if (this.i != -1) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.i, true);
            this.i = -1;
        }
        this.c = false;
        this.d = false;
        if (this.j) {
            i();
        }
    }

    public final boolean h() {
        long j = this.b;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.a;
        if (i >= 0) {
            if (i != 0 && j != t9f.h(i2).e()) {
                return false;
            }
            return true;
        }
        return qe2.w(5, mk7.w1(i2).O0(Long.valueOf(-j)));
    }

    public final void i() {
        if (!this.c && !this.d) {
            this.c = true;
            ?? tLMethod = new TLMethod();
            int i = this.a;
            tLMethod.peer = mk7.w1(i).n1(this.b);
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            long j = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                j = zz6.s(j, ((atc) obj).hash);
            }
            tLMethod.hash = j;
            this.i = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new v6b(this, (byte) 0));
        }
    }

    public final void j() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i < arrayList2.size()) {
                atc atcVar = (atc) arrayList2.get(i);
                if (atcVar.gifts_count > 0) {
                    arrayList.add(atcVar);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void k(int i, voc vocVar) {
        char c;
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.add(vocVar);
        if (arrayList.isEmpty()) {
            return;
        }
        y6b e = e(i);
        char c2 = 1;
        boolean z2 = false;
        if (e != null) {
            ArrayList arrayList2 = e.l;
            if (!arrayList2.isEmpty()) {
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    voc vocVar2 = (voc) arrayList2.get(i2);
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList.size()) {
                            break;
                        } else if (h7b.h(vocVar2, (voc) arrayList.get(i3))) {
                            arrayList2.remove(i2);
                            e.n = Math.max(0, e.n - 1);
                            i2--;
                            break;
                        } else {
                            i3++;
                        }
                    }
                    i2++;
                }
            }
        }
        o(i);
        aae aaeVar = new aae();
        int i4 = this.a;
        mk7 w1 = mk7.w1(i4);
        long j = this.b;
        aaeVar.peer = w1.n1(j);
        aaeVar.collection_id = i;
        aaeVar.flags |= 2;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            voc vocVar3 = (voc) obj;
            m(vocVar3, i, z2);
            if (vocVar3.msg_id > 0) {
                ?? tLObject = new TLObject();
                tLObject.msg_id = vocVar3.msg_id;
                aaeVar.delete_stargift.add(tLObject);
                c = c2;
                z = z2;
            } else if (vocVar3.saved_id != 0) {
                ?? tLObject2 = new TLObject();
                tLObject2.peer = mk7.w1(i4).n1(j);
                c = c2;
                z = z2;
                tLObject2.saved_id = vocVar3.saved_id;
                aaeVar.delete_stargift.add(tLObject2);
            } else {
                c = c2;
                z = z2;
                ug4.l("can't convert gift to inputgift to add into the collection");
            }
            c2 = c;
            z2 = z;
        }
        aaeVar.delete_stargift.size();
        ConnectionsManager.getInstance(i4).sendRequest(aaeVar, new v6b(this, (byte) 2));
        ex7 f = ex7.f(i4);
        Object[] objArr = new Object[2];
        objArr[z2 ? 1 : 0] = Long.valueOf(j);
        objArr[c2] = e;
        f.k(ex7.M3, objArr);
    }

    public final void l(ArrayList arrayList) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            atc atcVar = (atc) obj;
            hashMap.put(Integer.valueOf(atcVar.collection_id), atcVar);
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Integer num = (Integer) obj2;
            num.getClass();
            atc atcVar2 = (atc) hashMap.get(num);
            if (atcVar2 != null) {
                arrayList3.add(atcVar2);
            }
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList3);
        j();
    }

    public final void m(voc vocVar, int i, boolean z) {
        for (y6b y6bVar : this.h.values()) {
            y6bVar.s(vocVar, i, z);
        }
        y6b y6bVar2 = this.g;
        if (y6bVar2 != null) {
            y6bVar2.s(vocVar, i, z);
        }
    }

    public final void n(voc vocVar, boolean z) {
        for (y6b y6bVar : this.h.values()) {
            y6bVar.t(vocVar, z);
        }
        y6b y6bVar2 = this.g;
        if (y6bVar2 != null) {
            y6bVar2.t(vocVar, z);
        }
    }

    public final void o(int i) {
        voc vocVar;
        y6b e = e(i);
        atc c = c(i);
        if (e != null) {
            ArrayList arrayList = e.l;
            if (c != null) {
                if (arrayList.isEmpty()) {
                    vocVar = null;
                } else {
                    vocVar = (voc) arrayList.get(0);
                }
                int i2 = c.flags;
                if (vocVar == null) {
                    c.flags = i2 & (-2);
                    c.icon = null;
                } else {
                    c.flags = i2 | 1;
                    c.icon = vocVar.gift.getDocument();
                }
                ex7.f(this.a).k(ex7.N3, Long.valueOf(this.b), this);
            }
        }
    }
}
