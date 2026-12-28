package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;
public class zzf extends yzf {
    public zzf(g0g g0gVar, WindowInsets windowInsets) {
        super(g0gVar, windowInsets);
    }

    @Override
    public g0g a() {
        return g0g.h(null, this.c.consumeDisplayCutout());
    }

    @Override
    public rs3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new rs3(displayCutout);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzf)) {
            return false;
        }
        zzf zzfVar = (zzf) obj;
        if (Objects.equals(this.c, zzfVar.c) && Objects.equals(this.g, zzfVar.g) && xzf.B(this.h, zzfVar.h)) {
            return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode();
    }
}
