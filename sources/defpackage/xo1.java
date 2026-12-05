package defpackage;
public final class xo1 implements yjc {
    public final byte a;
    public final bw1 b;
    public final String c;
    public final sv0 d;

    public xo1(byte b, sv0 sv0Var, bw1 bw1Var, String str) {
        this.a = b;
        this.b = bw1Var;
        this.c = str;
        this.d = sv0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        sv0 sv0Var = this.d;
        String str = this.c;
        bw1 bw1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        bw1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        bw1Var.getMessagesController().m(str, true);
                    }
                    sv0Var.run();
                    l11.o(bw1Var.getParentActivity(), str, false, null);
                    return;
                }
                return;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        bw1Var.getMessagesController().m(str, false);
                    }
                    sv0Var.run();
                    bw1Var.getParentActivity();
                    l11.p(str);
                    return;
                }
                return;
        }
    }
}
