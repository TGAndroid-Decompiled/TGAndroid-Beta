package defpackage;
public final class x0b implements Runnable {
    public final byte a;
    public final d3b b;

    public x0b(d3b d3bVar, byte b) {
        this.a = b;
        this.b = d3bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d3b d3bVar = this.b;
        switch (b) {
            case 0:
                d3bVar.X1();
                return;
            case 1:
                d3bVar.onBackPressed();
                return;
            default:
                new jj5(d3bVar.getContext()).show();
                return;
        }
    }
}
