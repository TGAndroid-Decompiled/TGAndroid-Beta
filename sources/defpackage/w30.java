package defpackage;
public final class w30 extends Exception {
    public final int a;
    public final boolean b;
    public final ip4 c;

    public w30(int i, ip4 ip4Var, boolean z) {
        super(ck9.k(i, "AudioTrack write failed: "));
        this.b = z;
        this.a = i;
        this.c = ip4Var;
    }
}
