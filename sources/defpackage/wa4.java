package defpackage;
public final class wa4 extends xa4 {
    public final ibc c;

    public wa4(long j, ibc ibcVar) {
        super(j);
        this.c = ibcVar;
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
