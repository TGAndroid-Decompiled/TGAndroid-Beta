package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class zya implements Runnable {
    public final byte a;
    public final bza b;

    public zya(bza bzaVar, byte b) {
        this.a = b;
        this.b = bzaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bza bzaVar = this.b;
        switch (b) {
            case 0:
                if (bzaVar.j.isEmpty()) {
                    bzaVar.i = true;
                    bza.n = null;
                    aza azaVar = bzaVar.f;
                    if (azaVar != null) {
                        azaVar.a = false;
                        bzaVar.f = null;
                    }
                    bzaVar.d.removeView(bzaVar.e);
                    if (bzaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) bzaVar.d.getParent()).removeView(bzaVar.d);
                        return;
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList = bzaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                return;
        }
    }
}
