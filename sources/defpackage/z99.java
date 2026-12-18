package defpackage;

import android.content.Context;
public final class z99 extends pcb {
    public final byte D3;
    public final aa9 E3;

    public z99(aa9 aa9Var, Context context, int i, long j, f6c f6cVar, byte b) {
        super(context, i, j, f6cVar, null);
        this.D3 = b;
        this.E3 = aa9Var;
    }

    @Override
    public final d51 j() {
        byte b = this.D3;
        aa9 aa9Var = this.E3;
        switch (b) {
            case 0:
                return d51.b0(aa9Var.a.a);
            case 1:
                return d51.b0(aa9Var.a.a);
            default:
                return d51.b0(aa9Var.a.a);
        }
    }
}
