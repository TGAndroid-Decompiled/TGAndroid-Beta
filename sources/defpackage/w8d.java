package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;
public class w8d extends v8d {
    public w8d(d9d d9dVar, WindowInsets windowInsets) {
        super(d9dVar, windowInsets);
    }

    @Override
    public d9d a() {
        return d9d.h(null, this.c.consumeDisplayCutout());
    }

    @Override
    public dr3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new dr3(displayCutout);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w8d)) {
            return false;
        }
        w8d w8dVar = (w8d) obj;
        if (Objects.equals(this.c, w8dVar.c) && Objects.equals(this.g, w8dVar.g) && u8d.B(this.h, w8dVar.h)) {
            return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode();
    }
}
