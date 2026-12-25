package defpackage;

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
public final class wic extends lo9 {
    public final byte a;
    public final gjc b;

    public wic(gjc gjcVar, byte b) {
        this.a = b;
        this.b = gjcVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ox3 ox3Var;
        byte b = this.a;
        gjc gjcVar = this.b;
        switch (b) {
            case 0:
                gjcVar.H0();
                return;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (ox3Var = gjcVar.l1) != null) {
                    ox3Var.f(i, i2);
                    gjcVar.G0();
                    return;
                }
                return;
        }
    }
}
