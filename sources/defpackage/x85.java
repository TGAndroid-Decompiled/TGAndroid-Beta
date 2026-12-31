package defpackage;
public final class x85 implements Runnable {
    public final byte a;
    public final i75 b;
    public final String c;

    public x85(i75 i75Var, String str, byte b) {
        this.a = b;
        this.b = i75Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        i75 i75Var = this.b;
        switch (b) {
            case 0:
                i75Var.a(str);
                return;
            default:
                i75Var.a(str);
                return;
        }
    }
}
