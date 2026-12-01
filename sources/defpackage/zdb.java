package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class zdb extends lc9 {
    public final beb a;

    public zdb(beb bebVar) {
        this.a = bebVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        this.a.b.invalidate();
    }
}
