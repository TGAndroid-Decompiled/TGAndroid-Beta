package defpackage;
public final class zt2 extends vt2 {
    public float d;

    public final au2 u(ju2 ju2Var) {
        boolean z;
        float f = this.d;
        if (f >= -3.4028235E38f && f <= Float.MAX_VALUE) {
            z = true;
        } else {
            z = false;
        }
        r(z, Float.valueOf(f));
        au2 au2Var = new au2(s(), this.a, this.d);
        q(ju2Var, au2Var);
        return au2Var;
    }
}
