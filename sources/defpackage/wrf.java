package defpackage;
public abstract class wrf implements Cloneable {
    public final xrf a;
    public xrf b;

    public wrf(xrf xrfVar) {
        this.a = xrfVar;
        if (!xrfVar.g()) {
            this.b = (xrf) xrfVar.h(4, null);
        } else {
            eg6.i("Default instance must be immutable.");
            throw null;
        }
    }

    public final defpackage.xrf a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wrf.a():xrf");
    }

    public final xrf b() {
        boolean g = this.b.g();
        xrf xrfVar = this.b;
        if (!g) {
            return xrfVar;
        }
        xrfVar.getClass();
        stf.c.a(xrfVar.getClass()).a(xrfVar);
        xrfVar.d();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            xrf xrfVar = (xrf) this.a.h(4, null);
            stf.c.a(xrfVar.getClass()).d(xrfVar, this.b);
            this.b = xrfVar;
        }
    }

    public final Object clone() {
        wrf wrfVar = (wrf) this.a.h(5, null);
        wrfVar.b = b();
        return wrfVar;
    }
}
