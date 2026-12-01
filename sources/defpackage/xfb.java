package defpackage;

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;
public final class xfb extends e {
    public final byte a;
    public final rgb b;

    public xfb(rgb rgbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = rgbVar;
                super(null);
                this.currentAccount = rgbVar.c;
                return;
            default:
                this.b = rgbVar;
                return;
        }
    }

    @Override
    public final Activity getParentActivity() {
        byte b = this.a;
        rgb rgbVar = this.b;
        switch (b) {
            case 0:
                return rgbVar.b;
            default:
                return rgbVar.b;
        }
    }

    @Override
    public final vsb getResourceProvider() {
        byte b = this.a;
        rgb rgbVar = this.b;
        switch (b) {
            case 0:
                return new bv0(rgbVar.a, (byte) 8);
            default:
                return new bv0(rgbVar.a, (byte) 9);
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
