package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class ydb {
    public final ieb a;
    public deb b;
    public deb c;
    public deb d;
    public udb h;
    public udb i;
    public udb j;
    public udb k;
    public TL_stars.TL_starGiftUnique l;
    public long m;
    public tab r;
    public tab s;
    public float t;
    public boolean u;
    public boolean v;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();
    public float n = 0.0f;
    public boolean o = false;
    public boolean p = false;
    public boolean q = false;

    public ydb(ieb iebVar) {
        this.a = iebVar;
        iebVar.c.addOnAttachStateChangeListener(new ke(this, (byte) 20));
    }

    public final void a() {
        this.o = false;
        this.a.c.c();
        udb udbVar = this.h;
        if (udbVar != null) {
            udbVar.a();
        }
        udb udbVar2 = this.i;
        if (udbVar2 != null) {
            udbVar2.a();
        }
        udb udbVar3 = this.j;
        if (udbVar3 != null) {
            udbVar3.a();
        }
        udb udbVar4 = this.k;
        if (udbVar4 != null) {
            udbVar4.a();
        }
        c();
    }

    public final void b() {
        if (this.o && !this.v) {
            this.v = true;
            cn.g3(new sdb(this, (byte) 1));
        }
    }

    public final void c() {
        if (this.o) {
            return;
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((wdb) obj).a();
        }
        arrayList.clear();
        this.f.clear();
        this.g.clear();
    }
}
