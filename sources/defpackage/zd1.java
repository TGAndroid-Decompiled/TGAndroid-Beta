package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
public final class zd1 extends c4 {
    public static final Parcelable.Creator<zd1> CREATOR;
    public static final lxe H = new lxe(false);
    public static final x6f I = new x6f(0);
    public static final xd1 J;
    public final boolean E;
    public final lxe F;
    public x6f G;
    public final String a;
    public final ArrayList b;
    public final boolean c;
    public final h56 d;
    public final boolean e;
    public final xd1 f;
    public final boolean h;
    public final double n;
    public final boolean r;
    public final boolean s;
    public final boolean w;
    public final ArrayList x;
    public final boolean y;

    static {
        new us7(us7.Z, us7.a0, 10000L, null, l0f.a("smallIconDrawableResId"), l0f.a("stopLiveStreamDrawableResId"), l0f.a("pauseDrawableResId"), l0f.a("playDrawableResId"), l0f.a("skipNextDrawableResId"), l0f.a("skipPrevDrawableResId"), l0f.a("forwardDrawableResId"), l0f.a("forward10DrawableResId"), l0f.a("forward30DrawableResId"), l0f.a("rewindDrawableResId"), l0f.a("rewind10DrawableResId"), l0f.a("rewind30DrawableResId"), l0f.a("disconnectDrawableResId"), l0f.a("notificationImageSizeDimenResId"), l0f.a("castingToDeviceStringResId"), l0f.a("stopLiveStreamStringResId"), l0f.a("pauseStringResId"), l0f.a("playStringResId"), l0f.a("skipNextStringResId"), l0f.a("skipPrevStringResId"), l0f.a("forwardStringResId"), l0f.a("forward10StringResId"), l0f.a("forward30StringResId"), l0f.a("rewindStringResId"), l0f.a("rewind10StringResId"), l0f.a("rewind30StringResId"), l0f.a("disconnectStringResId"), null, false, false);
        J = new xd1("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new laf((byte) 7);
    }

    public zd1(String str, ArrayList arrayList, boolean z, h56 h56Var, boolean z2, xd1 xd1Var, boolean z3, double d, boolean z4, boolean z5, boolean z6, ArrayList arrayList2, boolean z7, boolean z8, lxe lxeVar, x6f x6fVar) {
        this.a = true == TextUtils.isEmpty(str) ? "" : str;
        int size = arrayList == null ? 0 : arrayList.size();
        ArrayList arrayList3 = new ArrayList(size);
        this.b = arrayList3;
        if (size > 0) {
            arrayList3.addAll(arrayList);
        }
        this.c = z;
        this.d = h56Var == null ? new h56() : h56Var;
        this.e = z2;
        this.f = xd1Var;
        this.h = z3;
        this.n = d;
        this.r = z4;
        this.s = z5;
        this.w = z6;
        this.x = arrayList2;
        this.y = z7;
        this.E = z8;
        this.F = lxeVar;
        this.G = x6fVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.n(parcel, 3, DesugarCollections.unmodifiableList(this.b));
        y3f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        y3f.k(parcel, 5, this.d, i);
        y3f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        y3f.k(parcel, 7, this.f, i);
        y3f.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        y3f.q(parcel, 9, 8);
        parcel.writeDouble(this.n);
        y3f.q(parcel, 10, 4);
        parcel.writeInt(this.r ? 1 : 0);
        y3f.q(parcel, 11, 4);
        parcel.writeInt(this.s ? 1 : 0);
        y3f.q(parcel, 12, 4);
        parcel.writeInt(this.w ? 1 : 0);
        y3f.n(parcel, 13, DesugarCollections.unmodifiableList(this.x));
        y3f.q(parcel, 14, 4);
        parcel.writeInt(this.y ? 1 : 0);
        y3f.q(parcel, 15, 4);
        parcel.writeInt(0);
        y3f.q(parcel, 16, 4);
        parcel.writeInt(this.E ? 1 : 0);
        y3f.k(parcel, 17, this.F, i);
        y3f.k(parcel, 18, this.G, i);
        y3f.s(parcel, r);
    }
}
