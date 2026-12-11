package defpackage;
public final class ws3 implements ss3 {
    public long a;
    public long b;
    public final String c;
    public final xs3 d;

    public ws3(xs3 xs3Var, String str) {
        this.d = xs3Var;
        this.c = str;
    }

    @Override
    public final int getObserverTag() {
        return 0;
    }

    @Override
    public final void h(long j, long j2) {
        this.b = j;
        this.a = j2;
        this.d.b();
    }

    @Override
    public final void C(boolean z) {
    }

    @Override
    public final void O(String str) {
    }

    @Override
    public final void m(long j, long j2) {
    }
}
