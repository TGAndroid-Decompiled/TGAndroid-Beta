package defpackage;
public final class z94 {
    public final sbc a;
    public final int[] b;

    public z94(sbc sbcVar, int... iArr) {
        if (iArr.length == 0) {
            zpd.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = sbcVar;
        this.b = iArr;
    }
}
