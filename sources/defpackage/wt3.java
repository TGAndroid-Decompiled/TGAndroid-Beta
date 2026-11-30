package defpackage;

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class wt3 extends bb9 {
    public final vt3[] a = new vt3[4];
    public final ArrayList b = new ArrayList();

    @Override
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        vt3 vt3Var = new vt3(recyclerView, i, new ut3(this, (byte) 0));
        this.a[i] = vt3Var;
        return vt3Var;
    }

    public final float b(int i) {
        vt3 vt3Var = this.a[i];
        if (Build.VERSION.SDK_INT >= 31 && vt3Var != null && !vt3Var.isFinished()) {
            return vt3Var.getDistance();
        }
        return 0.0f;
    }
}
