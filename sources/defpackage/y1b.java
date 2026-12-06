package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class y1b {
    public final i2b a;
    public d2b b;
    public d2b c;
    public d2b d;
    public u1b h;
    public u1b i;
    public u1b j;
    public u1b k;
    public TL_stars.TL_starGiftUnique l;
    public long m;
    public yya r;
    public yya s;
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

    public y1b(i2b i2bVar) {
        this.a = i2bVar;
        i2bVar.c.addOnAttachStateChangeListener(new jd(this, (byte) 21));
    }

    public final void a() {
        this.o = false;
        this.a.c.c();
        u1b u1bVar = this.h;
        if (u1bVar != null) {
            u1bVar.a();
        }
        u1b u1bVar2 = this.i;
        if (u1bVar2 != null) {
            u1bVar2.a();
        }
        u1b u1bVar3 = this.j;
        if (u1bVar3 != null) {
            u1bVar3.a();
        }
        u1b u1bVar4 = this.k;
        if (u1bVar4 != null) {
            u1bVar4.a();
        }
        c();
    }

    public final void b() {
        if (this.o && !this.v) {
            this.v = true;
            ul.e3(new s1b(this, (byte) 1));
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
            ((w1b) obj).a();
        }
        arrayList.clear();
        this.f.clear();
        this.g.clear();
    }
}
