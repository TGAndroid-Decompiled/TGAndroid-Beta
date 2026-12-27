package defpackage;

import android.content.ClipboardManager;
import org.telegram.ui.ActionBar.e;
public final class ze9 implements ClipboardManager.OnPrimaryClipChangedListener {
    public final byte a;
    public final e b;

    public ze9(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final void onPrimaryClipChanged() {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                ((df9) eVar).k0();
                return;
            default:
                ((k1f) eVar).s0(true);
                return;
        }
    }
}
