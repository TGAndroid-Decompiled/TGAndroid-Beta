package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class zk4 implements OnSuccessListener, OnFailureListener {
    public final dl3 a;

    public zk4(dl3 dl3Var) {
        this.a = dl3Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        zd4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (cjc cjcVar : (List) obj) {
            if (cjcVar.c == 1) {
                arrayList.add(cjcVar);
            }
        }
        this.a.a(arrayList);
    }
}
