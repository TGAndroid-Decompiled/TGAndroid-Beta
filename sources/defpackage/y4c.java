package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class y4c extends kb9 {
    public final byte a;
    public final j5c b;

    public y4c(j5c j5cVar, byte b) {
        this.a = b;
        this.b = j5cVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        j5c j5cVar = this.b;
        switch (b) {
            case 0:
                if (j5cVar.i()) {
                    j5cVar.j();
                    return;
                }
                return;
            default:
                if (j5cVar.i()) {
                    j5cVar.j();
                    return;
                }
                return;
        }
    }
}
