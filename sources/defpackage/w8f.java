package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class w8f implements o8f {
    public final ArrayList a;

    public w8f(Context context, k8f k8fVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        k8fVar.getClass();
        arrayList.add(new t9f(context, k8fVar));
    }

    @Override
    public final void a(nmb nmbVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((o8f) obj).a(nmbVar);
        }
    }
}
