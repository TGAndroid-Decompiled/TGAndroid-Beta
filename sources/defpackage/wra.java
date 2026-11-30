package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class wra implements Runnable {
    public final byte a;
    public final yra b;

    public wra(yra yraVar, byte b) {
        this.a = b;
        this.b = yraVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yra yraVar = this.b;
        switch (b) {
            case 0:
                if (yraVar.j.isEmpty()) {
                    yraVar.i = true;
                    yra.n = null;
                    xra xraVar = yraVar.f;
                    if (xraVar != null) {
                        xraVar.a = false;
                        yraVar.f = null;
                    }
                    yraVar.d.removeView(yraVar.e);
                    if (yraVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) yraVar.d.getParent()).removeView(yraVar.d);
                        return;
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList = yraVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                return;
        }
    }
}
