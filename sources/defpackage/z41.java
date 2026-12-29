package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.ArrayMap;
import android.util.Log;
import java.util.ArrayDeque;
public final class z41 implements Parcelable {
    public static final Parcelable.Creator<z41> CREATOR = new y41((byte) 0);
    public final Bundle a;

    public z41(Object obj) {
        ArrayMap arrayMap = n51.a;
        String i = n51.i(obj.getClass());
        if (Log.isLoggable("CarApp.Bun", 3)) {
            Log.d("CarApp.Bun", "Bundling ".concat(i));
        }
        this.a = n51.o(obj, i, new l51(null, "", new ArrayDeque()));
    }

    public final Object a() {
        ArrayMap arrayMap = n51.a;
        boolean isLoggable = Log.isLoggable("CarApp.Bun", 3);
        Bundle bundle = this.a;
        if (isLoggable) {
            String str = (String) n51.b.get(Integer.valueOf(bundle.getInt("tag_class_type")));
            if (str == null) {
                str = "unknown";
            }
            Log.d("CarApp.Bun", "Unbundling ".concat(str));
        }
        return n51.f(bundle, new l51(null, "", new ArrayDeque()));
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.a);
    }

    public z41(Bundle bundle) {
        this.a = bundle;
    }
}
