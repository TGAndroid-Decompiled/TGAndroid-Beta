package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class zac extends rg9 {
    public final byte a;
    public final kbc b;

    public zac(kbc kbcVar, byte b) {
        this.a = b;
        this.b = kbcVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        kbc kbcVar = this.b;
        switch (b) {
            case 0:
                if (kbcVar.i()) {
                    kbcVar.j();
                    return;
                }
                return;
            default:
                if (kbcVar.i()) {
                    kbcVar.j();
                    return;
                }
                return;
        }
    }
}
