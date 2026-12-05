package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class w9f implements maf {
    public final ArrayList a;

    public w9f(Context context, e9f e9fVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        e9fVar.getClass();
        arrayList.add(new qbf(context, e9fVar));
    }

    @Override
    public final void a(ey eyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((maf) obj).a(eyVar);
        }
    }
}
