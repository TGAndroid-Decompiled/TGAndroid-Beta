package defpackage;
public final class zr9 {
    public final byte a;
    public final wm8 b;

    public zr9(wm8 wm8Var, byte b) {
        this.a = b;
        this.b = wm8Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        wm8 wm8Var = this.b;
        switch (b) {
            case 0:
                ((cu9) wm8Var.b).i.post(new st9(wm8Var, exc, (byte) 0));
                return;
            default:
                ((cu9) wm8Var.b).i.post(new st9(wm8Var, exc, (byte) 1));
                return;
        }
    }
}
