package defpackage;
public final class wfc implements mwa {
    public int a;
    public boolean b;
    public final xfc c;

    public wfc(xfc xfcVar) {
        this.c = xfcVar;
    }

    @Override
    public final void M(int i, boolean z) {
        if (this.a != i || this.b != z) {
            this.a = i;
            this.b = z;
            if (i > bm.M(20.0f)) {
                xfc xfcVar = this.c;
                if (!xfcVar.V) {
                    xfcVar.f0.p0 = false;
                    xfcVar.V = true;
                }
            }
        }
    }
}
