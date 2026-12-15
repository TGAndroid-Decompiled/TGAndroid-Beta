package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public abstract class yef {
    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            rfd rfdVar = (rfd) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", rfdVar.a);
            bundle.putLong("event_timestamp", rfdVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }
}
