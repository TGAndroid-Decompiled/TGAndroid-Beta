package defpackage;

import java.lang.ref.WeakReference;
public final class wed extends oed {
    public final WeakReference c;

    public wed(yed yedVar) {
        super((byte) 1);
        this.c = new WeakReference(yedVar);
    }

    @Override
    public final void U(rgd rgdVar) {
        yed yedVar = (yed) this.c.get();
        if (yedVar == null) {
            return;
        }
        ued uedVar = new ued(this, yedVar, yedVar, rgdVar);
        zed zedVar = yedVar.a.e;
        zedVar.sendMessage(zedVar.obtainMessage(1, uedVar));
    }
}
