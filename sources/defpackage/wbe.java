package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.RemoteException;
public final class wbe extends AsyncTask {
    public static final ui6 c = new ui6("FetchBitmapTask", null);
    public final uue a;
    public final rn2 b;

    public wbe(Context context, int i, int i2, rn2 rn2Var) {
        uue uueVar;
        this.b = rn2Var;
        Context applicationContext = context.getApplicationContext();
        qid qidVar = new qid(this);
        ui6 ui6Var = sjd.a;
        try {
            okd b = sjd.b(applicationContext.getApplicationContext());
            ix7 ix7Var = new ix7(applicationContext.getApplicationContext());
            Parcel T = b.T(b.R(), 8);
            int readInt = T.readInt();
            T.recycle();
            if (readInt >= 233700000) {
                uueVar = b.d0(ix7Var, new ix7(this), qidVar, i, i2);
            } else {
                uueVar = b.c0(new ix7(this), qidVar, i, i2);
            }
        } catch (RemoteException | pl7 e) {
            sjd.a.a(e, "Unable to call %s on %s.", "newFetchBitmapTaskImpl", okd.class.getSimpleName());
            uueVar = null;
        }
        this.a = uueVar;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Uri uri;
        uue uueVar;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length == 1 && (uri = uriArr[0]) != null && (uueVar = this.a) != null) {
            try {
                zie zieVar = (zie) uueVar;
                Parcel R = zieVar.R();
                itd.c(R, uri);
                Parcel T = zieVar.T(R, 1);
                Bitmap bitmap = (Bitmap) itd.a(T, Bitmap.CREATOR);
                T.recycle();
                return bitmap;
            } catch (RemoteException e) {
                c.a(e, "Unable to call %s on %s.", "doFetch", uue.class.getSimpleName());
            }
        }
        return null;
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        rn2 rn2Var = this.b;
        if (rn2Var != null) {
            whd whdVar = (whd) rn2Var.f;
            if (whdVar != null) {
                whdVar.g(bitmap);
            }
            rn2Var.e = null;
        }
    }
}
