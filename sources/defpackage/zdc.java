package defpackage;
public final class zdc implements gva {
    public int a;
    public boolean b;
    public final aec c;

    public zdc(aec aecVar) {
        this.c = aecVar;
    }

    @Override
    public final void M(int i, boolean z) {
        if (this.a != i || this.b != z) {
            this.a = i;
            this.b = z;
            if (i > bm.M(20.0f)) {
                aec aecVar = this.c;
                if (!aecVar.U) {
                    aecVar.e0.p0 = false;
                    aecVar.U = true;
                }
            }
        }
    }
}
