package defpackage;
public final class vyb extends lx5 {
    public final StringBuilder e;

    public vyb() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override
    public final lx5 s() {
        lx5.t(this.e);
        return this;
    }

    @Override
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
