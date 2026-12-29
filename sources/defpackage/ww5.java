package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
public final class ww5 extends InputConnectionWrapper {
    public final yw5 a;

    public ww5(InputConnection inputConnection, yw5 yw5Var) {
        super(inputConnection, false);
        this.a = yw5Var;
    }

    @Override
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        nk4 nk4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            nk4Var = new nk4(new zw5(inputContentInfo));
        }
        if (this.a.b(nk4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
