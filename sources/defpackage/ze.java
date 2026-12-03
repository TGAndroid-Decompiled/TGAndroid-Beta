package defpackage;

import android.appwidget.AppWidgetManager;
import android.graphics.Bitmap;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PrivacyControlActivity;
public final class ze implements Runnable {
    public final byte a;
    public final ArrayList b;

    public ze(ArrayList arrayList, byte b) {
        this.a = b;
        this.b = arrayList;
    }

    @Override
    public final void run() {
        e Q;
        vq3 vq3Var;
        byte b = this.a;
        int i = 0;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                if (arrayList != null && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    Q.showAsSheet(new PrivacyControlActivity(11, false), obj);
                    return;
                }
                return;
            case 1:
                break;
            case 2:
                Utilities.e.c(new ze(arrayList, (byte) 1));
                return;
            case 3:
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((Bitmap) obj2).recycle();
                }
                return;
            case 4:
                wq3 wq3Var = wq3.k;
                wq3Var.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Runnable runnable = (Runnable) arrayList.get(i2);
                    if (runnable != null) {
                        if (!wq3Var.c.isEmpty() && (wq3Var.g / 2 <= wq3Var.c.size() || (wq3Var.a.isEmpty() && wq3Var.e >= wq3Var.d))) {
                            vq3Var = (vq3) wq3Var.c.remove(0);
                        } else if (wq3Var.a.isEmpty()) {
                            vq3Var = new vq3("DispatchQueuePoolThreadSafety_" + wq3Var.f + "_" + Utilities.b.nextInt(), true);
                            vq3Var.setPriority(10);
                            wq3Var.e = wq3Var.e + 1;
                        } else {
                            vq3Var = (vq3) wq3Var.a.remove(0);
                        }
                        if (!wq3Var.h) {
                            Utilities.e.d(wq3Var.i, 30000L);
                            wq3Var.h = true;
                        }
                        wq3Var.g++;
                        wq3Var.c.add(vq3Var);
                        wq3Var.b.put(vq3Var.index, wq3Var.b.get(vq3Var.index, 0) + 1);
                        if (lm5.b) {
                            vq3Var.setPriority(1);
                        } else if (vq3Var.getPriority() != 10) {
                            vq3Var.setPriority(10);
                        }
                        vq3Var.postRunnable(new dx2(wq3Var, runnable, vq3Var, (byte) 12));
                    }
                }
                arrayList.clear();
                ol.d3(new ze(arrayList, (byte) 5));
                return;
            case 5:
                wq3.l.add(arrayList);
                return;
            case 6:
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(a.b);
                while (i < arrayList.size()) {
                    appWidgetManager.notifyAppWidgetViewDataChanged(((Integer) arrayList.get(i)).intValue(), 2131296478);
                    i++;
                }
                return;
            case 7:
                ds7.e().k(259, arrayList);
                return;
            case 8:
                t08.h = arrayList;
                t08.i = false;
                ds7.e().k(335, new Object[0]);
                return;
            default:
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setVisibility(8);
                    if (arrayList.get(i3) instanceof ld2) {
                        ((ld2) arrayList.get(i3)).m3(false, false);
                        ((ld2) arrayList.get(i3)).o3(false, false, false);
                    }
                }
                return;
        }
        while (i < arrayList.size()) {
            Bitmap bitmap = (Bitmap) ((WeakReference) arrayList.get(i)).get();
            ((WeakReference) arrayList.get(i)).clear();
            if (bitmap != null && !bitmap.isRecycled()) {
                try {
                    bitmap.recycle();
                } catch (Exception e) {
                    ue4.g(e, true);
                }
            }
            i++;
        }
    }
}
