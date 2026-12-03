package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class x6c extends ed9 {
    public final byte a;
    public final i7c b;

    public x6c(i7c i7cVar, byte b) {
        this.a = b;
        this.b = i7cVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        i7c i7cVar = this.b;
        switch (b) {
            case 0:
                if (i7cVar.i()) {
                    i7cVar.j();
                    return;
                }
                return;
            default:
                if (i7cVar.i()) {
                    i7cVar.j();
                    return;
                }
                return;
        }
    }
}
