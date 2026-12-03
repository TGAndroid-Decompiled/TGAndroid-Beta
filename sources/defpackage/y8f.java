package defpackage;
public abstract class y8f {
    public static byte a(long j) {
        boolean z;
        if ((j >> 8) == 0) {
            z = true;
        } else {
            z = false;
        }
        v2f.d(j, "out of range: %s", z);
        return (byte) j;
    }
}
