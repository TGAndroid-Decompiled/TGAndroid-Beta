package defpackage;
public final class wre extends k16 {
    public final StringBuilder e;

    public wre() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override
    public final k16 s() {
        k16.t(this.e);
        return this;
    }

    @Override
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
