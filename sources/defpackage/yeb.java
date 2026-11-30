package defpackage;
public final class yeb implements rl4 {
    public final qfb a;

    public yeb(qfb qfbVar) {
        this.a = qfbVar;
    }

    @Override
    public final void setInvert(float f) {
        boolean z;
        qfb qfbVar = this.a;
        pfb pfbVar = qfbVar.n;
        int i = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
        boolean z2 = false;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        hl.k3(pfbVar, z);
        pfb pfbVar2 = qfbVar.n;
        if (i > 0) {
            z2 = true;
        }
        hl.n3(pfbVar2, z2);
    }

    @Override
    public final void invalidate() {
    }
}
