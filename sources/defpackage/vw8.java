package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class vw8 {
    public static final vw8 b = new uw8().b();
    public static final String c;
    public final at4 a;

    static {
        String str = ghe.a;
        c = "0";
    }

    public vw8(at4 at4Var) {
        this.a = at4Var;
    }

    public final boolean a(int i) {
        return this.a.a.get(i);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            at4 at4Var = this.a;
            if (i < at4Var.a.size()) {
                arrayList.add(Integer.valueOf(at4Var.a(i)));
                i++;
            } else {
                bundle.putIntegerArrayList(c, arrayList);
                return bundle;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vw8)) {
            return false;
        }
        return this.a.equals(((vw8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
