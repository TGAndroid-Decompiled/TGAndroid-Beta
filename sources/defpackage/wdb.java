package defpackage;
public final class wdb implements wm4 {
    public final neb a;

    public wdb(neb nebVar) {
        this.a = nebVar;
    }

    @Override
    public final void setInvert(float f) {
        boolean z;
        neb nebVar = this.a;
        meb mebVar = nebVar.n;
        int i = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
        boolean z2 = false;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        pm.o3(mebVar, z);
        meb mebVar2 = nebVar.n;
        if (i > 0) {
            z2 = true;
        }
        pm.r3(mebVar2, z2);
    }

    @Override
    public final void invalidate() {
    }
}
