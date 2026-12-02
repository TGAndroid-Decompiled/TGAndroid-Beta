package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class y6c extends fd9 {
    public final byte a;
    public final j7c b;

    public y6c(j7c j7cVar, byte b) {
        this.a = b;
        this.b = j7cVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        j7c j7cVar = this.b;
        switch (b) {
            case 0:
                if (j7cVar.i()) {
                    j7cVar.j();
                    return;
                }
                return;
            default:
                if (j7cVar.i()) {
                    j7cVar.j();
                    return;
                }
                return;
        }
    }
}
