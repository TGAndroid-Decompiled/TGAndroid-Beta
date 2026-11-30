package defpackage;
public final class xq3 implements tq3 {
    public long a;
    public long b;
    public final String c;
    public final yq3 d;

    public xq3(yq3 yq3Var, String str) {
        this.d = yq3Var;
        this.c = str;
    }

    @Override
    public final int getObserverTag() {
        return 0;
    }

    @Override
    public final void i(long j, long j2) {
        this.b = j;
        this.a = j2;
        this.d.b();
    }

    @Override
    public final void B(boolean z) {
    }

    @Override
    public final void M(String str) {
    }

    @Override
    public final void l(long j, long j2) {
    }
}
