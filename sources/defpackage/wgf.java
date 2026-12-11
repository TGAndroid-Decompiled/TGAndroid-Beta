package defpackage;
public abstract class wgf {
    public static int a(int i) {
        return (i >>> 1) ^ (-(i & 1));
    }
}
