package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class xlc extends lp9 {
    public final byte a;
    public final imc b;

    public xlc(imc imcVar, byte b) {
        this.a = b;
        this.b = imcVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        imc imcVar = this.b;
        switch (b) {
            case 0:
                if (imcVar.i()) {
                    imcVar.j();
                    return;
                }
                return;
            default:
                if (imcVar.i()) {
                    imcVar.j();
                    return;
                }
                return;
        }
    }
}
