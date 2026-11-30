package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class xj4 implements OnSuccessListener, OnFailureListener {
    public final ik3 a;

    public xj4(ik3 ik3Var) {
        this.a = ik3Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        yc4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (mgc mgcVar : (List) obj) {
            if (mgcVar.c == 1) {
                arrayList.add(mgcVar);
            }
        }
        this.a.a(arrayList);
    }
}
