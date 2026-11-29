package defpackage;
public final class w40 extends Exception {
    public final int a;
    public final boolean b;
    public final np4 c;

    public w40(int i, np4 np4Var, boolean z) {
        super(mk9.k(i, "AudioTrack write failed: "));
        this.b = z;
        this.a = i;
        this.c = np4Var;
    }
}
