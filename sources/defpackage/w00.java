package defpackage;
public final class w00 extends Exception {
    public final int a;
    public final boolean b;

    public w00(int i, boolean z) {
        super(jm9.j(i, "AudioOutput write failed: "));
        this.b = z;
        this.a = i;
    }
}
