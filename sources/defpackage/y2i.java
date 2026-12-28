package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class y2i implements q2i {
    public final ArrayList a;

    public y2i(Context context, l2i l2iVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        l2iVar.getClass();
        arrayList.add(new v3i(context, l2iVar));
    }

    @Override
    public final void a(uyh uyhVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((q2i) obj).a(uyhVar);
        }
    }
}
