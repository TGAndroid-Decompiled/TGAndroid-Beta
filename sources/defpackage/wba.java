package defpackage;

import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class wba extends yba {
    public final TLRPC.User b;

    public wba(String str, TLRPC.User user) {
        super(str);
        this.b = user;
    }

    @Override
    public final String b() {
        return zfe.r(this.b);
    }

    @Override
    public final void c(e eVar) {
        TLRPC.User user = this.b;
        if (user.id == mfe.h(mfe.w0).e()) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            bundle.putBoolean("my_profile", true);
            eVar.presentFragment(new ProfileActivity(bundle, null));
            return;
        }
        eVar.presentFragment(ProfileActivity.m3(user.id));
    }

    @Override
    public final void d(ImageReceiver imageReceiver) {
        je0 je0Var = new je0((krd) null);
        TLRPC.User user = this.b;
        je0Var.q(user);
        imageReceiver.T(user, je0Var, null);
    }
}
