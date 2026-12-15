package defpackage;

import java.lang.ref.WeakReference;
public final class zgd extends rgd {
    public final WeakReference c;

    public zgd(bhd bhdVar) {
        super((byte) 1);
        this.c = new WeakReference(bhdVar);
    }

    @Override
    public final void U(uid uidVar) {
        bhd bhdVar = (bhd) this.c.get();
        if (bhdVar == null) {
            return;
        }
        xgd xgdVar = new xgd(this, bhdVar, bhdVar, uidVar);
        chd chdVar = bhdVar.a.e;
        chdVar.sendMessage(chdVar.obtainMessage(1, xgdVar));
    }
}
