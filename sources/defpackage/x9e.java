package defpackage;
public final class x9e implements a6b {
    public int a;
    public boolean b;
    public final y9e c;

    public x9e(y9e y9eVar) {
        this.c = y9eVar;
    }

    @Override
    public final void Q(int i, boolean z) {
        if (this.a != i || this.b != z) {
            this.a = i;
            this.b = z;
            if (i > an.M(20.0f)) {
                y9e y9eVar = this.c;
                if (!y9eVar.b0) {
                    y9eVar.i0.s0 = false;
                    y9eVar.b0 = true;
                }
            }
        }
    }
}
