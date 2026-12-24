package defpackage;
public final class x74 extends y74 {
    public final p5c c;

    public x74(long j, p5c p5cVar) {
        super(j);
        this.c = p5cVar;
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
