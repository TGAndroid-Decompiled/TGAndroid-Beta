package defpackage;
public final class yf implements cv7 {
    public final byte a;
    public final ev7 b;
    public final ev7 c;
    public final ev7 d;

    public yf(ev7 ev7Var, ev7 ev7Var2, ev7 ev7Var3, byte b) {
        this.a = b;
        this.b = ev7Var;
        this.c = ev7Var2;
        this.d = ev7Var3;
    }

    @Override
    public final void e(ev7 ev7Var, int i) {
        byte b = this.a;
        ev7 ev7Var2 = this.d;
        ev7 ev7Var3 = this.c;
        ev7 ev7Var4 = this.b;
        switch (b) {
            case 0:
                qj.v0(ev7Var4, ev7Var3, ev7Var2);
                return;
            case 1:
                qj.v0(ev7Var4, ev7Var3, ev7Var2);
                return;
            default:
                qj.b(ev7Var4, ev7Var3, ev7Var2);
                return;
        }
    }
}
