package defpackage;
public final class zv3 extends x1 {
    public final byte a;
    public final en0 b;

    public zv3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new ew6();
                return;
            default:
                this.b = new ew6();
                return;
        }
    }

    @Override
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override
    public final boolean b(en0 en0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(en0Var);
        }
    }

    @Override
    public final en0 e() {
        byte b = this.a;
        en0 en0Var = this.b;
        switch (b) {
            case 0:
                return (yv3) en0Var;
            default:
                return (yqd) en0Var;
        }
    }

    @Override
    public final boolean f() {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.f();
        }
    }

    @Override
    public final zo2 h(cw3 cw3Var) {
        switch (this.a) {
            case 0:
                return zo2.a(cw3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}
