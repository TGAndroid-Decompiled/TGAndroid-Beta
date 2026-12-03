package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
public final class zt5 extends InputConnectionWrapper {
    public final bu5 a;

    public zt5(InputConnection inputConnection, bu5 bu5Var) {
        super(inputConnection, false);
        this.a = bu5Var;
    }

    @Override
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        do4 do4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            do4Var = new do4(new cu5(inputContentInfo), (byte) 8);
        }
        if (this.a.a(do4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
