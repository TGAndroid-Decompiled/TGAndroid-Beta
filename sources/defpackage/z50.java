package defpackage;
public final class z50 extends Exception {
    public final int a;
    public final boolean b;
    public final dt4 c;

    public z50(int i, dt4 dt4Var, boolean z) {
        super(emb.j(i, "AudioTrack write failed: "));
        this.b = z;
        this.a = i;
        this.c = dt4Var;
    }
}
