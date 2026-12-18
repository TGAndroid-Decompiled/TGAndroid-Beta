package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
public abstract class x6g {
    public static final jq6 a = new jq6("MediaSessionUtils", null);

    public static ArrayList a(fje fjeVar) {
        try {
            Parcel T = fjeVar.T(fjeVar.R(), 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(g18.CREATOR);
            T.recycle();
            return createTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", fje.class.getSimpleName()};
            jq6 jq6Var = a;
            Log.e(jq6Var.a, jq6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }

    public static int[] b(fje fjeVar) {
        try {
            Parcel T = fjeVar.T(fjeVar.R(), 4);
            int[] createIntArray = T.createIntArray();
            T.recycle();
            return createIntArray;
        } catch (RemoteException e) {
            Object[] objArr = {"getCompactViewActionIndices", fje.class.getSimpleName()};
            jq6 jq6Var = a;
            Log.e(jq6Var.a, jq6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
