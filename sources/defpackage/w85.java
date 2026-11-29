package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class w85 extends na9 {
    public final db5 a;

    public w85(db5 db5Var) {
        this.a = db5Var;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        db5 db5Var = this.a;
        db5Var.b.invalidate();
        db5Var.T3.invalidate();
    }
}
