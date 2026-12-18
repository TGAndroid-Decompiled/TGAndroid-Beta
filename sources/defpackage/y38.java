package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class y38 implements tf2 {
    public final long a;
    public final boolean b;
    public final g48 c;
    public final boolean d;
    public final int e;
    public final ArrayList f;
    public final NotificationsCustomSettingsActivity h;

    public y38(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, long j, boolean z, g48 g48Var, boolean z2, int i, ArrayList arrayList) {
        this.h = notificationsCustomSettingsActivity;
        this.a = j;
        this.b = z;
        this.c = g48Var;
        this.d = z2;
        this.e = i;
        this.f = arrayList;
    }

    @Override
    public final void B(int i) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        if (i == 0) {
            if (notificationsCustomSettingsActivity.getMessagesController().p2(this.a, 0L, null)) {
                q();
            }
            if (d51.a(notificationsCustomSettingsActivity)) {
                d51.z(notificationsCustomSettingsActivity, 4, i, notificationsCustomSettingsActivity.getResourceProvider()).j();
            }
        } else {
            notificationsCustomSettingsActivity.getNotificationsController().H(this.a, i, 0L);
            if (d51.a(notificationsCustomSettingsActivity)) {
                d51.z(notificationsCustomSettingsActivity, 5, i, notificationsCustomSettingsActivity.getResourceProvider()).j();
            }
        }
        c();
    }

    public final void b() {
        z2b z2bVar;
        int indexOf;
        if (this.d) {
            return;
        }
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        ArrayList arrayList = notificationsCustomSettingsActivity.x;
        g48 g48Var = this.c;
        ArrayList arrayList2 = this.f;
        if (arrayList2 != arrayList && (indexOf = arrayList.indexOf(g48Var)) >= 0) {
            notificationsCustomSettingsActivity.x.remove(indexOf);
            notificationsCustomSettingsActivity.y.remove(Long.valueOf(g48Var.d));
        }
        arrayList2.remove(g48Var);
        if (arrayList2 == notificationsCustomSettingsActivity.x) {
            notificationsCustomSettingsActivity.x0(true);
            notificationsCustomSettingsActivity.l0();
        } else {
            notificationsCustomSettingsActivity.x0(true);
            notificationsCustomSettingsActivity.d.g(this.e);
        }
        z2bVar = ((e) notificationsCustomSettingsActivity).simpleActionBar;
        z2bVar.w(true);
    }

    public final void c() {
        z2b z2bVar;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        if (notificationsCustomSettingsActivity.getMessagesController().p2(this.a, 0L, null) != this.b) {
            b();
            return;
        }
        SharedPreferences notificationsSettings = notificationsCustomSettingsActivity.getNotificationsSettings();
        StringBuilder sb = new StringBuilder("custom_");
        g48 g48Var = this.c;
        sb.append(g48Var.d);
        g48Var.b = notificationsSettings.getBoolean(sb.toString(), false);
        int i = notificationsSettings.getInt("notify2_" + g48Var.d, 0);
        g48Var.c = i;
        if (i != 0) {
            int i2 = notificationsSettings.getInt("notifyuntil_" + g48Var.d, -1);
            if (i2 != -1) {
                g48Var.a = i2;
            }
        }
        if (this.d) {
            notificationsCustomSettingsActivity.x.add(g48Var);
            notificationsCustomSettingsActivity.y.put(Long.valueOf(g48Var.d), g48Var);
            notificationsCustomSettingsActivity.x0(true);
        } else {
            notificationsCustomSettingsActivity.a.getAdapter().g(this.e);
        }
        z2bVar = ((e) notificationsCustomSettingsActivity).simpleActionBar;
        z2bVar.w(true);
    }

    @Override
    public final void q() {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        boolean p2 = notificationsCustomSettingsActivity.getMessagesController().p2(this.a, 0L, null);
        notificationsCustomSettingsActivity.getNotificationsController().G(this.a, 0L, !p2);
        d51.A(notificationsCustomSettingsActivity, notificationsCustomSettingsActivity.getMessagesController().p2(this.a, 0L, null), null).j();
        c();
    }

    @Override
    public final void s() {
        long j = this.a;
        if (j != 0) {
            za9 za9Var = new za9(ny6.i(j, "dialog_id"), null);
            za9Var.s = new kn4(this);
            this.h.presentFragment(za9Var);
        }
    }

    @Override
    public final void w() {
        int i;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        notificationsCustomSettingsActivity.getClass();
        String p = t38.p(this.a, 0L, false);
        i = ((e) notificationsCustomSettingsActivity).currentAccount;
        SharedPreferences sharedPreferences = ep7.s1(i).c4;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + p, true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + p, z2).apply();
        if (d51.a(notificationsCustomSettingsActivity)) {
            d51.S(z ? 1 : 0, notificationsCustomSettingsActivity.getResourceProvider(), notificationsCustomSettingsActivity).j();
        }
    }

    @Override
    public final void a() {
    }

    @Override
    public final void dismiss() {
    }
}
