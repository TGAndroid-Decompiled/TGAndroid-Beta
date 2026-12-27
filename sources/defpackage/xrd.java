package defpackage;

import android.content.Intent;
import org.telegram.ui.ThemeActivity;
public final class xrd implements zn9, ve {
    public final byte a;
    public final ThemeActivity b;

    public xrd(ThemeActivity themeActivity, byte b) {
        this.a = b;
        this.b = themeActivity;
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        ThemeActivity themeActivity = this.b;
        switch (b) {
            case 1:
                dl.T(themeActivity, 0, null, null);
                return;
            default:
                if (themeActivity.getParentActivity() != null) {
                    try {
                        themeActivity.getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final int run() {
        return this.b.I0();
    }
}
