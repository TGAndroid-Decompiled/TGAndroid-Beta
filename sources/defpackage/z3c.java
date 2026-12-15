package defpackage;
public final class z3c extends v06 {
    public final StringBuilder e;

    public z3c() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override
    public final v06 s() {
        v06.t(this.e);
        return this;
    }

    @Override
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
