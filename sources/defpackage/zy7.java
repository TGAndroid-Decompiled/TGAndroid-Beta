package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
public final class zy7 extends c4 {
    public static final Parcelable.Creator<zy7> CREATOR = new stf((byte) 3);
    public final int a;
    public final String b;
    public final CommonWalletObject c;

    public zy7(int i, String str, String str2, CommonWalletObject commonWalletObject) {
        this.a = i;
        this.b = str2;
        if (i < 3) {
            CommonWalletObject commonWalletObject2 = new CommonWalletObject();
            commonWalletObject2.a = str;
            this.c = commonWalletObject2;
            return;
        }
        this.c = commonWalletObject;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        r7f.l(parcel, 3, this.b);
        r7f.k(parcel, 4, this.c, i);
        r7f.s(parcel, r);
    }
}
