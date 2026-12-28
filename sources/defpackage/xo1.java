package defpackage;
public final class xo1 implements w7f {
    public final byte a;
    public final yv1 b;
    public final String c;
    public final fx0 d;

    public xo1(byte b, fx0 fx0Var, yv1 yv1Var, String str) {
        this.a = b;
        this.b = yv1Var;
        this.c = str;
        this.d = fx0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        fx0 fx0Var = this.d;
        String str = this.c;
        yv1 yv1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        yv1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        yv1Var.getMessagesController().m(str, false);
                    }
                    fx0Var.run();
                    yv1Var.getParentActivity();
                    e21.p(str);
                    return;
                }
                return;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        yv1Var.getMessagesController().m(str, true);
                    }
                    fx0Var.run();
                    e21.o(yv1Var.getParentActivity(), str, false, null);
                    return;
                }
                return;
        }
    }
}
