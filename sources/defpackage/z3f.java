package defpackage;
public final class z3f implements Runnable {
    public final byte a;
    public final a4f b;
    public final String c;

    public z3f(a4f a4fVar, String str, byte b) {
        this.a = b;
        this.b = a4fVar;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        a4f a4fVar = this.b;
        switch (b) {
            case 0:
                a4fVar.l0(str);
                return;
            default:
                if (str.equals(a4fVar.f) && !a4fVar.isFinishing()) {
                    a4fVar.finishFragment();
                    return;
                }
                return;
        }
    }
}
