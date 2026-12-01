package defpackage;
public final class zfb implements om4 {
    public final rgb a;

    public zfb(rgb rgbVar) {
        this.a = rgbVar;
    }

    @Override
    public final void setInvert(float f) {
        boolean z;
        rgb rgbVar = this.a;
        qgb qgbVar = rgbVar.n;
        int i = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
        boolean z2 = false;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        gl.k3(qgbVar, z);
        qgb qgbVar2 = rgbVar.n;
        if (i > 0) {
            z2 = true;
        }
        gl.n3(qgbVar2, z2);
    }

    @Override
    public final void invalidate() {
    }
}
