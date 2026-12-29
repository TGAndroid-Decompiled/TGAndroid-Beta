package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class wu8 extends sh9 {
    public final byte a;
    public final dv8 b;

    public wu8(dv8 dv8Var, byte b) {
        this.a = b;
        this.b = dv8Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        dv8 dv8Var = this.b;
        switch (b) {
            case 0:
                dv8Var.b.invalidate();
                dv8Var.z0();
                return;
            default:
                dv8Var.b.invalidate();
                dv8Var.z0();
                return;
        }
    }
}
