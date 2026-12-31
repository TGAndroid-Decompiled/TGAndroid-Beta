package defpackage;
public final class yea implements Runnable {
    public final byte a;
    public final jfa b;

    public yea(jfa jfaVar, byte b) {
        this.a = b;
        this.b = jfaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jfa jfaVar = this.b;
        switch (b) {
            case 0:
                jfaVar.j0();
                return;
            case 1:
                j4h.u(jfaVar.getParentActivity(), rf6.M0(2131752077, null));
                return;
            default:
                jfaVar.c.j3.O(true);
                return;
        }
    }
}
