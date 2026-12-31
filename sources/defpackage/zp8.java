package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class zp8 extends hc9 {
    public final byte a;
    public final gq8 b;

    public zp8(gq8 gq8Var, byte b) {
        this.a = b;
        this.b = gq8Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        gq8 gq8Var = this.b;
        switch (b) {
            case 0:
                gq8Var.b.invalidate();
                gq8Var.y0();
                return;
            default:
                gq8Var.b.invalidate();
                gq8Var.y0();
                return;
        }
    }
}
