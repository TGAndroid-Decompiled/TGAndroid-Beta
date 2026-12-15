package defpackage;
public final class z74 extends a84 {
    public final v2c c;

    public z74(long j, v2c v2cVar) {
        super(j);
        this.c = v2cVar;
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
