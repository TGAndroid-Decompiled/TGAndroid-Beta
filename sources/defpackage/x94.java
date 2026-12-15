package defpackage;
public final class x94 {
    public boolean a;
    public ho8 b;
    public int c;
    public boolean d;
    public byte e;

    public x94(ho8 ho8Var) {
        this.b = ho8Var;
    }

    public final void a(int i) {
        boolean z;
        boolean z2 = this.a;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        this.a = z2 | z;
        this.c += i;
    }
}
