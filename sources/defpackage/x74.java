package defpackage;
public final class x74 extends y74 {
    public final n2c c;

    public x74(long j, n2c n2cVar) {
        super(j);
        this.c = n2cVar;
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
