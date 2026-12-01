package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
public final class zd1 extends c4 {
    public static final Parcelable.Creator<zd1> CREATOR;
    public static final kxe H = new kxe(false);
    public static final w6f I = new w6f(0);
    public static final xd1 J;
    public final boolean E;
    public final kxe F;
    public w6f G;
    public final String a;
    public final ArrayList b;
    public final boolean c;
    public final i56 d;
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
        new ts7(ts7.Z, ts7.a0, 10000L, null, k0f.a("smallIconDrawableResId"), k0f.a("stopLiveStreamDrawableResId"), k0f.a("pauseDrawableResId"), k0f.a("playDrawableResId"), k0f.a("skipNextDrawableResId"), k0f.a("skipPrevDrawableResId"), k0f.a("forwardDrawableResId"), k0f.a("forward10DrawableResId"), k0f.a("forward30DrawableResId"), k0f.a("rewindDrawableResId"), k0f.a("rewind10DrawableResId"), k0f.a("rewind30DrawableResId"), k0f.a("disconnectDrawableResId"), k0f.a("notificationImageSizeDimenResId"), k0f.a("castingToDeviceStringResId"), k0f.a("stopLiveStreamStringResId"), k0f.a("pauseStringResId"), k0f.a("playStringResId"), k0f.a("skipNextStringResId"), k0f.a("skipPrevStringResId"), k0f.a("forwardStringResId"), k0f.a("forward10StringResId"), k0f.a("forward30StringResId"), k0f.a("rewindStringResId"), k0f.a("rewind10StringResId"), k0f.a("rewind30StringResId"), k0f.a("disconnectStringResId"), null, false, false);
        J = new xd1("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new kaf((byte) 7);
    }

    public zd1(String str, ArrayList arrayList, boolean z, i56 i56Var, boolean z2, xd1 xd1Var, boolean z3, double d, boolean z4, boolean z5, boolean z6, ArrayList arrayList2, boolean z7, boolean z8, kxe kxeVar, w6f w6fVar) {
        this.a = true == TextUtils.isEmpty(str) ? "" : str;
        int size = arrayList == null ? 0 : arrayList.size();
        ArrayList arrayList3 = new ArrayList(size);
        this.b = arrayList3;
        if (size > 0) {
            arrayList3.addAll(arrayList);
        }
        this.c = z;
        this.d = i56Var == null ? new i56() : i56Var;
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
        this.F = kxeVar;
        this.G = w6fVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.a);
        x3f.n(parcel, 3, DesugarCollections.unmodifiableList(this.b));
        x3f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        x3f.k(parcel, 5, this.d, i);
        x3f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        x3f.k(parcel, 7, this.f, i);
        x3f.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        x3f.q(parcel, 9, 8);
        parcel.writeDouble(this.n);
        x3f.q(parcel, 10, 4);
        parcel.writeInt(this.r ? 1 : 0);
        x3f.q(parcel, 11, 4);
        parcel.writeInt(this.s ? 1 : 0);
        x3f.q(parcel, 12, 4);
        parcel.writeInt(this.w ? 1 : 0);
        x3f.n(parcel, 13, DesugarCollections.unmodifiableList(this.x));
        x3f.q(parcel, 14, 4);
        parcel.writeInt(this.y ? 1 : 0);
        x3f.q(parcel, 15, 4);
        parcel.writeInt(0);
        x3f.q(parcel, 16, 4);
        parcel.writeInt(this.E ? 1 : 0);
        x3f.k(parcel, 17, this.F, i);
        x3f.k(parcel, 18, this.G, i);
        x3f.s(parcel, r);
    }
}
