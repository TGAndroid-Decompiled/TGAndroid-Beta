package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.RemoteException;
public final class z6e extends AsyncTask {
    public static final hg6 c = new hg6("FetchBitmapTask", null);
    public final xpe a;
    public final hn2 b;

    public z6e(Context context, int i, int i2, hn2 hn2Var) {
        xpe xpeVar;
        this.b = hn2Var;
        Context applicationContext = context.getApplicationContext();
        tdd tddVar = new tdd(this);
        hg6 hg6Var = ved.a;
        try {
            qfd b = ved.b(applicationContext.getApplicationContext());
            gt7 gt7Var = new gt7(applicationContext.getApplicationContext());
            Parcel T = b.T(b.R(), 8);
            int readInt = T.readInt();
            T.recycle();
            if (readInt >= 233700000) {
                xpeVar = b.d0(gt7Var, new gt7(this), tddVar, i, i2);
            } else {
                xpeVar = b.c0(new gt7(this), tddVar, i, i2);
            }
        } catch (RemoteException | dj7 e) {
            ved.a.a(e, "Unable to call %s on %s.", "newFetchBitmapTaskImpl", qfd.class.getSimpleName());
            xpeVar = null;
        }
        this.a = xpeVar;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Uri uri;
        xpe xpeVar;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length == 1 && (uri = uriArr[0]) != null && (xpeVar = this.a) != null) {
            try {
                cee ceeVar = (cee) xpeVar;
                Parcel R = ceeVar.R();
                jod.c(R, uri);
                Parcel T = ceeVar.T(R, 1);
                Bitmap bitmap = (Bitmap) jod.a(T, Bitmap.CREATOR);
                T.recycle();
                return bitmap;
            } catch (RemoteException e) {
                c.a(e, "Unable to call %s on %s.", "doFetch", xpe.class.getSimpleName());
            }
        }
        return null;
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        hn2 hn2Var = this.b;
        if (hn2Var != null) {
            zcd zcdVar = (zcd) hn2Var.f;
            if (zcdVar != null) {
                zcdVar.g(bitmap);
            }
            hn2Var.e = null;
        }
    }
}
