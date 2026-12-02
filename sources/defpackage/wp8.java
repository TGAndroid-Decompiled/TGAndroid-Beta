package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class wp8 extends fd9 {
    public final byte a;
    public final dq8 b;

    public wp8(dq8 dq8Var, byte b) {
        this.a = b;
        this.b = dq8Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        dq8 dq8Var = this.b;
        switch (b) {
            case 0:
                dq8Var.b.invalidate();
                dq8Var.y0();
                return;
            default:
                dq8Var.b.invalidate();
                dq8Var.y0();
                return;
        }
    }
}
