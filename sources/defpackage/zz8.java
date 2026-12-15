package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class zz8 implements pra, xt5, co9, ml2, jq4, y59, r7a, OnCompleteListener, gz4, vz7, btc, WebMessageListenerBoundaryInterface, ri9, hja {
    public final byte a;
    public Object b;

    public zz8(Context context) {
        boolean isEmpty;
        this.a = (byte) 17;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.b = sharedPreferences;
        File file = new File(context.getNoBackupFilesDir(), "com.google.android.gms.appid-no-backup");
        if (!file.exists()) {
            try {
                if (file.createNewFile()) {
                    synchronized (this) {
                        isEmpty = sharedPreferences.getAll().isEmpty();
                    }
                    if (!isEmpty) {
                        Log.i("FirebaseMessaging", "App restored, clearing state");
                        h();
                    }
                }
            } catch (IOException e) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
                }
            }
        }
    }

    @Override
    public final void C(aia aiaVar, String str) {
        af1 af1Var = (af1) aiaVar;
    }

    @Override
    public final void D(aia aiaVar, String str) {
        pz6 pz6Var;
        af1 af1Var = (af1) aiaVar;
        bl6 bl6Var = qtd.i;
        qtd qtdVar = (qtd) this.b;
        bl6Var.b("onSessionStarted with transferType = %d", Integer.valueOf(qtdVar.e));
        if (qtdVar.a.E && qtdVar.e == 2) {
            if (qtdVar.h == null) {
                bl6Var.b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                ui9 a = qtdVar.a();
                if (a == null) {
                    bl6Var.b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    bl6Var.b("resume SessionState to current session", new Object[0]);
                    nja njaVar = qtdVar.h;
                    if (njaVar != null && (pz6Var = njaVar.a) != null) {
                        ui9.k.b("resume SessionState", new Object[0]);
                        j7f.e("Must be called from the main thread.");
                        if (!a.w()) {
                            ui9.t();
                        } else {
                            ui9.x(new ipd(a, pz6Var, (byte) 1));
                        }
                    }
                }
            }
        }
        qtdVar.c();
    }

    @Override
    public final fwb E0() {
        er9 er9Var = ((ro9) this.b).T;
        if (er9Var == null) {
            return null;
        }
        return er9Var.a.getTextSelectionHelper();
    }

    public final void I(ka kaVar) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        byte b = kaVar.a;
        if (b != 1) {
            if (b != 2) {
                if (b != 4) {
                    if (b != 8) {
                        return;
                    }
                    recyclerView.y.W(recyclerView, kaVar.b, kaVar.d);
                    return;
                }
                recyclerView.y.Z(recyclerView, kaVar.b, kaVar.d, kaVar.c);
                return;
            }
            recyclerView.y.X(recyclerView, kaVar.b, kaVar.d);
            return;
        }
        recyclerView.y.U(recyclerView, kaVar.b, kaVar.d);
    }

    public final void J(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int S = recyclerView.e.S();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < S; i6++) {
            View R = recyclerView.e.R(i6);
            eh9 W = RecyclerView.W(R);
            if (W != null && !W.r() && (i4 = W.c) >= i && i4 < i5) {
                W.a(2);
                if (obj == null) {
                    W.a(1024);
                } else if ((W.l & 1024) == 0) {
                    if (W.m == null) {
                        ArrayList arrayList = new ArrayList();
                        W.m = arrayList;
                        W.n = DesugarCollections.unmodifiableList(arrayList);
                    }
                    W.m.add(obj);
                }
                ((qg9) R.getLayoutParams()).c = true;
            }
        }
        yj2 yj2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) yj2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            eh9 eh9Var = (eh9) arrayList2.get(size);
            if (eh9Var != null && (i3 = eh9Var.c) >= i && i3 < i5) {
                eh9Var.a(2);
                yj2Var.g(size);
            }
        }
        recyclerView.z0 = true;
    }

    public final void K(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int S = recyclerView.e.S();
        for (int i3 = 0; i3 < S; i3++) {
            eh9 W = RecyclerView.W(recyclerView.e.R(i3));
            if (W != null && !W.r() && W.c >= i) {
                W.n(i2, false);
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            eh9 eh9Var = (eh9) arrayList.get(i4);
            if (eh9Var != null && eh9Var.c >= i) {
                eh9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override
    public final boolean K0(float f, float f2) {
        at9 at9Var = (at9) this.b;
        zs9 j0 = at9Var.j0(f, f2);
        j0 = (j0 == null || j0.b) ? null : null;
        at9Var.d0 = j0;
        if (j0 != null) {
            return true;
        }
        return false;
    }

    public final void L(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int S = recyclerView.e.S();
        int i10 = -1;
        if (i < i2) {
            i4 = i;
            i3 = i2;
            i5 = -1;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i11 = 0; i11 < S; i11++) {
            eh9 W = RecyclerView.W(recyclerView.e.R(i11));
            if (W != null && (i9 = W.c) >= i4 && i9 <= i3) {
                if (i9 == i) {
                    W.n(i2 - i, false);
                } else {
                    W.n(i5, false);
                }
                recyclerView.v0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        if (i < i2) {
            i7 = i;
            i6 = i2;
        } else {
            i6 = i;
            i7 = i2;
            i10 = 1;
        }
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            eh9 eh9Var = (eh9) arrayList.get(i12);
            if (eh9Var != null && (i8 = eh9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    eh9Var.n(i2 - i, false);
                } else {
                    eh9Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.y0 = true;
    }

    @Override
    public final void L0(CharSequence charSequence) {
        er9 er9Var = ((ro9) this.b).T;
        if (er9Var != null && charSequence != null && charSequence.length() > 0) {
            er9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final void M(float f, float f2) {
        cu9 cu9Var;
        sd2 sd2Var;
        at9 at9Var = (at9) this.b;
        zs9 zs9Var = at9Var.d0;
        if (zs9Var != null && (sd2Var = (cu9Var = at9Var.a).F) != null) {
            sd2Var.Z0(cu9Var.E, zs9Var.c);
        }
    }

    public final void O(int i) {
        boolean z;
        TLRPC.TL_exportedNoPaidMessagesToken c;
        z89 z89Var = ((v89) this.b).e;
        if (z89Var != null && z89Var.d != i) {
            boolean z2 = true;
            byte b = i;
            b = i;
            if (z89Var.c.d && i == 2) {
                b = 1;
            }
            z89Var.d = b;
            SharedPreferences.Editor edit = z89Var.f().edit();
            if (z89Var.d == 2) {
                z = true;
            } else {
                z = false;
            }
            edit.putBoolean("qrNoPaidPermanent", z).apply();
            byte b2 = z89Var.d;
            if (b2 == 0) {
                if (z89Var.n != 0) {
                    ConnectionsManager.getInstance(z89Var.a).cancelRequest(z89Var.n, true);
                    z89Var.n = 0;
                    return;
                }
                return;
            }
            if (b2 == 2 && (c = z89Var.c()) != null) {
                z89Var.f = c;
                z89Var.b.setFreeLink(z89Var.d(c));
            }
            if (z89Var.d != 1) {
                z2 = false;
            }
            z89Var.n(false, z2);
        }
    }

    @Override
    public final ewb P0() {
        return (ro9) this.b;
    }

    @Override
    public final boolean T0(View view, float f, float f2) {
        at9 at9Var = (at9) this.b;
        if (at9Var.d0 != null) {
            zs9 j0 = at9Var.j0(f, f2);
            zs9 zs9Var = at9Var.d0;
            if (j0 == zs9Var) {
                cu9 cu9Var = at9Var.a;
                sd2 sd2Var = cu9Var.F;
                if (sd2Var != null) {
                    sd2Var.x0(cu9Var.E, zs9Var.c);
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final wl0 V0() {
        return ((ro9) this.b).a;
    }

    @Override
    public final boolean Y0() {
        er9 er9Var = ((ro9) this.b).T;
        if (er9Var != null && er9Var.a.c5()) {
            return true;
        }
        return false;
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        dtc dtcVar = (dtc) this.b;
        View[] viewArr = dtcVar.e;
        if (i == 0) {
            if (viewArr[1] != null) {
                dtcVar.G();
                dtcVar.h.put(dtcVar.f[1], viewArr[1]);
                dtcVar.removeView(viewArr[1]);
                dtcVar.F(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            dtcVar.A(dtcVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (dtcVar.E) {
            dtcVar.F(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            View view2 = viewArr[0];
            dtcVar.F(view2, (-view2.getMeasuredWidth()) * f);
        } else {
            dtcVar.F(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            View view3 = viewArr[0];
            dtcVar.F(view3, view3.getMeasuredWidth() * f);
        }
        dtcVar.x(false);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 25:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                qid qidVar = (qid) ((zid) obj).k();
                Parcel c = qidVar.c();
                uhd.b(c, (mub) this.b);
                try {
                    qidVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 26:
                hjd hjdVar = new hjd((TaskCompletionSource) obj2);
                dkd dkdVar = (dkd) ((jjd) obj).k();
                String str = ((ijd) this.b).l;
                Parcel e = dkdVar.e();
                int i = ojd.a;
                e.writeStrongBinder(hjdVar);
                e.writeString(str);
                dkdVar.f(e, 2);
                return;
            case 27:
                a06 a06Var = (a06) this.b;
                nld nldVar = (nld) obj;
                nldVar.getClass();
                eld eldVar = new eld((TaskCompletionSource) obj2, (byte) 1);
                try {
                    msf msfVar = (msf) nldVar.k();
                    Bundle B = nldVar.B();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i2 = rwd.a;
                    obtain.writeInt(1);
                    a06Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(eldVar);
                    msfVar.a.transact(14, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e2) {
                    Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e2);
                    Bundle bundle = Bundle.EMPTY;
                    dbf.a(Status.h, Boolean.FALSE, eldVar.c);
                    return;
                }
            default:
                bxf bxfVar = (bxf) obj;
                qmd qmdVar = (qmd) bxfVar.k();
                lud ludVar = ((sud) this.b).l;
                Parcel R = qmdVar.R();
                awd.d(R, ludVar);
                qmdVar.W(R, 18);
                qmd qmdVar2 = (qmd) bxfVar.k();
                qmdVar2.W(qmdVar2.R(), 17);
                ((TaskCompletionSource) obj2).setResult(null);
                return;
        }
    }

    @Override
    public final boolean b() {
        dtc dtcVar = (dtc) this.b;
        if (!dtcVar.y && !dtcVar.I) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(int i, boolean z) {
        dtc dtcVar = (dtc) this.b;
        dtcVar.E = z;
        dtcVar.d = i;
        dtcVar.K(1);
        dtcVar.z(i, z);
        View[] viewArr = dtcVar.e;
        int i2 = 0;
        View view = viewArr[0];
        if (view != null) {
            i2 = view.getMeasuredWidth();
        }
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                dtcVar.F(view2, i2);
            } else {
                dtcVar.F(view2, -i2);
            }
        }
    }

    @Override
    public final void d(yo9 yo9Var) {
        er9 er9Var = ((ro9) this.b).T;
        if (er9Var != null) {
            jr9 jr9Var = er9Var.a;
            jr9Var.p4(yo9Var);
            jr9Var.q3.r(yo9Var, true);
        }
    }

    @Override
    public final void d1(int i, int i2) {
        xp9 xp9Var;
        er9 er9Var = ((ro9) this.b).T;
        if (er9Var != null && (xp9Var = er9Var.a.S3) != null) {
            xp9Var.f(i, i2);
        }
    }

    public final int e(int[] iArr, int i) {
        int[] iArr2;
        int[] iArr3;
        int i2;
        int i3;
        int i4;
        bz4 bz4Var = (bz4) this.b;
        if (iArr.length != 0) {
            int length = iArr.length;
            if (length > 1 && iArr[0] == 0) {
                int i5 = 1;
                while (i5 < length && iArr[i5] == 0) {
                    i5++;
                }
                if (i5 == length) {
                    iArr2 = new int[]{0};
                } else {
                    int i6 = length - i5;
                    int[] iArr4 = new int[i6];
                    System.arraycopy(iArr, i5, iArr4, 0, i6);
                    iArr2 = iArr4;
                }
            } else {
                iArr2 = iArr;
            }
            int[] iArr5 = new int[i];
            int i7 = 0;
            boolean z = true;
            while (i7 < i) {
                int i8 = bz4Var.a[(bz4Var.g ? 1 : 0) + i7];
                if (i8 == 0) {
                    i4 = iArr2[iArr2.length - 1];
                } else {
                    if (i8 == 1) {
                        i3 = 0;
                        for (int i9 : iArr2) {
                            bz4 bz4Var2 = bz4.h;
                            i3 ^= i9;
                        }
                    } else {
                        i3 = iArr2[0];
                        int length2 = iArr2.length;
                        for (int i10 = 1; i10 < length2; i10++) {
                            i3 = bz4Var.c(i8, i3) ^ iArr2[i10];
                        }
                    }
                    i4 = i3;
                }
                iArr5[(i - 1) - i7] = i4;
                if (i4 != 0) {
                    z = false;
                }
                i7++;
                z = z;
            }
            if (z) {
                return 0;
            }
            cz4 cz4Var = new cz4(bz4Var, iArr5);
            cz4 a = bz4Var.a(i, 1);
            cz4 cz4Var2 = bz4Var.c;
            if (a.d() >= cz4Var.d()) {
                a = cz4Var;
                cz4Var = a;
            }
            cz4 cz4Var3 = bz4Var.d;
            cz4 cz4Var4 = a;
            cz4 cz4Var5 = cz4Var;
            cz4 cz4Var6 = cz4Var4;
            cz4 cz4Var7 = cz4Var2;
            while ((cz4Var6.d() << 1) >= i) {
                if (!cz4Var6.e()) {
                    int b = bz4Var.b(cz4Var6.c(cz4Var6.d()));
                    cz4 cz4Var8 = cz4Var2;
                    while (cz4Var5.d() >= cz4Var6.d() && !cz4Var5.e()) {
                        int d = cz4Var5.d() - cz4Var6.d();
                        int c = bz4Var.c(cz4Var5.c(cz4Var5.d()), b);
                        cz4Var8 = cz4Var8.a(bz4Var.a(d, c));
                        cz4Var5 = cz4Var5.a(cz4Var6.h(d, c));
                    }
                    cz4 a2 = cz4Var8.g(cz4Var3).a(cz4Var7);
                    if (cz4Var5.d() < cz4Var6.d()) {
                        cz4 cz4Var9 = cz4Var5;
                        cz4Var5 = cz4Var6;
                        cz4Var6 = cz4Var9;
                        cz4Var7 = cz4Var3;
                        cz4Var3 = a2;
                    } else {
                        throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + cz4Var5 + ", rLast: " + cz4Var6);
                    }
                } else {
                    throw new Exception("r_{i-1} was zero");
                }
            }
            int c2 = cz4Var3.c(0);
            if (c2 != 0) {
                int b2 = bz4Var.b(c2);
                cz4[] cz4VarArr = {cz4Var3.f(b2), cz4Var6.f(b2)};
                cz4 cz4Var10 = cz4VarArr[0];
                cz4 cz4Var11 = cz4VarArr[1];
                int d2 = cz4Var10.d();
                if (d2 == 1) {
                    iArr3 = new int[]{cz4Var10.c(1)};
                } else {
                    int[] iArr6 = new int[d2];
                    int i11 = 0;
                    for (int i12 = 1; i12 < bz4Var.e && i11 < d2; i12++) {
                        if (cz4Var10.b(i12) == 0) {
                            iArr6[i11] = bz4Var.b(i12);
                            i11++;
                        }
                    }
                    if (i11 == d2) {
                        iArr3 = iArr6;
                    } else {
                        throw new Exception("Error locator degree does not match number of roots");
                    }
                }
                int length3 = iArr3.length;
                int[] iArr7 = new int[length3];
                for (int i13 = 0; i13 < length3; i13++) {
                    int b3 = bz4Var.b(iArr3[i13]);
                    int i14 = 1;
                    for (int i15 = 0; i15 < length3; i15++) {
                        if (i13 != i15) {
                            int c3 = bz4Var.c(iArr3[i15], b3);
                            if ((c3 & 1) == 0) {
                                i2 = c3 | 1;
                            } else {
                                i2 = c3 & (-2);
                            }
                            i14 = bz4Var.c(i14, i2);
                        }
                    }
                    int c4 = bz4Var.c(cz4Var11.b(b3), bz4Var.b(i14));
                    iArr7[i13] = c4;
                    if (bz4Var.g) {
                        iArr7[i13] = bz4Var.c(c4, b3);
                    }
                }
                for (int i16 = 0; i16 < iArr3.length; i16++) {
                    int length4 = iArr.length - 1;
                    int i17 = iArr3[i16];
                    if (i17 != 0) {
                        int i18 = length4 - bz4Var.b[i17];
                        if (i18 >= 0) {
                            iArr[i18] = iArr[i18] ^ iArr7[i16];
                        } else {
                            throw new Exception("Bad error location");
                        }
                    } else {
                        id8.h();
                        return 0;
                    }
                }
                return iArr3.length;
            }
            throw new Exception("sigmaTilde(0) was zero");
        }
        id8.h();
        return 0;
    }

    @Override
    public final void f(aia aiaVar, int i) {
        af1 af1Var = (af1) aiaVar;
        bl6 bl6Var = qtd.i;
        bl6Var.b("onSessionEnded with error = %d", Integer.valueOf(i));
        qtd qtdVar = (qtd) this.b;
        byte b = qtdVar.e;
        if (b == 0) {
            bl6Var.b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        } else if (qtdVar.h == null) {
            bl6Var.b("No need to notify with null sessionState", new Object[0]);
        } else {
            bl6Var.b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(b), qtdVar.h);
            Iterator it = new HashSet(qtdVar.b).iterator();
            while (it.hasNext()) {
                o2f o2fVar = (o2f) it.next();
                byte b2 = qtdVar.e;
                switch (o2fVar.a) {
                    case 0:
                        u7f.j.b("onTransferred with type = %d", Integer.valueOf(b2));
                        u7f u7fVar = (u7f) o2fVar.b;
                        u7fVar.c();
                        njf b3 = u7fVar.c.b(u7fVar.g);
                        bjf m = cjf.m(b3.d());
                        m.c();
                        cjf.v((cjf) m.b, b2);
                        b3.e((cjf) m.a());
                        u7fVar.a.a((pjf) b3.a(), 231);
                        u7fVar.i = false;
                        u7fVar.g = null;
                        break;
                }
            }
        }
        if (qtdVar.e == 2) {
            return;
        }
        qtdVar.c();
    }

    @Override
    public final java.lang.Object g(defpackage.kq4 r5, defpackage.qz2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz8.g(kq4, qz2):java.lang.Object");
    }

    @Override
    public final Object mo22get() {
        return new uia((eja) ((y59) this.b).mo22get());
    }

    @Override
    public final CharSequence getContentDescription() {
        rmc rmcVar;
        rwa rwaVar = (rwa) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(rwaVar.s)) {
                sb.append(rwaVar.s);
            }
            qwa qwaVar = rwaVar.r;
            if (qwaVar != null && (rmcVar = qwaVar.e) != null) {
                CharSequence charSequence = (CharSequence) rmcVar.f(0, Integer.valueOf(rwaVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) rwaVar.r.e.f(-1, Integer.valueOf(rwaVar.r.b()));
                CharSequence charSequence3 = (CharSequence) rwaVar.r.e.f(1, Integer.valueOf(rwaVar.r.a()));
                if (!TextUtils.isEmpty(charSequence2) && !TextUtils.isEmpty(charSequence3)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence2);
                    sb.append(" – ");
                    sb.append(charSequence3);
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
            return null;
        } catch (Throwable th) {
            bg4.g(th, true);
            return rwaVar.s;
        }
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    public final synchronized void h() {
        ((SharedPreferences) this.b).edit().clear().commit();
    }

    @Override
    public final void i() {
        ((dtc) this.b).q();
    }

    @Override
    public final boolean i0() {
        return true;
    }

    @Override
    public final void j(aia aiaVar) {
        af1 af1Var = (af1) aiaVar;
    }

    @Override
    public final void k(boolean z, float f) {
        int[] iArr;
        int round;
        rwa rwaVar = (rwa) this.b;
        qwa qwaVar = rwaVar.r;
        if (qwaVar != null && rwaVar.n != null) {
            if (qwaVar.c != null) {
                double length = f * (iArr.length - 1);
                int j = Utilities.j((int) Math.floor(length), rwaVar.r.c.length - 1, 0);
                int j2 = Utilities.j((int) Math.ceil(length), rwaVar.r.c.length - 1, 0);
                int[] iArr2 = rwaVar.r.c;
                round = Math.round(bm.X1(Math.round(((float) (length - Math.floor(length))) * rwaVar.r.d) / rwaVar.r.d, iArr2[j], iArr2[j2]));
            } else {
                round = Math.round(((rwaVar.r.a() - rwaVar.r.b()) * f) + qwaVar.b());
            }
            int i = rwaVar.h;
            if (i != Integer.MIN_VALUE) {
                round = Math.max(round, i);
            }
            int i2 = rwaVar.f;
            if (i2 != round) {
                if (rwaVar.c(i2) != rwaVar.c(round)) {
                    bm.Z3(rwaVar.e);
                }
                rwaVar.f = round;
                rwaVar.e(round, true);
                xmc xmcVar = rwaVar.n;
                if (xmcVar != null) {
                    xmcVar.a(Integer.valueOf(rwaVar.f));
                }
            }
        }
    }

    @Override
    public final void l(aia aiaVar, int i) {
        af1 af1Var = (af1) aiaVar;
    }

    @Override
    public final void m0() {
        at9 at9Var = (at9) this.b;
        at9Var.m0(at9Var.d0);
    }

    @Override
    public final void m1() {
        er9 er9Var = ((ro9) this.b).T;
        if (er9Var != null) {
            jr9 jr9Var = er9Var.a;
            xp9 xp9Var = jr9Var.S3;
            if (xp9Var != null) {
                xp9Var.g();
            }
            jr9Var.q3.onContentChanged();
        }
    }

    @Override
    public final boolean m2() {
        return true;
    }

    @Override
    public final void n2() {
        er9 er9Var = ((ro9) this.b).T;
        if (er9Var != null) {
            er9Var.a.d4();
        }
    }

    @Override
    public final void o(float f, float f2) {
        at9 at9Var = (at9) this.b;
        zs9 j0 = at9Var.j0(f, f2);
        zs9 zs9Var = at9Var.d0;
        if (j0 != zs9Var) {
            zs9Var = null;
        }
        at9Var.m0(zs9Var);
    }

    @Override
    public final void onComplete(Task task) {
        jc1 jc1Var = (jc1) this.b;
        Exception exception = task.getException();
        if (exception == null) {
            if (task.isCanceled()) {
                jc1Var.m(null);
                return;
            } else {
                jc1Var.resumeWith(task.getResult());
                return;
            }
        }
        jc1Var.resumeWith(new an9(exception));
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((w0c) this.b).c;
        if (scroller != null) {
            scroller.abortAnimation();
            return true;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        w0c w0cVar = (w0c) this.b;
        Scroller scroller = w0cVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
            w0cVar.c.fling((int) w0cVar.Z1, 0, Math.round(-f), Math.round(f2), 0, (int) w0cVar.Y1, 0, Integer.MAX_VALUE);
            w0cVar.z0.postInvalidate();
            return true;
        }
        return true;
    }

    @Override
    public final void onPostMessage(android.webkit.WebView r8, java.lang.reflect.InvocationHandler r9, android.net.Uri r10, boolean r11, java.lang.reflect.InvocationHandler r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz8.onPostMessage(android.webkit.WebView, java.lang.reflect.InvocationHandler, android.net.Uri, boolean, java.lang.reflect.InvocationHandler):void");
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        w0c w0cVar = (w0c) this.b;
        Scroller scroller = w0cVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        w0cVar.Z1 = Utilities.i(w0cVar.Z1 + f, w0cVar.Y1, 0.0f);
        w0cVar.Y0();
        w0cVar.z0.invalidate();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void p() {
        ro9 ro9Var = (ro9) this.b;
        er9 er9Var = ro9Var.T;
        if (er9Var != null) {
            er9Var.a.a4(ro9Var.a);
        }
    }

    @Override
    public final int p0() {
        qwa qwaVar = ((rwa) this.b).r;
        if (qwaVar == null) {
            return 0;
        }
        int[] iArr = qwaVar.c;
        if (iArr != null) {
            return (iArr.length - 1) * qwaVar.d;
        }
        return qwaVar.a() - qwaVar.b();
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
        switch (this.a) {
            case 1:
                g29 g29Var = ((j29) this.b).h.H0;
                if (g29Var != null) {
                    g29Var.d();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void r(aia aiaVar) {
        af1 af1Var = (af1) aiaVar;
    }

    @Override
    public final void r0() {
        at9 at9Var = (at9) this.b;
        at9Var.m0(null);
        at9Var.d0 = null;
    }

    @Override
    public final ndd r1(View view, ndd nddVar) {
        s3c s3cVar = (s3c) this.b;
        uw5 g = nddVar.a.g(519);
        s3cVar.n = g;
        s3cVar.c.setPadding(g.a, g.b, g.c, g.d);
        s3cVar.b.requestLayout();
        return ndd.b;
    }

    @Override
    public final boolean s(int i) {
        vsc vscVar = ((dtc) this.b).M;
        if (vscVar == null) {
            return false;
        }
        return vscVar.c(i);
    }

    @Override
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        db9 y;
        switch (this.a) {
            case 1:
                return;
            default:
                boolean[] zArr = (boolean[]) this.b;
                if (z && (y = imageReceiver.y()) != null && !zArr[0]) {
                    y.J(0, false, false);
                    bm.f3(new f05(y, (byte) 0));
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    @Override
    public final void u(aia aiaVar, boolean z) {
        af1 af1Var = (af1) aiaVar;
    }

    @Override
    public final void w(aia aiaVar, int i) {
        af1 af1Var = (af1) aiaVar;
    }

    @Override
    public final void x(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final void y(aia aiaVar, int i) {
        af1 af1Var = (af1) aiaVar;
    }

    @Override
    public final void z(ArrayList arrayList) {
        vsc vscVar = ((dtc) this.b).M;
        if (vscVar == null) {
            return;
        }
        vscVar.a(arrayList);
    }

    @Override
    public final void A() {
    }

    @Override
    public final void B() {
    }

    @Override
    public final void F() {
    }

    private final void N(ImageReceiver imageReceiver) {
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    private final void G(int i, Drawable drawable) {
    }

    private final void H(int i, Drawable drawable) {
    }

    @Override
    public final void n(View view, float f, float f2) {
    }

    @Override
    public final void v(View view, float f, float f2) {
    }

    @Override
    public final void v1(View view, float f, float f2) {
    }

    public zz8(kx8 kx8Var) {
        this.a = (byte) 3;
        this.b = (wud) kx8Var.b;
    }

    public zz8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public zz8(byte b) {
        this.a = b;
    }

    public zz8(ArrayList arrayList) {
        this.a = (byte) 15;
        this.b = DesugarCollections.unmodifiableList(arrayList);
    }

    private final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
