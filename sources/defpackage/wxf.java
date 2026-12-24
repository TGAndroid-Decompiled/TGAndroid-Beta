package defpackage;
public abstract class wxf implements Cloneable {
    public final xxf a;
    public xxf b;

    public wxf(xxf xxfVar) {
        this.a = xxfVar;
        if (!xxfVar.g()) {
            this.b = (xxf) xxfVar.h(4, null);
        } else {
            vi6.i("Default instance must be immutable.");
            throw null;
        }
    }

    public final defpackage.xxf a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wxf.a():xxf");
    }

    public final xxf b() {
        boolean g = this.b.g();
        xxf xxfVar = this.b;
        if (!g) {
            return xxfVar;
        }
        xxfVar.getClass();
        szf.c.a(xxfVar.getClass()).a(xxfVar);
        xxfVar.d();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            xxf xxfVar = (xxf) this.a.h(4, null);
            szf.c.a(xxfVar.getClass()).c(xxfVar, this.b);
            this.b = xxfVar;
        }
    }

    public final Object clone() {
        wxf wxfVar = (wxf) this.a.h(5, null);
        wxfVar.b = b();
        return wxfVar;
    }
}
