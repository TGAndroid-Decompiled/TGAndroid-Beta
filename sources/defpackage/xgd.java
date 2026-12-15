package defpackage;

import java.lang.ref.WeakReference;
public final class xgd extends pgd {
    public final WeakReference c;

    public xgd(zgd zgdVar) {
        super((byte) 1);
        this.c = new WeakReference(zgdVar);
    }

    @Override
    public final void U(sid sidVar) {
        zgd zgdVar = (zgd) this.c.get();
        if (zgdVar == null) {
            return;
        }
        vgd vgdVar = new vgd(this, zgdVar, zgdVar, sidVar);
        ahd ahdVar = zgdVar.a.e;
        ahdVar.sendMessage(ahdVar.obtainMessage(1, vgdVar));
    }
}
