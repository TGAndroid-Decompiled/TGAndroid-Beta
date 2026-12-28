package defpackage;
public abstract class zkg implements Cloneable {
    public final blg a;
    public blg b;
    public boolean c = false;

    public zkg(blg blgVar) {
        this.a = blgVar;
        this.b = (blg) blgVar.a(4);
    }

    public final void a(blg blgVar) {
        b();
        blg blgVar2 = this.b;
        xvg xvgVar = xvg.c;
        xvgVar.getClass();
        xvgVar.a(blgVar2.getClass()).d(blgVar2, blgVar);
    }

    public final void b() {
        if (this.c) {
            blg blgVar = (blg) this.b.a(4);
            blg blgVar2 = this.b;
            xvg xvgVar = xvg.c;
            xvgVar.getClass();
            xvgVar.a(blgVar.getClass()).d(blgVar, blgVar2);
            this.b = blgVar;
            this.c = false;
        }
    }

    public final blg c() {
        boolean z = this.c;
        blg blgVar = this.b;
        if (z) {
            return blgVar;
        }
        xvg xvgVar = xvg.c;
        xvgVar.getClass();
        xvgVar.a(blgVar.getClass()).b(blgVar);
        this.c = true;
        return this.b;
    }

    public final Object clone() {
        zkg zkgVar = (zkg) this.a.a(5);
        zkgVar.a(c());
        return zkgVar;
    }
}
