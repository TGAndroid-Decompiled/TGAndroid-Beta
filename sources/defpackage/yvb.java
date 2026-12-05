package defpackage;

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;
public final class yvb extends b01 implements evb {
    public int e;
    public final f0 f;

    public yvb(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.Mj));
    }

    @Override
    public final void updateColors() {
        a01 a01Var = this.d;
        if (a01Var != null) {
            try {
                int w0 = lvb.w0(null, lvb.Mj, false);
                if (w0 != this.e) {
                    this.e = w0;
                    a01Var.setOuterColor(w0);
                    a01Var.invalidate();
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }
}
