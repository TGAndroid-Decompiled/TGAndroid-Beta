package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class yy7 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final View c;
    public final int d;

    public yy7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
        this.a = b;
        this.b = notificationsCustomSettingsActivity;
        this.c = view;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        View view = this.c;
        NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = notificationsCustomSettingsActivity.J;
                if (view instanceof mxb) {
                    if (i >= 0 && i < arrayList.size()) {
                        ((dz7) arrayList.get(i)).h = notificationsCustomSettingsActivity.g0();
                    }
                    ((mxb) view).b(notificationsCustomSettingsActivity.g0(), wi6.M0(2131748658, "LedColor"), true);
                    return;
                }
                notificationsCustomSettingsActivity.r0(true);
                return;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.J;
                if (view instanceof fzb) {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((dz7) arrayList2.get(i)).f = notificationsCustomSettingsActivity.h0();
                    }
                    fzb fzbVar = (fzb) view;
                    fzbVar.c(wi6.M0(2131746690, "PopupNotification"), notificationsCustomSettingsActivity.h0(), true, fzbVar.h);
                    return;
                }
                notificationsCustomSettingsActivity.r0(true);
                return;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.J;
                if (view instanceof fzb) {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((dz7) arrayList3.get(i)).f = notificationsCustomSettingsActivity.i0();
                    }
                    fzb fzbVar2 = (fzb) view;
                    fzbVar2.c(wi6.M0(2131747499, "NotificationsImportance"), notificationsCustomSettingsActivity.i0(), true, fzbVar2.h);
                    return;
                }
                notificationsCustomSettingsActivity.r0(true);
                return;
        }
    }
}
