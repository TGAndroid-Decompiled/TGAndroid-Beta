package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class wya implements Runnable {
    public final byte a;
    public final yya b;

    public wya(yya yyaVar, byte b) {
        this.a = b;
        this.b = yyaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yya yyaVar = this.b;
        switch (b) {
            case 0:
                if (yyaVar.j.isEmpty()) {
                    yyaVar.i = true;
                    yya.n = null;
                    xya xyaVar = yyaVar.f;
                    if (xyaVar != null) {
                        xyaVar.a = false;
                        yyaVar.f = null;
                    }
                    yyaVar.d.removeView(yyaVar.e);
                    if (yyaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) yyaVar.d.getParent()).removeView(yyaVar.d);
                        return;
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList = yyaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                return;
        }
    }
}
