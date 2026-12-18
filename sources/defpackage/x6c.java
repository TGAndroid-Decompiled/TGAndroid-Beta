package defpackage;

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;
public final class x6c extends b11 implements c6c {
    public int e;
    public final f0 f;

    public x6c(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.Ej));
    }

    @Override
    public final void updateColors() {
        a11 a11Var = this.d;
        if (a11Var != null) {
            try {
                int v0 = j6c.v0(null, j6c.Ej, false);
                if (v0 != this.e) {
                    this.e = v0;
                    a11Var.setOuterColor(v0);
                    a11Var.invalidate();
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }
}
