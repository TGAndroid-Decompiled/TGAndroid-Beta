package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class xu7 extends c4 {
    public static final Parcelable.Creator<xu7> CREATOR;
    public static final gie Z;
    public static final int[] a0;
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public final int Q;
    public final int R;
    public final int S;
    public final int T;
    public final int U;
    public final int V;
    public final c6e W;
    public final boolean X;
    public final boolean Y;
    public final ArrayList a;
    public final int[] b;
    public final long c;
    public final String d;
    public final int e;
    public final int f;
    public final int h;
    public final int n;
    public final int r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    static {
        gge ggeVar = sge.n;
        Object[] objArr = {"com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK", "com.google.android.gms.cast.framework.action.STOP_CASTING"};
        for (int i = 0; i < 2; i++) {
            if (objArr[i] == null) {
                b8d.i(io9.j(i, "at index "));
                return;
            }
        }
        Z = sge.z(2, objArr);
        a0 = new int[]{0, 1};
        CREATOR = new shd((byte) 5);
    }

    public xu7(List list, int[] iArr, long j, String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27, IBinder iBinder, boolean z, boolean z2) {
        c6e bcdVar;
        this.a = new ArrayList(list);
        this.b = Arrays.copyOf(iArr, iArr.length);
        this.c = j;
        this.d = str;
        this.e = i;
        this.f = i2;
        this.h = i3;
        this.n = i4;
        this.r = i5;
        this.s = i6;
        this.w = i7;
        this.x = i8;
        this.y = i9;
        this.E = i10;
        this.F = i11;
        this.G = i12;
        this.H = i13;
        this.I = i14;
        this.J = i15;
        this.K = i16;
        this.L = i17;
        this.M = i18;
        this.N = i19;
        this.O = i20;
        this.P = i21;
        this.Q = i22;
        this.R = i23;
        this.S = i24;
        this.T = i25;
        this.U = i26;
        this.V = i27;
        this.X = z;
        this.Y = z2;
        if (iBinder == null) {
            bcdVar = 0;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.INotificationActionsProvider");
            if (queryLocalInterface instanceof c6e) {
                bcdVar = (c6e) queryLocalInterface;
            } else {
                bcdVar = new bcd(iBinder, "com.google.android.gms.cast.framework.media.INotificationActionsProvider", (byte) 3);
            }
        }
        this.W = bcdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        IBinder iBinder;
        int r = q6f.r(parcel, 20293);
        q6f.n(parcel, 2, this.a);
        int[] iArr = this.b;
        q6f.g(parcel, 3, Arrays.copyOf(iArr, iArr.length));
        q6f.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        q6f.l(parcel, 5, this.d);
        q6f.q(parcel, 6, 4);
        parcel.writeInt(this.e);
        q6f.q(parcel, 7, 4);
        parcel.writeInt(this.f);
        q6f.q(parcel, 8, 4);
        parcel.writeInt(this.h);
        q6f.q(parcel, 9, 4);
        parcel.writeInt(this.n);
        q6f.q(parcel, 10, 4);
        parcel.writeInt(this.r);
        q6f.q(parcel, 11, 4);
        parcel.writeInt(this.s);
        q6f.q(parcel, 12, 4);
        parcel.writeInt(this.w);
        q6f.q(parcel, 13, 4);
        parcel.writeInt(this.x);
        q6f.q(parcel, 14, 4);
        parcel.writeInt(this.y);
        q6f.q(parcel, 15, 4);
        parcel.writeInt(this.E);
        q6f.q(parcel, 16, 4);
        parcel.writeInt(this.F);
        q6f.q(parcel, 17, 4);
        parcel.writeInt(this.G);
        q6f.q(parcel, 18, 4);
        parcel.writeInt(this.H);
        q6f.q(parcel, 19, 4);
        parcel.writeInt(this.I);
        q6f.q(parcel, 20, 4);
        parcel.writeInt(this.J);
        q6f.q(parcel, 21, 4);
        parcel.writeInt(this.K);
        q6f.q(parcel, 22, 4);
        parcel.writeInt(this.L);
        q6f.q(parcel, 23, 4);
        parcel.writeInt(this.M);
        q6f.q(parcel, 24, 4);
        parcel.writeInt(this.N);
        q6f.q(parcel, 25, 4);
        parcel.writeInt(this.O);
        q6f.q(parcel, 26, 4);
        parcel.writeInt(this.P);
        q6f.q(parcel, 27, 4);
        parcel.writeInt(this.Q);
        q6f.q(parcel, 28, 4);
        parcel.writeInt(this.R);
        q6f.q(parcel, 29, 4);
        parcel.writeInt(this.S);
        q6f.q(parcel, 30, 4);
        parcel.writeInt(this.T);
        q6f.q(parcel, 31, 4);
        parcel.writeInt(this.U);
        q6f.q(parcel, 32, 4);
        parcel.writeInt(this.V);
        c6e c6eVar = this.W;
        if (c6eVar == null) {
            iBinder = null;
        } else {
            iBinder = c6eVar.b;
        }
        q6f.f(parcel, 33, iBinder);
        q6f.q(parcel, 34, 4);
        parcel.writeInt(this.X ? 1 : 0);
        q6f.q(parcel, 35, 4);
        parcel.writeInt(this.Y ? 1 : 0);
        q6f.s(parcel, r);
    }
}
