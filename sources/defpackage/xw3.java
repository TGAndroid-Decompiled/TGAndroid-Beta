package defpackage;

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class xw3 extends sf9 {
    public final ww3[] a = new ww3[4];
    public final ArrayList b = new ArrayList();

    @Override
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        ww3[] ww3VarArr = this.a;
        ww3 ww3Var = ww3VarArr[i];
        if (ww3Var != null) {
            ww3Var.c.removeCallbacks(ww3Var.d);
            if (ww3Var.e) {
                ww3Var.e = false;
                vw3 vw3Var = ww3Var.b;
                if (vw3Var != null) {
                    vw3Var.a(ww3Var.a, false);
                }
            }
            ww3Var.f = true;
        }
        ww3 ww3Var2 = new ww3(recyclerView, i, new vw3(this, (byte) 0));
        ww3VarArr[i] = ww3Var2;
        return ww3Var2;
    }

    public final float b(int i) {
        ww3 ww3Var = this.a[i];
        if (Build.VERSION.SDK_INT >= 31 && ww3Var != null && !ww3Var.isFinished()) {
            return ww3Var.getDistance();
        }
        return 0.0f;
    }
}
