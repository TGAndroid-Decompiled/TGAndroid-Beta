package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class x3f implements d8f {
    public final byte a;

    @Override
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                return;
            default:
                View view = (View) obj;
                if (view instanceof lve) {
                    ((lve) view).a(true);
                    return;
                }
                return;
        }
    }
}
