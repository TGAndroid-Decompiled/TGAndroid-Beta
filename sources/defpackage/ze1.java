package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
public final class ze1 extends c4 {
    public static final Parcelable.Creator<ze1> CREATOR;
    public static final h2f H = new h2f(false);
    public static final ubf I = new ubf(0);
    public static final xe1 J;
    public final boolean E;
    public final h2f F;
    public ubf G;
    public final String a;
    public final ArrayList b;
    public final boolean c;
    public final s86 d;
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
        new uw7(uw7.Z, uw7.a0, 10000L, null, m5f.a("smallIconDrawableResId"), m5f.a("stopLiveStreamDrawableResId"), m5f.a("pauseDrawableResId"), m5f.a("playDrawableResId"), m5f.a("skipNextDrawableResId"), m5f.a("skipPrevDrawableResId"), m5f.a("forwardDrawableResId"), m5f.a("forward10DrawableResId"), m5f.a("forward30DrawableResId"), m5f.a("rewindDrawableResId"), m5f.a("rewind10DrawableResId"), m5f.a("rewind30DrawableResId"), m5f.a("disconnectDrawableResId"), m5f.a("notificationImageSizeDimenResId"), m5f.a("castingToDeviceStringResId"), m5f.a("stopLiveStreamStringResId"), m5f.a("pauseStringResId"), m5f.a("playStringResId"), m5f.a("skipNextStringResId"), m5f.a("skipPrevStringResId"), m5f.a("forwardStringResId"), m5f.a("forward10StringResId"), m5f.a("forward30StringResId"), m5f.a("rewindStringResId"), m5f.a("rewind10StringResId"), m5f.a("rewind30StringResId"), m5f.a("disconnectStringResId"), null, false, false);
        J = new xe1("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new iff((byte) 7);
    }

    public ze1(String str, ArrayList arrayList, boolean z, s86 s86Var, boolean z2, xe1 xe1Var, boolean z3, double d, boolean z4, boolean z5, boolean z6, ArrayList arrayList2, boolean z7, boolean z8, h2f h2fVar, ubf ubfVar) {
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
        this.d = s86Var == null ? new s86() : s86Var;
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
        this.F = h2fVar;
        this.G = ubfVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.a);
        c9f.n(parcel, 3, DesugarCollections.unmodifiableList(this.b));
        c9f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        c9f.k(parcel, 5, this.d, i);
        c9f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        c9f.k(parcel, 7, this.f, i);
        c9f.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        c9f.q(parcel, 9, 8);
        parcel.writeDouble(this.n);
        c9f.q(parcel, 10, 4);
        parcel.writeInt(this.r ? 1 : 0);
        c9f.q(parcel, 11, 4);
        parcel.writeInt(this.s ? 1 : 0);
        c9f.q(parcel, 12, 4);
        parcel.writeInt(this.w ? 1 : 0);
        c9f.n(parcel, 13, DesugarCollections.unmodifiableList(this.x));
        c9f.q(parcel, 14, 4);
        parcel.writeInt(this.y ? 1 : 0);
        c9f.q(parcel, 15, 4);
        parcel.writeInt(0);
        c9f.q(parcel, 16, 4);
        parcel.writeInt(this.E ? 1 : 0);
        c9f.k(parcel, 17, this.F, i);
        c9f.k(parcel, 18, this.G, i);
        c9f.s(parcel, r);
    }
}
