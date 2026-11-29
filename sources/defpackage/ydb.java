package defpackage;

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;
public final class ydb extends e {
    public final byte a;
    public final seb b;

    public ydb(seb sebVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = sebVar;
                super(null);
                this.currentAccount = sebVar.c;
                return;
            default:
                this.b = sebVar;
                return;
        }
    }

    @Override
    public final Activity getParentActivity() {
        byte b = this.a;
        seb sebVar = this.b;
        switch (b) {
            case 0:
                return sebVar.b;
            default:
                return sebVar.b;
        }
    }

    @Override
    public final wqb getResourceProvider() {
        byte b = this.a;
        seb sebVar = this.b;
        switch (b) {
            case 0:
                return new pv0(sebVar.a, (byte) 8);
            default:
                return new pv0(sebVar.a, (byte) 9);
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
