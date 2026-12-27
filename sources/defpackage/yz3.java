package defpackage;

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class yz3 extends xo9 {
    public final xz3[] a = new xz3[4];
    public final ArrayList b = new ArrayList();

    @Override
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        xz3[] xz3VarArr = this.a;
        xz3 xz3Var = xz3VarArr[i];
        if (xz3Var != null) {
            xz3Var.c.removeCallbacks(xz3Var.d);
            if (xz3Var.e) {
                xz3Var.e = false;
                wz3 wz3Var = xz3Var.b;
                if (wz3Var != null) {
                    wz3Var.a(xz3Var.a, false);
                }
            }
            xz3Var.f = true;
        }
        xz3 xz3Var2 = new xz3(recyclerView, i, new wz3(this, (byte) 0));
        xz3VarArr[i] = xz3Var2;
        return xz3Var2;
    }

    public final float b(int i) {
        xz3 xz3Var = this.a[i];
        if (Build.VERSION.SDK_INT >= 31 && xz3Var != null && !xz3Var.isFinished()) {
            return xz3Var.getDistance();
        }
        return 0.0f;
    }
}
