package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class wwa {
    public final gxa a;
    public bxa b;
    public bxa c;
    public bxa d;
    public swa h;
    public swa i;
    public swa j;
    public swa k;
    public TL_stars.TL_starGiftUnique l;
    public long m;
    public vta r;
    public vta s;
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

    public wwa(gxa gxaVar) {
        this.a = gxaVar;
        gxaVar.c.addOnAttachStateChangeListener(new wc(this, (byte) 20));
    }

    public final void a() {
        this.o = false;
        this.a.c.c();
        swa swaVar = this.h;
        if (swaVar != null) {
            swaVar.a();
        }
        swa swaVar2 = this.i;
        if (swaVar2 != null) {
            swaVar2.a();
        }
        swa swaVar3 = this.j;
        if (swaVar3 != null) {
            swaVar3.a();
        }
        swa swaVar4 = this.k;
        if (swaVar4 != null) {
            swaVar4.a();
        }
        c();
    }

    public final void b() {
        if (this.o && !this.v) {
            this.v = true;
            gl.d3(new qwa(this, (byte) 1));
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
            ((uwa) obj).a();
        }
        arrayList.clear();
        this.f.clear();
        this.g.clear();
    }
}
