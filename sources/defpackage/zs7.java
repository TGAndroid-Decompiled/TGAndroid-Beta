package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
public final class zs7 extends View.BaseSavedState {
    public static final Parcelable.Creator<zs7> CREATOR = new y47((byte) 4);
    public int a;

    public final String toString() {
        StringBuilder sb = new StringBuilder("HorizontalScrollView.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" scrollPosition=");
        return mob.k(sb, this.a, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.a);
    }
}
