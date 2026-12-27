package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class zs9 extends d01 {
    public static final int u1 = 0;
    public final zt1 k1;
    public final Paint l1;
    public int m1;
    public final boolean n1;
    public final boolean o1;
    public final boolean p1;
    public final ArrayList q1;
    public final byte[] r1;
    public final long s1;
    public ws9 t1;

    public zs9(boolean z, Context context, krd krdVar, long j, boolean z2, boolean z3, ArrayList arrayList, byte[] bArr) {
        super(1, krdVar, context, true);
        Paint paint = new Paint(1);
        this.l1 = paint;
        this.n1 = z;
        this.q1 = arrayList;
        this.o1 = z2;
        this.p1 = z3;
        this.r1 = bArr;
        this.s1 = j;
        int i = ord.b5;
        paint.setColor(ord.u0(i, krdVar));
        G(i);
        this.m1 = this.I0;
        this.R0 = true;
        this.S0 = true;
        this.b = new vs9(this, context);
        zt1 zt1Var = new zt1((byte) 7, context, this);
        this.k1 = zt1Var;
        int i2 = this.v0;
        zt1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(zt1Var, tzg.e(-1, -1, 119));
        zt1Var.setAdapter(new wp0((byte) 5, context, this));
        if (arrayList == null && bArr == null) {
            if (z) {
                F0(null);
            } else {
                E0(null);
            }
        }
    }

    public static void A0(int i, Context context, x51 x51Var, long j) {
        z0(i, context, j, false, false, new ArrayList(), x51Var, null, new byte[0], null, null);
    }

    public static void B0(long j, e eVar) {
        int currentAccount = eVar.getCurrentAccount();
        Context context = eVar.getContext();
        if (context == null) {
            return;
        }
        z0(currentAccount, context, j, false, false, new ArrayList(), null, null, new byte[0], null, null);
    }

    public static void C0(rx1 rx1Var, vh7 vh7Var) {
        int i1;
        int currentAccount = rx1Var.getCurrentAccount();
        Activity parentActivity = rx1Var.getParentActivity();
        if (parentActivity == null) {
            return;
        }
        if (vh7.o3(vh7Var.k)) {
            i1 = vh7Var.T0();
        } else {
            i1 = vh7Var.i1();
        }
        z0(currentAccount, parentActivity, vh7.E0(vh7Var.k), false, vh7.o3(vh7Var.k), new ArrayList(Collections.singleton(Integer.valueOf(i1))), x51.b0(rx1Var), rx1Var.getResourceProvider(), new byte[0], null, null);
    }

    public static void D0(rx1 rx1Var, vh7 vh7Var, krd krdVar) {
        if (rx1Var != null) {
            int currentAccount = rx1Var.getCurrentAccount();
            Activity parentActivity = rx1Var.getParentActivity();
            long a = rx1Var.a();
            if (parentActivity == null) {
                return;
            }
            ?? tLMethod = new TLMethod();
            byte[] bArr = vh7Var.R0;
            tLMethod.random_id = bArr;
            tLMethod.option = new byte[0];
            ConnectionsManager.getInstance(currentAccount).sendRequest(tLMethod, new pu0(parentActivity, krdVar, a, bArr, rx1Var, vh7Var, currentAccount));
        }
    }

    public static void z0(int i, final Context context, final long j, final boolean z, final boolean z2, final ArrayList arrayList, final x51 x51Var, final krd krdVar, byte[] bArr, String str, final qhe qheVar) {
        u9d u9dVar;
        if (context != null) {
            final boolean[] zArr = {false};
            String str2 = "";
            if (z) {
                xid xidVar = new xid();
                xidVar.peer = kq7.w1(i).n1(j);
                xidVar.id.addAll(arrayList);
                xidVar.option = bArr;
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                xidVar.message = str2;
                u9dVar = xidVar;
            } else if (z2) {
                ?? tLMethod = new TLMethod();
                tLMethod.peer = kq7.w1(i).n1(j);
                if (!arrayList.isEmpty()) {
                    tLMethod.id = ((Integer) arrayList.get(0)).intValue();
                }
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                tLMethod.message = str2;
                tLMethod.option = bArr;
                u9dVar = tLMethod;
            } else {
                u9d u9dVar2 = new u9d();
                u9dVar2.peer = kq7.w1(i).n1(j);
                u9dVar2.id.addAll(arrayList);
                u9dVar2.option = bArr;
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                u9dVar2.message = str2;
                u9dVar = u9dVar2;
            }
            ConnectionsManager.getInstance(i).sendRequestTyped(u9dVar, new oc((byte) 0), new jhe() {
                @Override
                public final void a(Object obj, Object obj2) {
                    n7c n7cVar = (n7c) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    boolean z3 = n7cVar instanceof p7c;
                    boolean[] zArr2 = zArr;
                    qhe qheVar2 = qheVar;
                    if (!z3 && !(n7cVar instanceof o7c)) {
                        an.i3(new ps9((byte) 1, qheVar2, zArr2), 200L);
                        return;
                    }
                    zs9 zs9Var = new zs9(false, context, krdVar, j, z, z2, arrayList, null);
                    if (z3) {
                        zs9Var.E0((p7c) n7cVar);
                    } else if (n7cVar instanceof o7c) {
                        o7c o7cVar = (o7c) n7cVar;
                        View[] viewPages = zs9Var.k1.getViewPages();
                        View view = viewPages[0];
                        if (view instanceof ys9) {
                            ((ys9) view).a(0);
                            zs9Var.b.post(new wg9(viewPages, o7cVar, (byte) 18));
                        }
                        View view2 = viewPages[1];
                        if (view2 instanceof ys9) {
                            ((ys9) view2).a(1);
                        }
                    }
                    zs9Var.t1 = new sh8(zArr2, qheVar2, x51Var, false, (byte) 3);
                    zs9Var.m(new ps9((byte) 0, qheVar2, zArr2));
                    zs9Var.show();
                }
            });
        }
    }

    public final void E0(p7c p7cVar) {
        View[] viewPages = this.k1.getViewPages();
        View view = viewPages[0];
        if (view instanceof ys9) {
            ((ys9) view).a(0);
            this.b.post(new wg9(viewPages, p7cVar, (byte) 17));
        }
        View view2 = viewPages[1];
        if (view2 instanceof ys9) {
            ((ys9) view2).a(1);
        }
    }

    public final void F0(tic ticVar) {
        View[] viewPages = this.k1.getViewPages();
        View view = viewPages[0];
        if (view instanceof ys9) {
            ((ys9) view).a(0);
            this.b.post(new wg9(viewPages, ticVar, (byte) 16));
        }
        View view2 = viewPages[1];
        if (view2 instanceof ys9) {
            ((ys9) view2).a(1);
        }
    }

    public final void G0(CharSequence charSequence, byte[] bArr, String str) {
        u9d u9dVar;
        if (this.n1) {
            ?? tLMethod = new TLMethod();
            tLMethod.random_id = this.r1;
            tLMethod.option = bArr;
            u9dVar = tLMethod;
        } else {
            boolean z = this.o1;
            String str2 = "";
            long j = this.s1;
            ArrayList arrayList = this.q1;
            if (z) {
                xid xidVar = new xid();
                xidVar.peer = kq7.w1(this.a).n1(j);
                if (arrayList != null) {
                    xidVar.id.addAll(arrayList);
                }
                if (str != null) {
                    str2 = str;
                }
                xidVar.message = str2;
                xidVar.option = bArr;
                u9dVar = xidVar;
            } else if (this.p1) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.peer = kq7.w1(this.a).n1(j);
                if (arrayList != null && !arrayList.isEmpty()) {
                    tLMethod2.id = ((Integer) arrayList.get(0)).intValue();
                }
                if (str != null) {
                    str2 = str;
                }
                tLMethod2.message = str2;
                tLMethod2.option = bArr;
                u9dVar = tLMethod2;
            } else {
                u9d u9dVar2 = new u9d();
                u9dVar2.peer = kq7.w1(this.a).n1(j);
                if (arrayList != null) {
                    u9dVar2.id.addAll(arrayList);
                }
                if (str != null) {
                    str2 = str;
                }
                u9dVar2.message = str2;
                u9dVar2.option = bArr;
                u9dVar = u9dVar2;
            }
        }
        ConnectionsManager.getInstance(this.a).sendRequest(u9dVar, new rw0((Object) this, (Object) charSequence, (Object) bArr, str, (byte) 17));
    }

    @Override
    public final void m0() {
        int i;
        Paint paint = this.l1;
        super.m0();
        try {
            int u0 = ord.u0(ord.b5, this.K0);
            if (paint.getColor() != u0) {
                paint.setColor(u0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            if (this.H0 < 0 && (i = this.I0) == this.m1 && u0 != i) {
                this.I0 = u0;
                this.m1 = u0;
                u0(u0);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        hh1 hh1Var;
        zt1 zt1Var = this.k1;
        if ((zt1Var.getCurrentView() instanceof ys9) && (hh1Var = ((ys9) zt1Var.getCurrentView()).n) != null) {
            an.x1(hh1Var);
        }
        if (zt1Var.getCurrentPosition() > 0) {
            zt1Var.E(zt1Var.getCurrentPosition() - 1);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final boolean z() {
        View currentView = this.k1.getCurrentView();
        if (!(currentView instanceof ys9)) {
            return true;
        }
        return !((ys9) currentView).f.canScrollVertically(-1);
    }

    public zs9(Context context, krd krdVar, long j, byte[] bArr) {
        this(true, context, krdVar, j, false, false, null, bArr);
    }
}
