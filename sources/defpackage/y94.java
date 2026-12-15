package defpackage;
public final class y94 {
    public boolean a;
    public ko8 b;
    public int c;
    public boolean d;
    public byte e;

    public y94(ko8 ko8Var) {
        this.b = ko8Var;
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
