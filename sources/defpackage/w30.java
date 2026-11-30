package defpackage;
public final class w30 extends Exception {
    public final int a;
    public final boolean b;
    public final np4 c;

    public w30(int i, np4 np4Var, boolean z) {
        super(jl9.j(i, "AudioTrack write failed: "));
        this.b = z;
        this.a = i;
        this.c = np4Var;
    }
}
