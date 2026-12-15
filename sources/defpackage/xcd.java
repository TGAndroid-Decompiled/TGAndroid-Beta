package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;
public class xcd extends wcd {
    public xcd(edd eddVar, WindowInsets windowInsets) {
        super(eddVar, windowInsets);
    }

    @Override
    public edd a() {
        return edd.h(null, this.c.consumeDisplayCutout());
    }

    @Override
    public zr3 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new zr3(displayCutout);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xcd)) {
            return false;
        }
        xcd xcdVar = (xcd) obj;
        if (Objects.equals(this.c, xcdVar.c) && Objects.equals(this.g, xcdVar.g) && vcd.B(this.h, xcdVar.h)) {
            return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode();
    }
}
