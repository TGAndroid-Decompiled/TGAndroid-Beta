package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class y59 extends d6 {
    public final String a;
    public final b69 b;

    public y59(b69 b69Var, String str) {
        this.b = b69Var;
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
        b69 b69Var = this.b;
        long j = b69Var.h;
        long j2 = b69Var.f;
        String str = this.a;
        if (i == -1) {
            if (!b69Var.n && b69Var.r) {
                i8 = ((e) b69Var).currentAccount;
                SharedPreferences.Editor edit = pk7.u1(i8).Z3.edit();
                edit.putInt("notify2_" + str, 0).apply();
            }
        } else if (i == 1) {
            i2 = ((e) b69Var).currentAccount;
            SharedPreferences sharedPreferences = pk7.u1(i2).Z3;
            SharedPreferences.Editor edit2 = sharedPreferences.edit();
            edit2.putBoolean("custom_" + str, true);
            i3 = ((e) b69Var).currentAccount;
            TLRPC.Dialog dialog = (TLRPC.Dialog) pk7.u1(i3).T.f(j2);
            if (b69Var.r) {
                edit2.putInt("notify2_" + str, 0);
                if (j == 0) {
                    i7 = ((e) b69Var).currentAccount;
                    en7.a0(i7).J1(j2, 0L);
                    if (dialog != null) {
                        dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
                    }
                }
            } else {
                edit2.putInt("notify2_" + str, 2);
                if (j == 0) {
                    i4 = ((e) b69Var).currentAccount;
                    vy7.n(i4).N(j2);
                    i5 = ((e) b69Var).currentAccount;
                    en7.a0(i5).J1(j2, 1L);
                    if (dialog != null) {
                        TLRPC.TL_peerNotifySettings tL_peerNotifySettings = new TLRPC.TL_peerNotifySettings();
                        dialog.notify_settings = tL_peerNotifySettings;
                        tL_peerNotifySettings.mute_until = Integer.MAX_VALUE;
                    }
                }
            }
            edit2.apply();
            i6 = ((e) b69Var).currentAccount;
            vy7.n(i6).c0(b69Var.f, b69Var.h, true);
            if (b69Var.s != null) {
                ?? obj = new Object();
                obj.d = j2;
                obj.b = true;
                int g = j47.g("notify2_", str, sharedPreferences, 0);
                obj.c = g;
                if (g != 0) {
                    obj.a = j47.g("notifyuntil_", str, sharedPreferences, 0);
                }
                b69Var.s.b(obj);
            }
        }
        b69Var.finishFragment();
    }
}
