package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class w7b implements Runnable {
    public final byte a;
    public final y7b b;

    public w7b(y7b y7bVar, byte b) {
        this.a = b;
        this.b = y7bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y7b y7bVar = this.b;
        switch (b) {
            case 0:
                if (y7bVar.j.isEmpty()) {
                    y7bVar.i = true;
                    y7b.n = null;
                    x7b x7bVar = y7bVar.f;
                    if (x7bVar != null) {
                        x7bVar.a = false;
                        y7bVar.f = null;
                    }
                    y7bVar.d.removeView(y7bVar.e);
                    if (y7bVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) y7bVar.d.getParent()).removeView(y7bVar.d);
                        return;
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList = y7bVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                return;
        }
    }
}
