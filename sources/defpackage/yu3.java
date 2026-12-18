package defpackage;
public final class yu3 extends x1 {
    public final byte a;
    public final hm0 b;

    public yu3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new bv6();
                return;
            default:
                this.b = new bv6();
                return;
        }
    }

    @Override
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override
    public final boolean b(hm0 hm0Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(hm0Var);
        }
    }

    @Override
    public final hm0 e() {
        byte b = this.a;
        hm0 hm0Var = this.b;
        switch (b) {
            case 0:
                return (xu3) hm0Var;
            default:
                return (s5c) hm0Var;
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
    public final fo2 h(bv3 bv3Var) {
        switch (this.a) {
            case 0:
                return fo2.a(bv3Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}
