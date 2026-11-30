package defpackage;
public final class wp3 extends y1 {
    public final byte a;
    public final hk0 b;

    public wp3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new hl6();
                return;
            default:
                this.b = new hl6();
                return;
        }
    }

    @Override
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override
    public final boolean b(hk0 hk0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(hk0Var);
        }
    }

    @Override
    public final hk0 e() {
        byte b = this.a;
        hk0 hk0Var = this.b;
        switch (b) {
            case 0:
                return (vp3) hk0Var;
            default:
                return (grb) hk0Var;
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
    public final al2 h(zp3 zp3Var) {
        switch (this.a) {
            case 0:
                return al2.a(zp3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}
