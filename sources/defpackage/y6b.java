package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class y6b implements Runnable {
    public final byte a;
    public final a7b b;

    public y6b(a7b a7bVar, byte b) {
        this.a = b;
        this.b = a7bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a7b a7bVar = this.b;
        switch (b) {
            case 0:
                if (a7bVar.j.isEmpty()) {
                    a7bVar.i = true;
                    a7b.n = null;
                    z6b z6bVar = a7bVar.f;
                    if (z6bVar != null) {
                        z6bVar.a = false;
                        a7bVar.f = null;
                    }
                    a7bVar.d.removeView(a7bVar.e);
                    if (a7bVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) a7bVar.d.getParent()).removeView(a7bVar.d);
                        return;
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList = a7bVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                return;
        }
    }
}
