package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class wa9 extends d6 {
    public final String a;
    public final za9 b;

    public wa9(za9 za9Var, String str) {
        this.b = za9Var;
        this.a = str;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        za9 za9Var = this.b;
        long j = za9Var.h;
        long j2 = za9Var.f;
        String str = this.a;
        if (i == -1) {
            if (!za9Var.n && za9Var.r) {
                i8 = ((e) za9Var).currentAccount;
                SharedPreferences.Editor edit = ep7.s1(i8).c4.edit();
                edit.putInt("notify2_" + str, 0).apply();
            }
        } else if (i == 1) {
            i2 = ((e) za9Var).currentAccount;
            SharedPreferences sharedPreferences = ep7.s1(i2).c4;
            SharedPreferences.Editor edit2 = sharedPreferences.edit();
            edit2.putBoolean("custom_" + str, true);
            i3 = ((e) za9Var).currentAccount;
            TLRPC.Dialog dialog = (TLRPC.Dialog) ep7.s1(i3).W.f(j2);
            if (za9Var.r) {
                edit2.putInt("notify2_" + str, 0);
                if (j == 0) {
                    i7 = ((e) za9Var).currentAccount;
                    sr7.a0(i7).J1(j2, 0L);
                    if (dialog != null) {
                        dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
                    }
                }
            } else {
                edit2.putInt("notify2_" + str, 2);
                if (j == 0) {
                    i4 = ((e) za9Var).currentAccount;
                    t38.n(i4).N(j2);
                    i5 = ((e) za9Var).currentAccount;
                    sr7.a0(i5).J1(j2, 1L);
                    if (dialog != null) {
                        TLRPC.TL_peerNotifySettings tL_peerNotifySettings = new TLRPC.TL_peerNotifySettings();
                        dialog.notify_settings = tL_peerNotifySettings;
                        tL_peerNotifySettings.mute_until = Integer.MAX_VALUE;
                    }
                }
            }
            edit2.apply();
            i6 = ((e) za9Var).currentAccount;
            t38.n(i6).c0(za9Var.f, za9Var.h, true);
            if (za9Var.s != null) {
                ?? obj = new Object();
                obj.d = j2;
                obj.b = true;
                int f = ny6.f("notify2_", str, sharedPreferences, 0);
                obj.c = f;
                if (f != 0) {
                    obj.a = ny6.f("notifyuntil_", str, sharedPreferences, 0);
                }
                za9Var.s.g(obj);
            }
        }
        za9Var.finishFragment();
    }
}
