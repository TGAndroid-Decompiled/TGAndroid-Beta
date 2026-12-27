package defpackage;
public final class x81 implements ea6 {
    public final byte a;
    public final a91 b;
    public final r81 c;

    public x81(a91 a91Var, r81 r81Var, byte b) {
        this.a = b;
        this.b = a91Var;
        this.c = r81Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        r81 r81Var = this.c;
        a91 a91Var = this.b;
        switch (b) {
            case 0:
                r81Var.b = i;
                a91Var.getMessagesController().n4.h(a91Var.e, a91Var.d);
                an.a4(a91Var.b);
                return;
            default:
                if (i == 4) {
                    a91Var.d.remove(r81Var);
                    a91Var.h0();
                } else {
                    r81Var.b = i;
                    an.a4(a91Var.b);
                }
                a91Var.getMessagesController().n4.h(a91Var.e, a91Var.d);
                return;
        }
    }
}
