package defpackage;
public final class zsb implements gs4 {
    public final qtb a;

    public zsb(qtb qtbVar) {
        this.a = qtbVar;
    }

    @Override
    public final void setInvert(float f) {
        boolean z;
        qtb qtbVar = this.a;
        ptb ptbVar = qtbVar.n;
        int i = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
        boolean z2 = false;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        cm.m3(ptbVar, z);
        ptb ptbVar2 = qtbVar.n;
        if (i > 0) {
            z2 = true;
        }
        cm.p3(ptbVar2, z2);
    }

    @Override
    public final void invalidate() {
    }
}
