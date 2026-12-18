package defpackage;

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;
public final class xsb extends e {
    public final byte a;
    public final qtb b;

    public xsb(qtb qtbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = qtbVar;
                super(null);
                this.currentAccount = qtbVar.c;
                return;
            default:
                this.b = qtbVar;
                return;
        }
    }

    @Override
    public final Activity getParentActivity() {
        byte b = this.a;
        qtb qtbVar = this.b;
        switch (b) {
            case 0:
                return qtbVar.b;
            default:
                return qtbVar.b;
        }
    }

    @Override
    public final f6c getResourceProvider() {
        byte b = this.a;
        qtb qtbVar = this.b;
        switch (b) {
            case 0:
                return new mw0(qtbVar.a, (byte) 8);
            default:
                return new mw0(qtbVar.a, (byte) 9);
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
