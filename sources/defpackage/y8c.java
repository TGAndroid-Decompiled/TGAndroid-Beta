package defpackage;

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;
public final class y8c extends b21 implements e8c {
    public int e;
    public final f0 f;

    public y8c(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.Ej));
    }

    @Override
    public final void updateColors() {
        a21 a21Var = this.d;
        if (a21Var != null) {
            try {
                int v0 = l8c.v0(null, l8c.Ej, false);
                if (v0 != this.e) {
                    this.e = v0;
                    a21Var.setOuterColor(v0);
                    a21Var.invalidate();
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }
}
