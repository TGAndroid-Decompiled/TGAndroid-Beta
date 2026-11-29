package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
public abstract class wof {
    public static final hg6 a = new hg6("MediaSessionUtils", null);

    public static ArrayList a(e1e e1eVar) {
        try {
            Parcel T = e1eVar.T(e1eVar.R(), 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(ap7.CREATOR);
            T.recycle();
            return createTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", e1e.class.getSimpleName()};
            hg6 hg6Var = a;
            Log.e(hg6Var.a, hg6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }

    public static int[] b(e1e e1eVar) {
        try {
            Parcel T = e1eVar.T(e1eVar.R(), 4);
            int[] createIntArray = T.createIntArray();
            T.recycle();
            return createIntArray;
        } catch (RemoteException e) {
            Object[] objArr = {"getCompactViewActionIndices", e1e.class.getSimpleName()};
            hg6 hg6Var = a;
            Log.e(hg6Var.a, hg6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
