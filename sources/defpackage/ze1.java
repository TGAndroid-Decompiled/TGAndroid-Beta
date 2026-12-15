package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
public final class ze1 extends c4 {
    public static final Parcelable.Creator<ze1> CREATOR;
    public static final t2f H = new t2f(false);
    public static final gcf I = new gcf(0);
    public static final xe1 J;
    public final boolean E;
    public final t2f F;
    public gcf G;
    public final String a;
    public final ArrayList b;
    public final boolean c;
    public final v86 d;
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
        new yw7(yw7.Z, yw7.a0, 10000L, null, y5f.a("smallIconDrawableResId"), y5f.a("stopLiveStreamDrawableResId"), y5f.a("pauseDrawableResId"), y5f.a("playDrawableResId"), y5f.a("skipNextDrawableResId"), y5f.a("skipPrevDrawableResId"), y5f.a("forwardDrawableResId"), y5f.a("forward10DrawableResId"), y5f.a("forward30DrawableResId"), y5f.a("rewindDrawableResId"), y5f.a("rewind10DrawableResId"), y5f.a("rewind30DrawableResId"), y5f.a("disconnectDrawableResId"), y5f.a("notificationImageSizeDimenResId"), y5f.a("castingToDeviceStringResId"), y5f.a("stopLiveStreamStringResId"), y5f.a("pauseStringResId"), y5f.a("playStringResId"), y5f.a("skipNextStringResId"), y5f.a("skipPrevStringResId"), y5f.a("forwardStringResId"), y5f.a("forward10StringResId"), y5f.a("forward30StringResId"), y5f.a("rewindStringResId"), y5f.a("rewind10StringResId"), y5f.a("rewind30StringResId"), y5f.a("disconnectStringResId"), null, false, false);
        J = new xe1("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new uff((byte) 7);
    }

    public ze1(String str, ArrayList arrayList, boolean z, v86 v86Var, boolean z2, xe1 xe1Var, boolean z3, double d, boolean z4, boolean z5, boolean z6, ArrayList arrayList2, boolean z7, boolean z8, t2f t2fVar, gcf gcfVar) {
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
        this.d = v86Var == null ? new v86() : v86Var;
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
        this.F = t2fVar;
        this.G = gcfVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 2, this.a);
        o9f.n(parcel, 3, DesugarCollections.unmodifiableList(this.b));
        o9f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        o9f.k(parcel, 5, this.d, i);
        o9f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        o9f.k(parcel, 7, this.f, i);
        o9f.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        o9f.q(parcel, 9, 8);
        parcel.writeDouble(this.n);
        o9f.q(parcel, 10, 4);
        parcel.writeInt(this.r ? 1 : 0);
        o9f.q(parcel, 11, 4);
        parcel.writeInt(this.s ? 1 : 0);
        o9f.q(parcel, 12, 4);
        parcel.writeInt(this.w ? 1 : 0);
        o9f.n(parcel, 13, DesugarCollections.unmodifiableList(this.x));
        o9f.q(parcel, 14, 4);
        parcel.writeInt(this.y ? 1 : 0);
        o9f.q(parcel, 15, 4);
        parcel.writeInt(0);
        o9f.q(parcel, 16, 4);
        parcel.writeInt(this.E ? 1 : 0);
        o9f.k(parcel, 17, this.F, i);
        o9f.k(parcel, 18, this.G, i);
        o9f.s(parcel, r);
    }
}
