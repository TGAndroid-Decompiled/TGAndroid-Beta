package defpackage;
public final class y61 implements h16 {
    public final byte a;
    public final b71 b;
    public final s61 c;

    public y61(b71 b71Var, s61 s61Var, byte b) {
        this.a = b;
        this.b = b71Var;
        this.c = s61Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        s61 s61Var = this.c;
        b71 b71Var = this.b;
        switch (b) {
            case 0:
                s61Var.b = i;
                b71Var.getMessagesController().i4.h(b71Var.e, b71Var.d);
                ol.W3(b71Var.b);
                return;
            default:
                if (i == 4) {
                    b71Var.d.remove(s61Var);
                    b71Var.Z();
                } else {
                    s61Var.b = i;
                    ol.W3(b71Var.b);
                }
                b71Var.getMessagesController().i4.h(b71Var.e, b71Var.d);
                return;
        }
    }
}
