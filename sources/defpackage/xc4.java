package defpackage;
public final class xc4 {
    public long a;
    public int b;
    public final long c;
    public final long d;
    public final int e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final wc4 j;

    public xc4(long j, int i, long j2, float f, float f2, float f3, float f4, wc4 wc4Var) {
        this.c = j;
        this.e = i;
        this.d = j2;
        this.f = f;
        this.g = f2;
        this.h = f3;
        this.i = f4;
        this.j = wc4Var;
    }

    public final String a() {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(this.c);
        sb.append(":");
        long j = this.d;
        if (j != 0) {
            valueOf = my6.n(j, "g");
        } else {
            valueOf = Integer.valueOf(this.e);
        }
        sb.append(valueOf);
        return sb.toString();
    }
}
