package defpackage;
public final class yq3 implements Runnable {
    public final boolean a;
    public final rq5 b;

    public yq3(int i, rq5 rq5Var) {
        this.a = i;
        this.b = rq5Var;
    }

    @Override
    public final void run() {
        this.b.run();
    }
}
