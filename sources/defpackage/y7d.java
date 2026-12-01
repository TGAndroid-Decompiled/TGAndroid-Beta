package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;
public class y7d extends x7d {
    public y7d(f8d f8dVar, WindowInsets windowInsets) {
        super(f8dVar, windowInsets);
    }

    @Override
    public f8d a() {
        return f8d.h(null, this.c.consumeDisplayCutout());
    }

    @Override
    public iq3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new iq3(displayCutout);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y7d)) {
            return false;
        }
        y7d y7dVar = (y7d) obj;
        if (Objects.equals(this.c, y7dVar.c) && Objects.equals(this.g, y7dVar.g) && w7d.B(this.h, y7dVar.h)) {
            return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode();
    }
}
