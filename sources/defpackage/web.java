package defpackage;

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;
public final class web extends e {
    public final byte a;
    public final qfb b;

    public web(qfb qfbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = qfbVar;
                super(null);
                this.currentAccount = qfbVar.c;
                return;
            default:
                this.b = qfbVar;
                return;
        }
    }

    @Override
    public final Activity getParentActivity() {
        byte b = this.a;
        qfb qfbVar = this.b;
        switch (b) {
            case 0:
                return qfbVar.b;
            default:
                return qfbVar.b;
        }
    }

    @Override
    public final trb getResourceProvider() {
        byte b = this.a;
        qfb qfbVar = this.b;
        switch (b) {
            case 0:
                return new pu0(qfbVar.a, (byte) 8);
            default:
                return new pu0(qfbVar.a, (byte) 9);
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        byte b = this.a;
        return false;
    }

    @Override
    public final boolean presentFragment(e eVar) {
        switch (this.a) {
            case 0:
                this.b.T();
                return false;
            default:
                return super.presentFragment(eVar);
        }
    }

    @Override
    public final Dialog showDialog(Dialog dialog) {
        switch (this.a) {
            case 1:
                dialog.show();
                return dialog;
            default:
                return super.showDialog(dialog);
        }
    }
}
