package defpackage;
public final class yc4 {
    public long a;
    public int b;
    public final long c;
    public final long d;
    public final int e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final xc4 j;

    public yc4(long j, int i, long j2, float f, float f2, float f3, float f4, xc4 xc4Var) {
        this.c = j;
        this.e = i;
        this.d = j2;
        this.f = f;
        this.g = f2;
        this.h = f3;
        this.i = f4;
        this.j = xc4Var;
    }

    public final String a() {
        Object valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(this.c);
        sb.append(":");
        long j = this.d;
        if (j != 0) {
            valueOf = x07.n(j, "g");
        } else {
            valueOf = Integer.valueOf(this.e);
        }
        sb.append(valueOf);
        return sb.toString();
    }
}
