package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
public final class ze1 extends c4 {
    public static final Parcelable.Creator<ze1> CREATOR;
    public static final v2f H = new v2f(false);
    public static final icf I = new icf(0);
    public static final xe1 J;
    public final boolean E;
    public final v2f F;
    public icf G;
    public final String a;
    public final ArrayList b;
    public final boolean c;
    public final x86 d;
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
        new ax7(ax7.Z, ax7.a0, 10000L, null, a6f.a("smallIconDrawableResId"), a6f.a("stopLiveStreamDrawableResId"), a6f.a("pauseDrawableResId"), a6f.a("playDrawableResId"), a6f.a("skipNextDrawableResId"), a6f.a("skipPrevDrawableResId"), a6f.a("forwardDrawableResId"), a6f.a("forward10DrawableResId"), a6f.a("forward30DrawableResId"), a6f.a("rewindDrawableResId"), a6f.a("rewind10DrawableResId"), a6f.a("rewind30DrawableResId"), a6f.a("disconnectDrawableResId"), a6f.a("notificationImageSizeDimenResId"), a6f.a("castingToDeviceStringResId"), a6f.a("stopLiveStreamStringResId"), a6f.a("pauseStringResId"), a6f.a("playStringResId"), a6f.a("skipNextStringResId"), a6f.a("skipPrevStringResId"), a6f.a("forwardStringResId"), a6f.a("forward10StringResId"), a6f.a("forward30StringResId"), a6f.a("rewindStringResId"), a6f.a("rewind10StringResId"), a6f.a("rewind30StringResId"), a6f.a("disconnectStringResId"), null, false, false);
        J = new xe1("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new wff((byte) 7);
    }

    public ze1(String str, ArrayList arrayList, boolean z, x86 x86Var, boolean z2, xe1 xe1Var, boolean z3, double d, boolean z4, boolean z5, boolean z6, ArrayList arrayList2, boolean z7, boolean z8, v2f v2fVar, icf icfVar) {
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
        this.d = x86Var == null ? new x86() : x86Var;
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
        this.F = v2fVar;
        this.G = icfVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 2, this.a);
        q9f.n(parcel, 3, DesugarCollections.unmodifiableList(this.b));
        q9f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        q9f.k(parcel, 5, this.d, i);
        q9f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        q9f.k(parcel, 7, this.f, i);
        q9f.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        q9f.q(parcel, 9, 8);
        parcel.writeDouble(this.n);
        q9f.q(parcel, 10, 4);
        parcel.writeInt(this.r ? 1 : 0);
        q9f.q(parcel, 11, 4);
        parcel.writeInt(this.s ? 1 : 0);
        q9f.q(parcel, 12, 4);
        parcel.writeInt(this.w ? 1 : 0);
        q9f.n(parcel, 13, DesugarCollections.unmodifiableList(this.x));
        q9f.q(parcel, 14, 4);
        parcel.writeInt(this.y ? 1 : 0);
        q9f.q(parcel, 15, 4);
        parcel.writeInt(0);
        q9f.q(parcel, 16, 4);
        parcel.writeInt(this.E ? 1 : 0);
        q9f.k(parcel, 17, this.F, i);
        q9f.k(parcel, 18, this.G, i);
        q9f.s(parcel, r);
    }
}
