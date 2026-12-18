package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class xqf implements pqf {
    public final ArrayList a;

    public xqf(Context context, kqf kqfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        kqfVar.getClass();
        arrayList.add(new trf(context, kqfVar));
    }

    @Override
    public final void a(iga igaVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((pqf) obj).a(igaVar);
        }
    }
}
