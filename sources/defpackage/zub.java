package defpackage;

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;
public final class zub extends e {
    public final byte a;
    public final svb b;

    public zub(svb svbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = svbVar;
                super(null);
                this.currentAccount = svbVar.c;
                return;
            default:
                this.b = svbVar;
                return;
        }
    }

    @Override
    public final Activity getParentActivity() {
        byte b = this.a;
        svb svbVar = this.b;
        switch (b) {
            case 0:
                return svbVar.b;
            default:
                return svbVar.b;
        }
    }

    @Override
    public final h8c getResourceProvider() {
        byte b = this.a;
        svb svbVar = this.b;
        switch (b) {
            case 0:
                return new lx0(svbVar.a, (byte) 8);
            default:
                return new lx0(svbVar.a, (byte) 9);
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
