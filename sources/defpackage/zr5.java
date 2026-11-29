package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
public final class zr5 extends InputConnectionWrapper {
    public final bs5 a;

    public zr5(InputConnection inputConnection, bs5 bs5Var) {
        super(inputConnection, false);
        this.a = bs5Var;
    }

    @Override
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        dj4 dj4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            dj4Var = new dj4(new cs5(inputContentInfo), (byte) 8);
        }
        if (this.a.b(dj4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
