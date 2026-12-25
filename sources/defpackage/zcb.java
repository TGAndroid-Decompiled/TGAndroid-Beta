package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class zcb {
    public final jdb a;
    public edb b;
    public edb c;
    public edb d;
    public vcb h;
    public vcb i;
    public vcb j;
    public vcb k;
    public TL_stars.TL_starGiftUnique l;
    public long m;
    public u9b r;
    public u9b s;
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

    public zcb(jdb jdbVar) {
        this.a = jdbVar;
        jdbVar.c.addOnAttachStateChangeListener(new ke(this, (byte) 20));
    }

    public final void a() {
        this.o = false;
        this.a.c.c();
        vcb vcbVar = this.h;
        if (vcbVar != null) {
            vcbVar.a();
        }
        vcb vcbVar2 = this.i;
        if (vcbVar2 != null) {
            vcbVar2.a();
        }
        vcb vcbVar3 = this.j;
        if (vcbVar3 != null) {
            vcbVar3.a();
        }
        vcb vcbVar4 = this.k;
        if (vcbVar4 != null) {
            vcbVar4.a();
        }
        c();
    }

    public final void b() {
        if (this.o && !this.v) {
            this.v = true;
            cn.g3(new tcb(this, (byte) 1));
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
            ((xcb) obj).a();
        }
        arrayList.clear();
        this.f.clear();
        this.g.clear();
    }
}
