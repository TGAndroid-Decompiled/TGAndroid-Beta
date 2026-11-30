package defpackage;

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
public final class y1c extends da9 {
    public final byte a;
    public final k2c b;

    public y1c(k2c k2cVar, byte b) {
        this.a = b;
        this.b = k2cVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        dr3 dr3Var;
        byte b = this.a;
        k2c k2cVar = this.b;
        switch (b) {
            case 0:
                k2cVar.y0();
                return;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (dr3Var = k2cVar.i1) != null) {
                    dr3Var.f(i, i2);
                    k2cVar.x0();
                    return;
                }
                return;
        }
    }
}
