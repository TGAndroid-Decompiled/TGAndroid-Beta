package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class yu7 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final View c;
    public final int d;

    public yu7(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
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
                ArrayList arrayList = notificationsCustomSettingsActivity.M;
                if (view instanceof xre) {
                    if (i >= 0 && i < arrayList.size()) {
                        ((dv7) arrayList.get(i)).h = notificationsCustomSettingsActivity.n0();
                    }
                    ((xre) view).b(notificationsCustomSettingsActivity.n0(), rf6.M0(2131748625, "LedColor"), true);
                    return;
                }
                notificationsCustomSettingsActivity.x0(true);
                return;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.M;
                if (view instanceof pte) {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((dv7) arrayList2.get(i)).f = notificationsCustomSettingsActivity.o0();
                    }
                    pte pteVar = (pte) view;
                    pteVar.c(rf6.M0(2131746629, "PopupNotification"), notificationsCustomSettingsActivity.o0(), true, pteVar.h);
                    return;
                }
                notificationsCustomSettingsActivity.x0(true);
                return;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.M;
                if (view instanceof pte) {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((dv7) arrayList3.get(i)).f = notificationsCustomSettingsActivity.p0();
                    }
                    pte pteVar2 = (pte) view;
                    pteVar2.c(rf6.M0(2131747438, "NotificationsImportance"), notificationsCustomSettingsActivity.p0(), true, pteVar2.h);
                    return;
                }
                notificationsCustomSettingsActivity.x0(true);
                return;
        }
    }
}
