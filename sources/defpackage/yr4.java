package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class yr4 implements OnSuccessListener, OnFailureListener {
    public final lq3 a;

    public yr4(lq3 lq3Var) {
        this.a = lq3Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        tk4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (tzc tzcVar : (List) obj) {
            if (tzcVar.c == 1) {
                arrayList.add(tzcVar);
            }
        }
        this.a.a(arrayList);
    }
}
