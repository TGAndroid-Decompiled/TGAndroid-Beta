package defpackage;
public class yde {
    public int a;
    public int b;
    public int c;

    public yde() {
        c();
    }

    public int a(gee geeVar, aee aeeVar, tde tdeVar, int i, boolean z) {
        return this.a - tdeVar.a(aeeVar, i);
    }

    public void b(int i, int i2) {
        this.a = Math.max(this.a, i);
        this.b = Math.max(this.b, i2);
    }

    public void c() {
        this.a = Integer.MIN_VALUE;
        this.b = Integer.MIN_VALUE;
        this.c = 2;
    }

    public int d(boolean z) {
        if (!z) {
            int i = this.c;
            tde tdeVar = gee.a0;
            if ((i & 2) != 0) {
                return 100000;
            }
        }
        return this.a + this.b;
    }
}
