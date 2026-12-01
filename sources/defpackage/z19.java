package defpackage;

import android.content.ClipboardManager;
import org.telegram.ui.ActionBar.e;
public final class z19 implements ClipboardManager.OnPrimaryClipChangedListener {
    public final byte a;
    public final e b;

    public z19(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final void onPrimaryClipChanged() {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                ((e29) eVar).b0();
                return;
            default:
                ((szc) eVar).j0(true);
                return;
        }
    }
}
