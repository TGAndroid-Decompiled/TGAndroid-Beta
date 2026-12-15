package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_update;
public final class zic {
    public final int a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean g;
    public final ArrayList b = new ArrayList();
    public final vic f = new vic(this, (byte) 0);

    public zic(int i) {
        this.a = i;
        if (!this.c && !this.d) {
            this.d = true;
            zl7.a0(i).a.b(new vic(this, (byte) 2));
        }
    }

    public final void a() {
        this.b.clear();
        d();
        rv7.f(this.a).k(rv7.g3, new Object[0]);
        e();
    }

    public final void b(TL_update.TL_updateNewAuthorization tL_updateNewAuthorization) {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.b;
            if (i >= arrayList.size()) {
                break;
            }
            yic yicVar = (yic) arrayList.get(i);
            if (yicVar != null && !yicVar.a && yicVar.b == tL_updateNewAuthorization.hash) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        if (tL_updateNewAuthorization.unconfirmed) {
            arrayList.add(new yic(this, tL_updateNewAuthorization));
        }
        rv7.f(this.a).k(rv7.g3, new Object[0]);
        e();
        d();
    }

    public final void c(TL_update.TL_updateNewBotConnection tL_updateNewBotConnection) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                yic yicVar = (yic) arrayList.get(i);
                if (yicVar != null && yicVar.a && yicVar.c == tL_updateNewBotConnection.bot_id) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            } else {
                arrayList.add(new yic(this, tL_updateNewBotConnection));
                rv7.f(this.a).k(rv7.g3, new Object[0]);
                e();
                d();
                return;
            }
        }
    }

    public final void d() {
        if (this.g) {
            return;
        }
        if (this.d) {
            this.e = true;
            return;
        }
        this.g = true;
        zl7.a0(this.a).a.b(new vic(this, (byte) 1));
    }

    public final void e() {
        vic vicVar = this.f;
        bm.r(vicVar);
        ArrayList arrayList = this.b;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            long j = Long.MAX_VALUE;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                j = Math.min(j, ((yic) obj).a());
            }
            if (j == Long.MAX_VALUE) {
                return;
            }
            bm.g3(vicVar, Math.max(0L, j * 1000));
        }
    }

    public final void f(boolean z, ArrayList arrayList, xmc xmcVar) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        boolean[] zArr = new boolean[arrayList2.size()];
        xmc[] xmcVarArr = new xmc[arrayList2.size()];
        for (int i = 0; i < arrayList2.size(); i++) {
            xmcVarArr[i] = new t42(zArr, i, z, (yic) arrayList2.get(i));
        }
        Utilities.B(new ih7(this, zArr, arrayList2, z, xmcVar, (byte) 24), xmcVarArr);
        if (z) {
            HashSet hashSet = new HashSet();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                hashSet.add(Long.valueOf(((yic) arrayList2.get(i2)).b));
            }
            int i3 = 0;
            while (true) {
                ArrayList arrayList3 = this.b;
                if (i3 >= arrayList3.size()) {
                    break;
                }
                if (hashSet.contains(Long.valueOf(((yic) arrayList3.get(i3)).b))) {
                    arrayList3.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (!hashSet.isEmpty()) {
                d();
                rv7.f(this.a).k(rv7.g3, new Object[0]);
                e();
            }
        }
    }
}
