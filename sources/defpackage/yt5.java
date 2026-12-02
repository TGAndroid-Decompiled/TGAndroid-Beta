package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
public final class yt5 extends InputConnectionWrapper {
    public final au5 a;

    public yt5(InputConnection inputConnection, au5 au5Var) {
        super(inputConnection, false);
        this.a = au5Var;
    }

    @Override
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        co4 co4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            co4Var = new co4(new bu5(inputContentInfo), (byte) 8);
        }
        if (this.a.a(co4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
