package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class z7g extends yrd implements b8g {
    public final x7g Z(a78 a78Var, h8g h8gVar) {
        x7g yrdVar;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = n9e.a;
        obtain.writeStrongBinder(a78Var);
        obtain.writeInt(1);
        h8gVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            yrdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter");
            if (queryLocalInterface instanceof x7g) {
                yrdVar = (x7g) queryLocalInterface;
            } else {
                yrdVar = new yrd(readStrongBinder, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter", (byte) 8);
            }
        }
        T.recycle();
        return yrdVar;
    }
}
