package defpackage;

import android.content.ClipboardManager;
import org.telegram.ui.ActionBar.e;
public final class z59 implements ClipboardManager.OnPrimaryClipChangedListener {
    public final byte a;
    public final e b;

    public z59(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final void onPrimaryClipChanged() {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                ((d69) eVar).k0();
                return;
            default:
                ((wrf) eVar).s0(true);
                return;
        }
    }
}
