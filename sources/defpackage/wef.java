package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class wef implements fff {
    public final ArrayList a;

    public wef(Context context, pef pefVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        pefVar.getClass();
        arrayList.add(new yff(context, pefVar));
    }

    @Override
    public final void a(dy dyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((fff) obj).a(dyVar);
        }
    }
}
