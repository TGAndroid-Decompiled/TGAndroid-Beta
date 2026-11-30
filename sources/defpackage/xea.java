package defpackage;

import android.app.Activity;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class xea extends e {
    @Override
    public final Context getContext() {
        return gl.X(LaunchActivity.H1);
    }

    @Override
    public final int getCurrentAccount() {
        return this.currentAccount;
    }

    @Override
    public final Activity getParentActivity() {
        Activity X = gl.X(a.b);
        if (X == null) {
            return LaunchActivity.H1;
        }
        return X;
    }
}
