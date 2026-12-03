package defpackage;
public final class wgb implements jn4 {
    public final ohb a;

    public wgb(ohb ohbVar) {
        this.a = ohbVar;
    }

    @Override
    public final void setInvert(float f) {
        boolean z;
        ohb ohbVar = this.a;
        nhb nhbVar = ohbVar.n;
        int i = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
        boolean z2 = false;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        pl.l3(nhbVar, z);
        nhb nhbVar2 = ohbVar.n;
        if (i > 0) {
            z2 = true;
        }
        pl.o3(nhbVar2, z2);
    }

    @Override
    public final void invalidate() {
    }
}
