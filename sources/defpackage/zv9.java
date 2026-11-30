package defpackage;

import android.os.Bundle;
import java.util.Map;
public final class zv9 implements dw9 {
    public final oo a;
    public boolean b;
    public Bundle c;
    public final jjb d;

    public zv9(oo ooVar, jkc jkcVar) {
        ooVar.getClass();
        this.a = ooVar;
        this.d = new jjb(new wd4(jkcVar, (byte) 3));
    }

    public final void a() {
        if (!this.b) {
            Bundle c = this.a.c("androidx.lifecycle.internal.SavedStateHandlesProvider");
            Bundle bundle = new Bundle();
            Bundle bundle2 = this.c;
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            if (c != null) {
                bundle.putAll(c);
            }
            this.c = bundle;
            this.b = true;
            aw9 aw9Var = (aw9) this.d.getValue();
        }
    }

    @Override
    public final Bundle c() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((aw9) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle c = ((xv9) entry.getValue()).e.c();
            if (!us5.a(c, Bundle.EMPTY)) {
                bundle.putBundle(str, c);
            }
        }
        this.b = false;
        return bundle;
    }
}
