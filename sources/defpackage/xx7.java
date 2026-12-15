package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class xx7 implements re2 {
    public final long a;
    public final boolean b;
    public final fy7 c;
    public final boolean d;
    public final int e;
    public final ArrayList f;
    public final NotificationsCustomSettingsActivity h;

    public xx7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, long j, boolean z, fy7 fy7Var, boolean z2, int i, ArrayList arrayList) {
        this.h = notificationsCustomSettingsActivity;
        this.a = j;
        this.b = z;
        this.c = fy7Var;
        this.d = z2;
        this.e = i;
        this.f = arrayList;
    }

    public final void a() {
        eva evaVar;
        int indexOf;
        if (this.d) {
            return;
        }
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        ArrayList arrayList = notificationsCustomSettingsActivity.x;
        fy7 fy7Var = this.c;
        ArrayList arrayList2 = this.f;
        if (arrayList2 != arrayList && (indexOf = arrayList.indexOf(fy7Var)) >= 0) {
            notificationsCustomSettingsActivity.x.remove(indexOf);
            notificationsCustomSettingsActivity.y.remove(Long.valueOf(fy7Var.d));
        }
        arrayList2.remove(fy7Var);
        if (arrayList2 == notificationsCustomSettingsActivity.x) {
            notificationsCustomSettingsActivity.r0(true);
            notificationsCustomSettingsActivity.f0();
        } else {
            notificationsCustomSettingsActivity.r0(true);
            notificationsCustomSettingsActivity.d.g(this.e);
        }
        evaVar = ((e) notificationsCustomSettingsActivity).simpleActionBar;
        evaVar.x(true);
    }

    public final void b() {
        eva evaVar;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        if (notificationsCustomSettingsActivity.getMessagesController().p2(this.a, 0L, null) != this.b) {
            a();
            return;
        }
        SharedPreferences notificationsSettings = notificationsCustomSettingsActivity.getNotificationsSettings();
        StringBuilder sb = new StringBuilder("custom_");
        fy7 fy7Var = this.c;
        sb.append(fy7Var.d);
        fy7Var.b = notificationsSettings.getBoolean(sb.toString(), false);
        int i = notificationsSettings.getInt("notify2_" + fy7Var.d, 0);
        fy7Var.c = i;
        if (i != 0) {
            int i2 = notificationsSettings.getInt("notifyuntil_" + fy7Var.d, -1);
            if (i2 != -1) {
                fy7Var.a = i2;
            }
        }
        if (this.d) {
            notificationsCustomSettingsActivity.x.add(fy7Var);
            notificationsCustomSettingsActivity.y.put(Long.valueOf(fy7Var.d), fy7Var);
            notificationsCustomSettingsActivity.r0(true);
        } else {
            notificationsCustomSettingsActivity.a.getAdapter().g(this.e);
        }
        evaVar = ((e) notificationsCustomSettingsActivity).simpleActionBar;
        evaVar.x(true);
    }

    @Override
    public final void k() {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        boolean p2 = notificationsCustomSettingsActivity.getMessagesController().p2(this.a, 0L, null);
        notificationsCustomSettingsActivity.getNotificationsController().G(this.a, 0L, !p2);
        m41.A(notificationsCustomSettingsActivity, notificationsCustomSettingsActivity.getMessagesController().p2(this.a, 0L, null), null).j();
        b();
    }

    @Override
    public final void l() {
        long j = this.a;
        if (j != 0) {
            h49 h49Var = new h49(g37.k(j, "dialog_id"), null);
            h49Var.s = new xl4(this, (byte) 23);
            this.h.presentFragment(h49Var);
        }
    }

    @Override
    public final void p() {
        int i;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        notificationsCustomSettingsActivity.getClass();
        String p = sx7.p(this.a, 0L, false);
        i = ((e) notificationsCustomSettingsActivity).currentAccount;
        SharedPreferences sharedPreferences = oj7.s1(i).Z3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + p, true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + p, z2).apply();
        if (m41.a(notificationsCustomSettingsActivity)) {
            m41.S(z ? 1 : 0, notificationsCustomSettingsActivity.getResourceProvider(), notificationsCustomSettingsActivity).j();
        }
    }

    @Override
    public final void t(int i) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        if (i == 0) {
            if (notificationsCustomSettingsActivity.getMessagesController().p2(this.a, 0L, null)) {
                k();
            }
            if (m41.a(notificationsCustomSettingsActivity)) {
                m41.z(notificationsCustomSettingsActivity, 4, i, notificationsCustomSettingsActivity.getResourceProvider()).j();
            }
        } else {
            notificationsCustomSettingsActivity.getNotificationsController().H(this.a, i, 0L);
            if (m41.a(notificationsCustomSettingsActivity)) {
                m41.z(notificationsCustomSettingsActivity, 5, i, notificationsCustomSettingsActivity.getResourceProvider()).j();
            }
        }
        b();
    }

    @Override
    public final void dismiss() {
    }

    @Override
    public final void j() {
    }
}
