package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
public final class xt5 extends InputConnectionWrapper {
    public final zt5 a;

    public xt5(InputConnection inputConnection, zt5 zt5Var) {
        super(inputConnection, false);
        this.a = zt5Var;
    }

    @Override
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        bo4 bo4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            bo4Var = new bo4(new au5(inputContentInfo), (byte) 8);
        }
        if (this.a.a(bo4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
