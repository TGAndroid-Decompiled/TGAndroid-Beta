package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
public final class w3f {
    public final int a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean g;
    public final ArrayList b = new ArrayList();
    public final s3f f = new s3f(this, (byte) 0);

    public w3f(int i) {
        this.a = i;
        if (!this.c && !this.d) {
            this.d = true;
            xl7.b0(i).a.b(new s3f(this, (byte) 2));
        }
    }

    public final void a() {
        this.b.clear();
        d();
        yv7.f(this.a).k(yv7.g3, new Object[0]);
        e();
    }

    public final void b(bwc bwcVar) {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.b;
            if (i >= arrayList.size()) {
                break;
            }
            v3f v3fVar = (v3f) arrayList.get(i);
            if (v3fVar != null && !v3fVar.a && v3fVar.b == bwcVar.hash) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        if (bwcVar.unconfirmed) {
            arrayList.add(new v3f(this, bwcVar));
        }
        yv7.f(this.a).k(yv7.g3, new Object[0]);
        e();
        d();
    }

    public final void c(cwc cwcVar) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                v3f v3fVar = (v3f) arrayList.get(i);
                if (v3fVar != null && v3fVar.a && v3fVar.c == cwcVar.bot_id) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            } else {
                arrayList.add(new v3f(this, cwcVar));
                yv7.f(this.a).k(yv7.g3, new Object[0]);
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
        xl7.b0(this.a).a.b(new s3f(this, (byte) 1));
    }

    public final void e() {
        s3f s3fVar = this.f;
        nm.r(s3fVar);
        ArrayList arrayList = this.b;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            long j = Long.MAX_VALUE;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                j = Math.min(j, ((v3f) obj).a());
            }
            if (j == Long.MAX_VALUE) {
                return;
            }
            nm.i3(s3fVar, Math.max(0L, j * 1000));
        }
    }

    public final void f(boolean z, ArrayList arrayList, d8f d8fVar) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        boolean[] zArr = new boolean[arrayList2.size()];
        d8f[] d8fVarArr = new d8f[arrayList2.size()];
        for (int i = 0; i < arrayList2.size(); i++) {
            d8fVarArr[i] = new n42(zArr, i, z, (v3f) arrayList2.get(i));
        }
        Utilities.C(new gh7(this, zArr, arrayList2, z, d8fVar, (byte) 25), d8fVarArr);
        if (z) {
            HashSet hashSet = new HashSet();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                hashSet.add(Long.valueOf(((v3f) arrayList2.get(i2)).b));
            }
            int i3 = 0;
            while (true) {
                ArrayList arrayList3 = this.b;
                if (i3 >= arrayList3.size()) {
                    break;
                }
                if (hashSet.contains(Long.valueOf(((v3f) arrayList3.get(i3)).b))) {
                    arrayList3.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (!hashSet.isEmpty()) {
                d();
                yv7.f(this.a).k(yv7.g3, new Object[0]);
                e();
            }
        }
    }
}
