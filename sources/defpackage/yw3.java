package defpackage;

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class yw3 extends kh9 {
    public final xw3[] a = new xw3[4];
    public final ArrayList b = new ArrayList();

    @Override
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        xw3[] xw3VarArr = this.a;
        xw3 xw3Var = xw3VarArr[i];
        if (xw3Var != null) {
            xw3Var.c.removeCallbacks(xw3Var.d);
            if (xw3Var.e) {
                xw3Var.e = false;
                ww3 ww3Var = xw3Var.b;
                if (ww3Var != null) {
                    ww3Var.a(xw3Var.a, false);
                }
            }
            xw3Var.f = true;
        }
        xw3 xw3Var2 = new xw3(recyclerView, i, new ww3(this, (byte) 0));
        xw3VarArr[i] = xw3Var2;
        return xw3Var2;
    }

    public final float b(int i) {
        xw3 xw3Var = this.a[i];
        if (Build.VERSION.SDK_INT >= 31 && xw3Var != null && !xw3Var.isFinished()) {
            return xw3Var.getDistance();
        }
        return 0.0f;
    }
}
