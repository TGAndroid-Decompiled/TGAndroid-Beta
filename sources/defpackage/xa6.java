package defpackage;
public final class xa6 {
    public final ua6 a;
    public final ajc b = new ajc(0.0f);
    public final ajc c = new ajc(0.0f);
    public final ajc d = new ajc(0.0f);
    public final ajc e = new ajc(0.0f);
    public final ajc f = new ajc(0.0f);
    public final ajc g = new ajc(0.0f);

    public xa6(ya6 ya6Var, ua6 ua6Var) {
        this.a = ua6Var;
    }

    public final void a(int i, boolean z) {
        float f = 0.0f;
        ajc ajcVar = this.c;
        ajc ajcVar2 = this.b;
        if (z) {
            ajcVar2.c = i;
            if (i > 0) {
                f = 1.0f;
            }
            ajcVar.c = f;
            return;
        }
        ajcVar2.d(i);
        if (i > 0) {
            f = 1.0f;
        }
        ajcVar.d(f);
    }
}
