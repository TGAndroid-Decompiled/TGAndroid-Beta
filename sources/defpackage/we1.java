package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
public final class we1 extends c4 {
    public static final Parcelable.Creator<we1> CREATOR;
    public static final x0f H = new x0f(false);
    public static final kaf I = new kaf(0);
    public static final ue1 J;
    public final boolean E;
    public final x0f F;
    public kaf G;
    public final String a;
    public final ArrayList b;
    public final boolean c;
    public final y76 d;
    public final boolean e;
    public final ue1 f;
    public final boolean h;
    public final double n;
    public final boolean r;
    public final boolean s;
    public final boolean w;
    public final ArrayList x;
    public final boolean y;

    static {
        new jw7(jw7.Z, jw7.a0, 10000L, null, b4f.a("smallIconDrawableResId"), b4f.a("stopLiveStreamDrawableResId"), b4f.a("pauseDrawableResId"), b4f.a("playDrawableResId"), b4f.a("skipNextDrawableResId"), b4f.a("skipPrevDrawableResId"), b4f.a("forwardDrawableResId"), b4f.a("forward10DrawableResId"), b4f.a("forward30DrawableResId"), b4f.a("rewindDrawableResId"), b4f.a("rewind10DrawableResId"), b4f.a("rewind30DrawableResId"), b4f.a("disconnectDrawableResId"), b4f.a("notificationImageSizeDimenResId"), b4f.a("castingToDeviceStringResId"), b4f.a("stopLiveStreamStringResId"), b4f.a("pauseStringResId"), b4f.a("playStringResId"), b4f.a("skipNextStringResId"), b4f.a("skipPrevStringResId"), b4f.a("forwardStringResId"), b4f.a("forward10StringResId"), b4f.a("forward30StringResId"), b4f.a("rewindStringResId"), b4f.a("rewind10StringResId"), b4f.a("rewind30StringResId"), b4f.a("disconnectStringResId"), null, false, false);
        J = new ue1("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new ydf((byte) 7);
    }

    public we1(String str, ArrayList arrayList, boolean z, y76 y76Var, boolean z2, ue1 ue1Var, boolean z3, double d, boolean z4, boolean z5, boolean z6, ArrayList arrayList2, boolean z7, boolean z8, x0f x0fVar, kaf kafVar) {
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
        this.d = y76Var == null ? new y76() : y76Var;
        this.e = z2;
        this.f = ue1Var;
        this.h = z3;
        this.n = d;
        this.r = z4;
        this.s = z5;
        this.w = z6;
        this.x = arrayList2;
        this.y = z7;
        this.E = z8;
        this.F = x0fVar;
        this.G = kafVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 2, this.a);
        r7f.n(parcel, 3, DesugarCollections.unmodifiableList(this.b));
        r7f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        r7f.k(parcel, 5, this.d, i);
        r7f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        r7f.k(parcel, 7, this.f, i);
        r7f.q(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        r7f.q(parcel, 9, 8);
        parcel.writeDouble(this.n);
        r7f.q(parcel, 10, 4);
        parcel.writeInt(this.r ? 1 : 0);
        r7f.q(parcel, 11, 4);
        parcel.writeInt(this.s ? 1 : 0);
        r7f.q(parcel, 12, 4);
        parcel.writeInt(this.w ? 1 : 0);
        r7f.n(parcel, 13, DesugarCollections.unmodifiableList(this.x));
        r7f.q(parcel, 14, 4);
        parcel.writeInt(this.y ? 1 : 0);
        r7f.q(parcel, 15, 4);
        parcel.writeInt(0);
        r7f.q(parcel, 16, 4);
        parcel.writeInt(this.E ? 1 : 0);
        r7f.k(parcel, 17, this.F, i);
        r7f.k(parcel, 18, this.G, i);
        r7f.s(parcel, r);
    }
}
