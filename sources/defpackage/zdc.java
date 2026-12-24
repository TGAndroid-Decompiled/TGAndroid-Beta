package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class zdc extends si9 {
    public final byte a;
    public final kec b;

    public zdc(kec kecVar, byte b) {
        this.a = b;
        this.b = kecVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        kec kecVar = this.b;
        switch (b) {
            case 0:
                if (kecVar.i()) {
                    kecVar.j();
                    return;
                }
                return;
            default:
                if (kecVar.i()) {
                    kecVar.j();
                    return;
                }
                return;
        }
    }
}
