package defpackage;

import java.lang.ref.WeakReference;
public final class wsd extends prf {
    public final WeakReference a;

    public wsd(xsd xsdVar) {
        this.a = new WeakReference(xsdVar);
    }

    @Override
    public final void a() {
        xsd xsdVar = (xsd) this.a.get();
        if (xsdVar == null) {
            return;
        }
        xsdVar.h();
    }
}
