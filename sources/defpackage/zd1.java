package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
public final class zd1 extends c4 {
    public static final Parcelable.Creator<zd1> CREATOR;
    public static final hxe H = new hxe(false);
    public static final t6f I = new t6f(0);
    public static final xd1 J;
    public final boolean E;
    public final hxe F;
    public t6f G;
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
        new qs7(qs7.Z, qs7.a0, 10000L, null, h0f.a("smallIconDrawableResId"), h0f.a("stopLiveStreamDrawableResId"), h0f.a("pauseDrawableResId"), h0f.a("playDrawableResId"), h0f.a("skipNextDrawableResId"), h0f.a("skipPrevDrawableResId"), h0f.a("forwardDrawableResId"), h0f.a("forward10DrawableResId"), h0f.a("forward30DrawableResId"), h0f.a("rewindDrawableResId"), h0f.a("rewind10DrawableResId"), h0f.a("rewind30DrawableResId"), h0f.a("disconnectDrawableResId"), h0f.a("notificationImageSizeDimenResId"), h0f.a("castingToDeviceStringResId"), h0f.a("stopLiveStreamStringResId"), h0f.a("pauseStringResId"), h0f.a("playStringResId"), h0f.a("skipNextStringResId"), h0f.a("skipPrevStringResId"), h0f.a("forwardStringResId"), h0f.a("forward10StringResId"), h0f.a("forward30StringResId"), h0f.a("rewindStringResId"), h0f.a("rewind10StringResId"), h0f.a("rewind30StringResId"), h0f.a("disconnectStringResId"), null, false, false);
        J = new xd1("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new haf((byte) 7);
    }

    public zd1(String str, ArrayList arrayList, boolean z, h56 h56Var, boolean z2, xd1 xd1Var, boolean z3, double d, boolean z4, boolean z5, boolean z6, ArrayList arrayList2, boolean z7, boolean z8, hxe hxeVar, t6f t6fVar) {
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
        this.F = hxeVar;
        this.G = t6fVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 2, this.a);
        u3f.n(parcel, 3, DesugarCollections.unmodifiableList(this.b));
        u3f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        u3f.k(parcel, 5, this.d, i);
        u3f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        u3f.k(parcel, 7, this.f, i);
        u3f.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        u3f.q(parcel, 9, 8);
        parcel.writeDouble(this.n);
        u3f.q(parcel, 10, 4);
        parcel.writeInt(this.r ? 1 : 0);
        u3f.q(parcel, 11, 4);
        parcel.writeInt(this.s ? 1 : 0);
        u3f.q(parcel, 12, 4);
        parcel.writeInt(this.w ? 1 : 0);
        u3f.n(parcel, 13, DesugarCollections.unmodifiableList(this.x));
        u3f.q(parcel, 14, 4);
        parcel.writeInt(this.y ? 1 : 0);
        u3f.q(parcel, 15, 4);
        parcel.writeInt(0);
        u3f.q(parcel, 16, 4);
        parcel.writeInt(this.E ? 1 : 0);
        u3f.k(parcel, 17, this.F, i);
        u3f.k(parcel, 18, this.G, i);
        u3f.s(parcel, r);
    }
}
