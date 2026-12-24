package defpackage;
public final class z94 {
    public final sec a;
    public final int[] b;

    public z94(sec secVar, int... iArr) {
        if (iArr.length == 0) {
            rtd.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = secVar;
        this.b = iArr;
    }
}
