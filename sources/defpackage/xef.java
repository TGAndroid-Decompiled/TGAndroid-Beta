package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class xef implements gff {
    public final ArrayList a;

    public xef(Context context, qef qefVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        qefVar.getClass();
        arrayList.add(new zff(context, qefVar));
    }

    @Override
    public final void a(dy dyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((gff) obj).a(dyVar);
        }
    }
}
