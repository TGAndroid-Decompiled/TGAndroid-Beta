package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
public final class ze1 extends c4 {
    public static final Parcelable.Creator<ze1> CREATOR;
    public static final r2f H = new r2f(false);
    public static final ecf I = new ecf(0);
    public static final xe1 J;
    public final boolean E;
    public final r2f F;
    public ecf G;
    public final String a;
    public final ArrayList b;
    public final boolean c;
    public final u86 d;
    public final boolean e;
    public final xe1 f;
    public final boolean h;
    public final double n;
    public final boolean r;
    public final boolean s;
    public final boolean w;
    public final ArrayList x;
    public final boolean y;

    static {
        new xw7(xw7.Z, xw7.a0, 10000L, null, w5f.a("smallIconDrawableResId"), w5f.a("stopLiveStreamDrawableResId"), w5f.a("pauseDrawableResId"), w5f.a("playDrawableResId"), w5f.a("skipNextDrawableResId"), w5f.a("skipPrevDrawableResId"), w5f.a("forwardDrawableResId"), w5f.a("forward10DrawableResId"), w5f.a("forward30DrawableResId"), w5f.a("rewindDrawableResId"), w5f.a("rewind10DrawableResId"), w5f.a("rewind30DrawableResId"), w5f.a("disconnectDrawableResId"), w5f.a("notificationImageSizeDimenResId"), w5f.a("castingToDeviceStringResId"), w5f.a("stopLiveStreamStringResId"), w5f.a("pauseStringResId"), w5f.a("playStringResId"), w5f.a("skipNextStringResId"), w5f.a("skipPrevStringResId"), w5f.a("forwardStringResId"), w5f.a("forward10StringResId"), w5f.a("forward30StringResId"), w5f.a("rewindStringResId"), w5f.a("rewind10StringResId"), w5f.a("rewind30StringResId"), w5f.a("disconnectStringResId"), null, false, false);
        J = new xe1("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new sff((byte) 7);
    }

    public ze1(String str, ArrayList arrayList, boolean z, u86 u86Var, boolean z2, xe1 xe1Var, boolean z3, double d, boolean z4, boolean z5, boolean z6, ArrayList arrayList2, boolean z7, boolean z8, r2f r2fVar, ecf ecfVar) {
        int size;
        this.a = true == TextUtils.isEmpty(str) ? "" : str;
        if (arrayList == null) {
            size = 0;
        } else {
            size = arrayList.size();
        }
        ArrayList arrayList3 = new ArrayList(size);
        this.b = arrayList3;
        if (size > 0) {
            arrayList3.addAll(arrayList);
        }
        this.c = z;
        this.d = u86Var == null ? new u86() : u86Var;
        this.e = z2;
        this.f = xe1Var;
        this.h = z3;
        this.n = d;
        this.r = z4;
        this.s = z5;
        this.w = z6;
        this.x = arrayList2;
        this.y = z7;
        this.E = z8;
        this.F = r2fVar;
        this.G = ecfVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 2, this.a);
        m9f.n(parcel, 3, DesugarCollections.unmodifiableList(this.b));
        m9f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        m9f.k(parcel, 5, this.d, i);
        m9f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        m9f.k(parcel, 7, this.f, i);
        m9f.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        m9f.q(parcel, 9, 8);
        parcel.writeDouble(this.n);
        m9f.q(parcel, 10, 4);
        parcel.writeInt(this.r ? 1 : 0);
        m9f.q(parcel, 11, 4);
        parcel.writeInt(this.s ? 1 : 0);
        m9f.q(parcel, 12, 4);
        parcel.writeInt(this.w ? 1 : 0);
        m9f.n(parcel, 13, DesugarCollections.unmodifiableList(this.x));
        m9f.q(parcel, 14, 4);
        parcel.writeInt(this.y ? 1 : 0);
        m9f.q(parcel, 15, 4);
        parcel.writeInt(0);
        m9f.q(parcel, 16, 4);
        parcel.writeInt(this.E ? 1 : 0);
        m9f.k(parcel, 17, this.F, i);
        m9f.k(parcel, 18, this.G, i);
        m9f.s(parcel, r);
    }
}
