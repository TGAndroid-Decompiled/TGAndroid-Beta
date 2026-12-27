package defpackage;
public final class wb4 extends xb4 {
    public final rwd c;

    public wb4(long j, rwd rwdVar) {
        super(j);
        this.c = rwdVar;
    }

    @Override
    public final void run() {
        this.c.run();
    }

    @Override
    public final String toString() {
        return super.toString() + this.c;
    }
}
