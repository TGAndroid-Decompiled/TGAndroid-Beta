package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class zcb extends kb9 {
    public final bdb a;

    public zcb(bdb bdbVar) {
        this.a = bdbVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        this.a.b.invalidate();
    }
}
