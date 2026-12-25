package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class y48 implements vg2 {
    public final long a;
    public final boolean b;
    public final h58 c;
    public final boolean d;
    public final int e;
    public final ArrayList f;
    public final NotificationsCustomSettingsActivity h;

    public y48(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, long j, boolean z, h58 h58Var, boolean z2, int i, ArrayList arrayList) {
        this.h = notificationsCustomSettingsActivity;
        this.a = j;
        this.b = z;
        this.c = h58Var;
        this.d = z2;
        this.e = i;
        this.f = arrayList;
    }

    public final void b() {
        v3b v3bVar;
        int indexOf;
        if (this.d) {
            return;
        }
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        ArrayList arrayList = notificationsCustomSettingsActivity.x;
        h58 h58Var = this.c;
        ArrayList arrayList2 = this.f;
        if (arrayList2 != arrayList && (indexOf = arrayList.indexOf(h58Var)) >= 0) {
            notificationsCustomSettingsActivity.x.remove(indexOf);
            notificationsCustomSettingsActivity.y.remove(Long.valueOf(h58Var.d));
        }
        arrayList2.remove(h58Var);
        if (arrayList2 == notificationsCustomSettingsActivity.x) {
            notificationsCustomSettingsActivity.y0(true);
            notificationsCustomSettingsActivity.l0();
        } else {
            notificationsCustomSettingsActivity.y0(true);
            notificationsCustomSettingsActivity.d.g(this.e);
        }
        v3bVar = ((e) notificationsCustomSettingsActivity).simpleActionBar;
        v3bVar.z(true);
    }

    public final void c() {
        v3b v3bVar;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        if (notificationsCustomSettingsActivity.getMessagesController().t2(this.a, 0L, null) != this.b) {
            b();
            return;
        }
        SharedPreferences notificationsSettings = notificationsCustomSettingsActivity.getNotificationsSettings();
        StringBuilder sb = new StringBuilder("custom_");
        h58 h58Var = this.c;
        sb.append(h58Var.d);
        h58Var.b = notificationsSettings.getBoolean(sb.toString(), false);
        int i = notificationsSettings.getInt("notify2_" + h58Var.d, 0);
        h58Var.c = i;
        if (i != 0) {
            int i2 = notificationsSettings.getInt("notifyuntil_" + h58Var.d, -1);
            if (i2 != -1) {
                h58Var.a = i2;
            }
        }
        if (this.d) {
            notificationsCustomSettingsActivity.x.add(h58Var);
            notificationsCustomSettingsActivity.y.put(Long.valueOf(h58Var.d), h58Var);
            notificationsCustomSettingsActivity.y0(true);
        } else {
            notificationsCustomSettingsActivity.a.getAdapter().g(this.e);
        }
        v3bVar = ((e) notificationsCustomSettingsActivity).simpleActionBar;
        v3bVar.z(true);
    }

    @Override
    public final void q() {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        boolean t2 = notificationsCustomSettingsActivity.getMessagesController().t2(this.a, 0L, null);
        notificationsCustomSettingsActivity.getNotificationsController().G(this.a, 0L, !t2);
        b61.A(notificationsCustomSettingsActivity, notificationsCustomSettingsActivity.getMessagesController().t2(this.a, 0L, null), null).j();
        c();
    }

    @Override
    public final void r() {
        long j = this.a;
        if (j != 0) {
            sb9 sb9Var = new sb9(jz6.j(j, "dialog_id"), null);
            sb9Var.s = new mo4(this, (byte) 22);
            this.h.presentFragment(sb9Var);
        }
    }

    @Override
    public final void w() {
        int i;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        notificationsCustomSettingsActivity.getClass();
        String p = t48.p(this.a, 0L, false);
        i = ((e) notificationsCustomSettingsActivity).currentAccount;
        SharedPreferences sharedPreferences = cq7.w1(i).c4;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + p, true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + p, z2).apply();
        if (b61.a(notificationsCustomSettingsActivity)) {
            b61.S(z ? 1 : 0, notificationsCustomSettingsActivity.getResourceProvider(), notificationsCustomSettingsActivity).j();
        }
    }

    @Override
    public final void x(int i) {
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.h;
        if (i == 0) {
            if (notificationsCustomSettingsActivity.getMessagesController().t2(this.a, 0L, null)) {
                q();
            }
            if (b61.a(notificationsCustomSettingsActivity)) {
                b61.z(notificationsCustomSettingsActivity, 4, i, notificationsCustomSettingsActivity.getResourceProvider()).j();
            }
        } else {
            notificationsCustomSettingsActivity.getNotificationsController().H(this.a, i, 0L);
            if (b61.a(notificationsCustomSettingsActivity)) {
                b61.z(notificationsCustomSettingsActivity, 5, i, notificationsCustomSettingsActivity.getResourceProvider()).j();
            }
        }
        c();
    }

    @Override
    public final void a() {
    }

    @Override
    public final void dismiss() {
    }
}
