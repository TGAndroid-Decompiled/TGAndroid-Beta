package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class w48 implements Runnable {
    public final byte a;
    public final NotificationsCustomSettingsActivity b;
    public final View c;
    public final int d;

    public w48(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, View view, int i, byte b) {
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
                if (view instanceof c4c) {
                    if (i >= 0 && i < arrayList.size()) {
                        ((c58) arrayList.get(i)).h = notificationsCustomSettingsActivity.n0();
                    }
                    ((c4c) view).b(notificationsCustomSettingsActivity.n0(), uo6.M0(2131748628, "LedColor"), true);
                    return;
                }
                notificationsCustomSettingsActivity.y0(true);
                return;
            case 1:
                ArrayList arrayList2 = notificationsCustomSettingsActivity.M;
                if (view instanceof u5c) {
                    if (i >= 0 && i < arrayList2.size()) {
                        ((c58) arrayList2.get(i)).f = notificationsCustomSettingsActivity.o0();
                    }
                    u5c u5cVar = (u5c) view;
                    u5cVar.c(uo6.M0(2131746662, "PopupNotification"), notificationsCustomSettingsActivity.o0(), true, u5cVar.h);
                    return;
                }
                notificationsCustomSettingsActivity.y0(true);
                return;
            default:
                ArrayList arrayList3 = notificationsCustomSettingsActivity.M;
                if (view instanceof u5c) {
                    if (i >= 0 && i < arrayList3.size()) {
                        ((c58) arrayList3.get(i)).f = notificationsCustomSettingsActivity.p0();
                    }
                    u5c u5cVar2 = (u5c) view;
                    u5cVar2.c(uo6.M0(2131747471, "NotificationsImportance"), notificationsCustomSettingsActivity.p0(), true, u5cVar2.h);
                    return;
                }
                notificationsCustomSettingsActivity.y0(true);
                return;
        }
    }
}
