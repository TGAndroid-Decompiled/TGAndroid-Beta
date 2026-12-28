package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
public final class zv7 {
    public final IconCompat a;
    public final CharSequence b;
    public final PendingIntent c;
    public boolean d;
    public final Bundle e;
    public ArrayList f;
    public byte g;
    public boolean h;

    public zv7(int i, PendingIntent pendingIntent, String str) {
        IconCompat e;
        if (i == 0) {
            e = null;
        } else {
            e = IconCompat.e(null, "", i);
        }
        Bundle bundle = new Bundle();
        this.d = true;
        this.h = true;
        this.a = e;
        this.b = lw7.c(str);
        this.c = pendingIntent;
        this.e = bundle;
        this.f = null;
        this.d = true;
        this.g = (byte) 0;
        this.h = true;
    }

    public final void a(yh9 yh9Var) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(yh9Var);
    }

    public final aw7 b() {
        yh9[] yh9VarArr;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                yh9 yh9Var = (yh9) obj;
                yh9Var.getClass();
                arrayList2.add(yh9Var);
            }
        }
        if (!arrayList.isEmpty()) {
            yh9[] yh9VarArr2 = (yh9[]) arrayList.toArray(new yh9[arrayList.size()]);
        }
        if (arrayList2.isEmpty()) {
            yh9VarArr = null;
        } else {
            yh9VarArr = (yh9[]) arrayList2.toArray(new yh9[arrayList2.size()]);
        }
        return new aw7(this.a, this.b, this.c, this.e, yh9VarArr, this.d, this.g, this.h);
    }
}
