package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class xwa implements Runnable {
    public final byte a;
    public final zwa b;

    public xwa(zwa zwaVar, byte b) {
        this.a = b;
        this.b = zwaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zwa zwaVar = this.b;
        switch (b) {
            case 0:
                if (zwaVar.j.isEmpty()) {
                    zwaVar.i = true;
                    zwa.n = null;
                    ywa ywaVar = zwaVar.f;
                    if (ywaVar != null) {
                        ywaVar.a = false;
                        zwaVar.f = null;
                    }
                    zwaVar.d.removeView(zwaVar.e);
                    if (zwaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) zwaVar.d.getParent()).removeView(zwaVar.d);
                        return;
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList = zwaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                return;
        }
    }
}
