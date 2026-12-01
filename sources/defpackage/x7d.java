package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;
public class x7d extends w7d {
    public x7d(e8d e8dVar, WindowInsets windowInsets) {
        super(e8dVar, windowInsets);
    }

    @Override
    public e8d a() {
        return e8d.h(null, this.c.consumeDisplayCutout());
    }

    @Override
    public jq3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new jq3(displayCutout);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x7d)) {
            return false;
        }
        x7d x7dVar = (x7d) obj;
        if (Objects.equals(this.c, x7dVar.c) && Objects.equals(this.g, x7dVar.g) && v7d.B(this.h, x7dVar.h)) {
            return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode();
    }
}
