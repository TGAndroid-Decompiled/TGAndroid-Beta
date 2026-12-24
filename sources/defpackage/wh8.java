package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.os.Build;
import android.text.Editable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.StickersActivity;
public final class wh8 implements fj9, bad, f5c, ouc, aq9, ft9, vq9, bb4, wsc, l6a, s55, yva, jpa, yqb, p9a, e8a, di8 {
    public final byte a;
    public Object b;

    public wh8(byte b) {
        this.a = b;
        switch (b) {
            case 4:
                this.b = new mnd((byte) 25);
                return;
            case 5:
                return;
            case 16:
                this.b = new HashSet();
                return;
            case 23:
                this.b = new gxf((byte) 17);
                return;
            case 26:
                this.b = new SparseArray();
                return;
            default:
                this.b = new Paint(2);
                return;
        }
    }

    @Override
    public final void C(float f) {
        cx8 cx8Var = (cx8) this.b;
        hkb hkbVar = cx8Var.d;
        if (hkbVar == null) {
            return;
        }
        hkbVar.s0 = f;
        hkbVar.j = true;
        cx8Var.y(true);
    }

    @Override
    public final void D(boolean z, float[] fArr) {
        ((e9a) this.b).W.d(z, fArr);
    }

    @Override
    public final void D0(Canvas canvas, p9d p9dVar) {
        Paint paint = (Paint) this.b;
        paint.setAlpha(p9dVar.a);
        canvas.save();
        canvas.concat(p9dVar.c);
        canvas.drawBitmap(p9dVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override
    public final void E(boolean z) {
        cx8 cx8Var = (cx8) this.b;
        if (cx8Var.i()) {
            cx8Var.F.getClass();
        }
        cx8Var.x(-4, z);
    }

    @Override
    public final boolean E0(wq9 wq9Var) {
        return false;
    }

    @Override
    public final void F(vl0 vl0Var) {
        sr9 sr9Var = (sr9) this.b;
        if (vl0Var != null && (vl0Var.b instanceof TL_iv.pageBlockMap) && bm.L1(sr9Var)) {
            u22 u22Var = new u22(sr9Var.getParentActivity(), sr9Var, false, false, false, sr9Var.getResourceProvider());
            u22Var.d3 = new eyf((byte) 24);
            u22Var.Q0 = true;
            u22Var.B2.setVisibility(8);
            u22Var.v4 = new ve8(sr9Var, vl0Var, u22Var, (byte) 6);
            u22Var.v0();
            u22Var.show();
        }
    }

    @Override
    public final void H(float f, int i) {
        ArrayList arrayList;
        cx8 cx8Var = (cx8) this.b;
        hkb hkbVar = cx8Var.d;
        if (hkbVar != null && (arrayList = hkbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((hkb) cx8Var.d.T.get(i)).P = f;
        }
    }

    @Override
    public final void H1(Editable editable) {
        qw9 qw9Var = (qw9) this.b;
        vl0 vl0Var = qw9Var.a;
        if (vl0Var != null) {
            vl0Var.s = true;
            vl0Var.r = qw9Var.r.r2;
        }
        qw9Var.w();
        ps9 ps9Var = qw9Var.F;
        if (ps9Var != null && qw9Var.a != null) {
            ps9Var.a();
        }
    }

    @Override
    public final void I(float f) {
        cx8 cx8Var = (cx8) this.b;
        hkb hkbVar = cx8Var.d;
        if (hkbVar == null) {
            return;
        }
        hkbVar.P = f;
        cx8Var.b();
    }

    @Override
    public final void J(wq9 wq9Var, int i, int i2) {
        ps9 ps9Var;
        qyb textSelectionHelper;
        qw9 qw9Var = (qw9) this.b;
        if (!qw9Var.H && i != i2 && (ps9Var = qw9Var.F) != null && (textSelectionHelper = ps9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != qw9Var) {
                qw9Var.post(new n01(this, wq9Var, i2, textSelectionHelper, i, (byte) 5));
            }
        }
    }

    @Override
    public final int K(View view) {
        return ni9.y(view) - ((ViewGroup.MarginLayoutParams) ((oi9) view.getLayoutParams())).topMargin;
    }

    @Override
    public final float L() {
        int h;
        switch (this.a) {
            case 21:
                h = oh0.h(((fbb) this.b).c0);
                break;
            default:
                h = oh0.h(((hub) this.b).c0);
                break;
        }
        return o40.d(9.66f, h, 0);
    }

    @Override
    public final void L1() {
        switch (this.a) {
            case 9:
                bt9 bt9Var = ((rp9) this.b).P;
                if (bt9Var != null) {
                    ht9 ht9Var = bt9Var.a;
                    wr9 wr9Var = ht9Var.R3;
                    if (wr9Var != null) {
                        wr9Var.g();
                    }
                    ht9Var.p3.onContentChanged();
                    return;
                }
                return;
            default:
                at9 at9Var = ((eu9) this.b).O;
                if (at9Var != null) {
                    ht9 ht9Var2 = at9Var.a;
                    wr9 wr9Var2 = ht9Var2.R3;
                    if (wr9Var2 != null) {
                        wr9Var2.g();
                    }
                    ht9Var2.p3.onContentChanged();
                    return;
                }
                return;
        }
    }

    @Override
    public final void M(ii3 ii3Var) {
        scc sccVar = ((occ) this.b).w0;
        HashSet hashSet = scc.s1;
        sccVar.R0(ii3Var);
    }

    @Override
    public final boolean M1(int i) {
        if (i == ((qpa) this.b).r) {
            return true;
        }
        return false;
    }

    @Override
    public final int N() {
        switch (this.a) {
            case 21:
                return ((fbb) this.b).d0;
            default:
                return ((hub) this.b).d0;
        }
    }

    @Override
    public final kp6 N0() {
        return null;
    }

    @Override
    public final void O(long j) {
        cx8 cx8Var = (cx8) this.b;
        hkb hkbVar = cx8Var.d;
        if (hkbVar == null) {
            return;
        }
        hkbVar.r0 = j;
        hkbVar.j = true;
        cx8Var.y(true);
    }

    @Override
    public final qyb O0() {
        switch (this.a) {
            case 9:
                bt9 bt9Var = ((rp9) this.b).P;
                if (bt9Var == null) {
                    return null;
                }
                return bt9Var.a.getTextSelectionHelper();
            default:
                at9 at9Var = ((eu9) this.b).O;
                if (at9Var == null) {
                    return null;
                }
                return at9Var.a.getTextSelectionHelper();
        }
    }

    @Override
    public final void P(boolean z) {
        k0a k0aVar;
        xnb xnbVar = ((nnb) ((cx8) this.b)).D0;
        bnb bnbVar = xnbVar.w1;
        if (bnbVar != null) {
            k0a k0aVar2 = null;
            if (!z) {
                if (bnbVar.getSelectedEntity() instanceof k0a) {
                    xnbVar.w1.x0(null, true);
                }
            } else if (!(bnbVar.getSelectedEntity() instanceof k0a)) {
                h78 h78Var = xnbVar.w1.s0;
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 < h78Var.getChildCount()) {
                        View childAt = h78Var.getChildAt(i2);
                        if (childAt instanceof k0a) {
                            k0aVar = (k0a) childAt;
                            break;
                        }
                        i2++;
                    } else {
                        k0aVar = null;
                        break;
                    }
                }
                if (k0aVar != null) {
                    bnb bnbVar2 = xnbVar.w1;
                    h78 h78Var2 = bnbVar2.s0;
                    while (true) {
                        if (i >= h78Var2.getChildCount()) {
                            break;
                        }
                        View childAt2 = h78Var2.getChildAt(i);
                        if (childAt2 instanceof k0a) {
                            k0aVar2 = (k0a) childAt2;
                            break;
                        }
                        i++;
                    }
                    bnbVar2.x0(k0aVar2, true);
                }
            }
        }
    }

    @Override
    public final void Q() {
        ((StickersActivity) this.b).e0();
    }

    @Override
    public final void R(gt9 gt9Var, View view) {
        sr9 sr9Var = (sr9) this.b;
        g16 K = g16.K(sr9Var, view);
        K.h0 = true;
        sr9Var.getParentActivity();
        sr9Var.getResourceProvider();
        sr9Var.y0 = ut9.b(K, sr9Var, gt9Var, false);
    }

    @Override
    public final boolean S(wq9 wq9Var) {
        return false;
    }

    @Override
    public final void T(float f, int i) {
        ArrayList arrayList;
        cx8 cx8Var = (cx8) this.b;
        hkb hkbVar = cx8Var.d;
        if (hkbVar != null && (arrayList = hkbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((hkb) cx8Var.d.T.get(i)).V = f;
        }
    }

    @Override
    public final void U(View view, boolean z) {
        if (z == ((rj8) this.b).Y && (view instanceof li8)) {
            li8 li8Var = (li8) view;
            li8Var.y.c(li8Var);
        }
    }

    @Override
    public final void V(float f) {
        cx8 cx8Var = (cx8) this.b;
        hkb hkbVar = cx8Var.d;
        if (hkbVar == null) {
            return;
        }
        hkbVar.F = f;
        hkbVar.j = true;
        cx8Var.w(true);
    }

    @Override
    public final void W() {
        sr9 sr9Var = (sr9) this.b;
        int i = 0;
        sr9Var.A0(false, true);
        int i2 = sr9Var.J0;
        if (i2 != 2) {
            i = i2;
        }
        sr9Var.D0(i, true);
    }

    @Override
    public final void W0(CharSequence charSequence) {
        switch (this.a) {
            case 9:
                bt9 bt9Var = ((rp9) this.b).P;
                if (bt9Var != null && charSequence != null && charSequence.length() > 0) {
                    bt9Var.a.C4(charSequence.toString());
                    return;
                }
                return;
            default:
                at9 at9Var = ((eu9) this.b).O;
                if (at9Var != null && charSequence != null && charSequence.length() > 0) {
                    at9Var.a.C4(charSequence.toString());
                    return;
                }
                return;
        }
    }

    @Override
    public final g16 X(View view) {
        return g16.K((sr9) this.b, view);
    }

    @Override
    public final void Y(float f) {
        cx8 cx8Var = (cx8) this.b;
        hkb hkbVar = cx8Var.d;
        if (hkbVar == null) {
            return;
        }
        hkbVar.E = f;
        hkbVar.j = true;
        cx8Var.w(true);
    }

    @Override
    public final void Z() {
        sr9 sr9Var = (sr9) this.b;
        sr9Var.F0();
        xk3 xk3Var = sr9Var.z0;
        if (xk3Var == null) {
            return;
        }
        xk3Var.setLocked(sr9Var.j0());
    }

    @Override
    public final View Z1(int i) {
        return ((ni9) this.b).q(i);
    }

    @Override
    public final boolean a(float f) {
        int[] iArr;
        sr9 sr9Var = (sr9) this.b;
        FrameLayout frameLayout = sr9Var.w0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= iArr[1]) {
                z = true;
            }
        }
        sr9Var.A0(z, true);
        return z;
    }

    @Override
    public final void a0(float f, int i) {
        ArrayList arrayList;
        cx8 cx8Var = (cx8) this.b;
        hkb hkbVar = cx8Var.d;
        if (hkbVar != null && (arrayList = hkbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((hkb) cx8Var.d.T.get(i)).W = f;
        }
    }

    @Override
    public final void b(int i) {
        un2 un2Var = ((cx8) this.b).F;
        if (un2Var != null) {
            ArrayList arrayList = un2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                tn2 tn2Var = (tn2) obj;
                if (tn2Var.a == i) {
                    tn2Var.b.f(true, 1.0f);
                    un2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override
    public final void b0(float f) {
        hkb hkbVar = ((cx8) this.b).d;
        if (hkbVar == null) {
            return;
        }
        hkbVar.a0 = f;
        hkbVar.j = true;
    }

    @Override
    public final boolean b2(boolean z) {
        return false;
    }

    @Override
    public final void c(dx9 dx9Var, String str) {
        sr9 sr9Var = (sr9) this.b;
        qac qacVar = sr9Var.A0;
        if (qacVar == null) {
            qacVar = new qac(new gh9(this, (byte) 5), sr9Var.getResourceProvider());
            sr9Var.A0 = qacVar;
        }
        qacVar.k(dx9Var, str);
    }

    @Override
    public final void c0() {
        ((cx8) this.b).p(null);
    }

    @Override
    public final void d(wq9 wq9Var) {
        switch (this.a) {
            case 9:
                bt9 bt9Var = ((rp9) this.b).P;
                if (bt9Var != null) {
                    ht9 ht9Var = bt9Var.a;
                    ht9Var.q4(wq9Var);
                    ht9Var.p3.x(wq9Var, true);
                    return;
                }
                return;
            case 10:
            default:
                ps9 ps9Var = ((qw9) this.b).F;
                if (ps9Var != null) {
                    ht9 ht9Var2 = ps9Var.a;
                    ht9Var2.q4(wq9Var);
                    ht9Var2.p3.x(wq9Var, true);
                    return;
                }
                return;
            case 11:
                at9 at9Var = ((eu9) this.b).O;
                if (at9Var != null) {
                    ht9 ht9Var3 = at9Var.a;
                    ht9Var3.q4(wq9Var);
                    ht9Var3.p3.x(wq9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d0(et9 et9Var, View view) {
        sr9 sr9Var = (sr9) this.b;
        g16 K = g16.K(sr9Var, view);
        K.h0 = true;
        sr9Var.y0 = ut9.c(K, sr9Var, sr9Var.getParentActivity(), sr9Var.getResourceProvider(), et9Var, false);
    }

    @Override
    public final int d1() {
        ni9 ni9Var = (ni9) this.b;
        return ni9Var.n - ni9Var.B();
    }

    @Override
    public final void e(boolean z) {
        rj8 rj8Var = (rj8) this.b;
        rj8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            rj8.a0(rj8Var).getView().requestDisallowInterceptTouchEvent(true);
        }
        rj8Var.L.j1(true);
    }

    @Override
    public final boolean e0(int i) {
        Object obj;
        rj8 rj8Var = (rj8) this.b;
        mv6 mv6Var = rj8Var.K;
        if (mv6Var != null) {
            obj = Integer.valueOf(((xv6) mv6Var.e.get(i)).C);
        } else {
            obj = ((bw6) rj8Var.f.get(i)).B;
        }
        return rj8Var.b.containsKey(obj);
    }

    @Override
    public final void f(float f) {
        cx8 cx8Var = (cx8) this.b;
        hkb hkbVar = cx8Var.d;
        if (hkbVar == null) {
            return;
        }
        hkbVar.u0 = f;
        hkbVar.j = true;
        cx8Var.b();
    }

    @Override
    public final void f0() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((ko2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final pyb f1() {
        switch (this.a) {
            case 9:
                return (rp9) this.b;
            default:
                return (eu9) this.b;
        }
    }

    @Override
    public final void finish() {
        Point point = bm.q;
        if (point.x > point.y) {
            ((occ) this.b).w0.finishPreviewFragment();
        }
    }

    @Override
    public final boolean g(int i) {
        if (((rj8) this.b).M.d(i) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void g0(float f) {
        cx8 cx8Var = (cx8) this.b;
        hkb hkbVar = cx8Var.d;
        if (hkbVar == null) {
            return;
        }
        hkbVar.t0 = f;
        hkbVar.j = true;
        cx8Var.y(true);
    }

    @Override
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override
    public final long h() {
        return ((cp7) this.b).i0;
    }

    @Override
    public final void h0(int i, long j) {
        ArrayList arrayList;
        cx8 cx8Var = (cx8) this.b;
        hkb hkbVar = cx8Var.d;
        if (hkbVar != null && (arrayList = hkbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((hkb) cx8Var.d.T.get(i)).X = j;
        }
    }

    @Override
    public final void i(int i) {
        ((sr9) this.b).r0(74, i);
    }

    @Override
    public final void i0(long j) {
        cx8 cx8Var = (cx8) this.b;
        hkb hkbVar = cx8Var.d;
        if (hkbVar == null) {
            return;
        }
        hkbVar.D = j;
        hkbVar.j = true;
        cx8Var.w(true);
    }

    @Override
    public final void i1(CharSequence charSequence) {
        ps9 ps9Var = ((qw9) this.b).F;
        if (ps9Var != null && charSequence != null && charSequence.length() > 0) {
            ps9Var.a.C4(charSequence.toString());
        }
    }

    @Override
    public final int i2(View view) {
        return ni9.v(view) + ((ViewGroup.MarginLayoutParams) ((oi9) view.getLayoutParams())).bottomMargin;
    }

    @Override
    public final void j(ArrayList arrayList) {
        ko2 ko2Var = (ko2) this.b;
        try {
            if (!arrayList.isEmpty()) {
                oia oiaVar = (oia) arrayList.get(0);
                if (oiaVar.c != null) {
                    File B = uf4.B(4);
                    ko2Var.f = new File(B, Utilities.b.nextInt() + ".jpg");
                    Point f1 = bm.f1();
                    Bitmap H = fu5.H(oiaVar.c, null, (float) f1.x, (float) f1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) ko2Var.f));
                    ((cad) ko2Var.e).b((File) ko2Var.f, H, true);
                }
            }
        } catch (Throwable th) {
            zf4.g(th, true);
        }
    }

    @Override
    public final void j0() {
        ((bb4) this.b).j0();
    }

    @Override
    public final void k(float f) {
        cx8 cx8Var = (cx8) this.b;
        hkb hkbVar = cx8Var.d;
        if (hkbVar == null) {
            return;
        }
        hkbVar.G = f;
        hkbVar.j = true;
        cx8Var.b();
    }

    public final void k0(gk9 gk9Var) {
        for (int i = 0; i < gk9Var.d; i++) {
            ((HashSet) this.b).add(new lka(((Integer) gk9Var.get(i)).intValue()));
        }
    }

    @Override
    public final void l(boolean z, float f) {
        k3c k3cVar = (k3c) this.b;
        k3cVar.n1 = f;
        k3cVar.q1();
    }

    public final android.view.ViewGroup l0(android.app.Activity r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh8.l0(android.app.Activity, int):android.view.ViewGroup");
    }

    @Override
    public final vl0 l1() {
        switch (this.a) {
            case 9:
                return ((rp9) this.b).a;
            default:
                return ((eu9) this.b).a;
        }
    }

    @Override
    public final boolean m() {
        qw9 qw9Var = (qw9) this.b;
        ps9 ps9Var = qw9Var.F;
        if (ps9Var != null && qw9Var.a != null) {
            return ps9Var.a.d5();
        }
        return false;
    }

    @Override
    public final int m0() {
        return 0;
    }

    @Override
    public final kp6 m1() {
        return null;
    }

    @Override
    public final void n(float f) {
        Point point = bm.q;
        if (point.x > point.y) {
            ((occ) this.b).w0.movePreviewFragment(f);
        }
    }

    public final defpackage.on9 n0(defpackage.vj2 r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh8.n0(vj2):on9");
    }

    @Override
    public final boolean n1() {
        switch (this.a) {
            case 9:
                bt9 bt9Var = ((rp9) this.b).P;
                if (bt9Var == null || !bt9Var.a.d5()) {
                    return false;
                }
                return true;
            default:
                at9 at9Var = ((eu9) this.b).O;
                if (at9Var == null || !at9Var.a.d5()) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void o(boolean z) {
        switch (this.a) {
            case 21:
                fbb fbbVar = (fbb) this.b;
                mn0 mn0Var = fbbVar.Z;
                if (mn0Var != null) {
                    mn0Var.a(z, true);
                }
                r75 r75Var = fbbVar.s;
                if (r75Var != null) {
                    r75Var.invalidate();
                    return;
                }
                return;
            default:
                hub hubVar = (hub) this.b;
                mn0 mn0Var2 = hubVar.Z;
                if (mn0Var2 != null) {
                    mn0Var2.a(z, true);
                }
                r75 r75Var2 = hubVar.s;
                if (r75Var2 != null) {
                    r75Var2.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final int o0() {
        return ((ni9) this.b).F();
    }

    @Override
    public final void onContentChanged() {
        sr9 sr9Var = (sr9) this.b;
        if (sr9Var.z0 != null) {
            boolean q3 = sr9Var.Q.q3();
            sr9Var.M0 = q3;
            sr9Var.z0.h(q3);
            sr9Var.z0.invalidate();
        }
        xk3 xk3Var = sr9Var.z0;
        if (xk3Var != null) {
            xk3Var.setLocked(sr9Var.j0());
        }
        Runnable runnable = sr9Var.N0;
        bm.r(runnable);
        bm.h3(runnable, 1000L);
    }

    @Override
    public final void p(long j, boolean z) {
        cx8 cx8Var = (cx8) this.b;
        if (!z) {
            cx8Var.m(j);
            return;
        }
        ctc ctcVar = cx8Var.e;
        if (ctcVar != null) {
            ctcVar.p0(j, true);
        } else if (cx8Var.i()) {
            cx8Var.F.m(j, true);
        } else {
            ctc ctcVar2 = cx8Var.E;
            if (ctcVar2 != null) {
                ctcVar2.p0(j, false);
            }
        }
    }

    public final hvc p0(Class cls) {
        String str;
        String a;
        uk2 a2 = pj9.a(cls);
        on9 on9Var = (on9) this.b;
        Map map = uk2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            if (componentType.isPrimitive() && (a = mae.a(componentType.getName())) != null) {
                str = a.concat("Array");
            } else {
                str = null;
            }
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = mae.a(cls2.getName());
            if (a3 == null) {
                str = cls2.getCanonicalName();
            } else {
                str = a3;
            }
        }
        if (str != null) {
            return on9Var.D(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        vi6.i("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override
    public final void q(int i) {
        qpa qpaVar = (qpa) this.b;
        tpa tpaVar = qpaVar.L;
        qpaVar.s = i;
        if (qpaVar.w != i) {
            qpaVar.d.clear();
        }
        int i2 = qpaVar.K;
        if (qpaVar.b() == 0 && !qpaVar.e.e() && !qpaVar.J) {
            tpaVar.H1.e(false, true);
        } else {
            tpaVar.o2.b(i2);
        }
        qpaVar.f();
        int i3 = tpa.P2;
        tpaVar.z0(true);
    }

    public final void q0(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.u(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override
    public final void r() {
        int i;
        sr9 sr9Var = (sr9) this.b;
        vs9 vs9Var = sr9Var.Q.v3;
        if (vs9Var != null && vs9Var.w() && sr9Var.Q.M4()) {
            i = 1;
        } else {
            i = 0;
        }
        sr9Var.D0(i, true);
        sr9Var.E0();
        sr9Var.C0();
    }

    @Override
    public final wec r0(int i, int i2) {
        wec r0 = ((bb4) this.b).r0(i, i2);
        if (i2 != 1) {
            return r0;
        }
        return new ws4(r0);
    }

    @Override
    public final void s() {
        switch (this.a) {
            case 9:
                rp9 rp9Var = (rp9) this.b;
                bt9 bt9Var = rp9Var.P;
                if (bt9Var != null) {
                    bt9Var.a.b4(rp9Var.a);
                    return;
                }
                return;
            default:
                eu9 eu9Var = (eu9) this.b;
                at9 at9Var = eu9Var.O;
                if (at9Var != null) {
                    at9Var.a.b4(eu9Var.a);
                    return;
                }
                return;
        }
    }

    @Override
    public final void s2() {
        switch (this.a) {
            case 9:
                bt9 bt9Var = ((rp9) this.b).P;
                if (bt9Var != null) {
                    bt9Var.a.e4();
                    return;
                }
                return;
            default:
                at9 at9Var = ((eu9) this.b).O;
                if (at9Var != null) {
                    at9Var.a.e4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void t() {
        cx8 cx8Var = (cx8) this.b;
        cx8Var.s(null, null, true);
        xnb xnbVar = ((nnb) cx8Var).D0;
        nnb nnbVar = xnbVar.Y0;
        if (nnbVar != null) {
            nnbVar.s(null, null, true);
        }
        bnb bnbVar = xnbVar.w1;
        if (bnbVar != null) {
            bnbVar.h0();
        }
        onb onbVar = xnbVar.d1;
        if (onbVar != null) {
            onbVar.setHasRoundVideo(false);
        }
        hkb hkbVar = xnbVar.L1;
        if (hkbVar != null) {
            File file = hkbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                hkbVar = xnbVar.L1;
                hkbVar.o0 = null;
            }
            if (hkbVar.p0 != null) {
                try {
                    new File(xnbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                xnbVar.L1.p0 = null;
            }
        }
    }

    @Override
    public final boolean u() {
        if (((e9a) this.b).W.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void u0(v9a v9aVar) {
        ((bb4) this.b).u0(v9aVar);
    }

    @Override
    public final void v(boolean z, float f) {
        cx8 cx8Var = (cx8) this.b;
        hkb hkbVar = cx8Var.d;
        if (hkbVar != null) {
            hkbVar.Z = f;
            hkbVar.j = true;
            ctc ctcVar = cx8Var.e;
            if (ctcVar != null && ctcVar.U() != -9223372036854775807L) {
                cx8Var.m(f * ((float) cx8Var.e.U()));
            }
        }
    }

    @Override
    public final void w() {
        sr9 sr9Var = (sr9) this.b;
        sr9Var.J0 = sr9Var.L0;
        sr9Var.A0(false, false);
        sr9Var.D0(2, true);
    }

    @Override
    public final void w1(int i, int i2) {
        wr9 wr9Var;
        wr9 wr9Var2;
        switch (this.a) {
            case 9:
                bt9 bt9Var = ((rp9) this.b).P;
                if (bt9Var != null && (wr9Var = bt9Var.a.R3) != null) {
                    wr9Var.f(i, i2);
                    return;
                }
                return;
            default:
                at9 at9Var = ((eu9) this.b).O;
                if (at9Var != null && (wr9Var2 = at9Var.a.R3) != null) {
                    wr9Var2.f(i, i2);
                    return;
                }
                return;
        }
    }

    @Override
    public final void y(int i, int i2) {
        wr9 wr9Var;
        qw9 qw9Var = (qw9) this.b;
        ps9 ps9Var = qw9Var.F;
        if (ps9Var != null && qw9Var.a != null && (wr9Var = ps9Var.a.R3) != null) {
            wr9Var.f(i, i2);
        }
    }

    @Override
    public final boolean y0() {
        ((StickersActivity) this.b).e0();
        return true;
    }

    @Override
    public final void z(int i, int i2, float f, float f2, Matrix matrix) {
        boolean z;
        cp7 cp7Var = (cp7) this.b;
        if (cp7Var.t != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float intrinsicWidth = cp7Var.getIntrinsicWidth();
            float intrinsicHeight = cp7Var.getIntrinsicHeight();
            float max = Math.max(f / intrinsicWidth, f2 / intrinsicHeight);
            float f3 = intrinsicHeight * max;
            float f4 = (f2 - f3) / 2.0f;
            ((cp7) this.b).e(i, i2, f4, intrinsicWidth * max, f4 + f3, matrix);
            return;
        }
        cp7Var.e(i, i2, 0.0f, f, f2, matrix);
    }

    @Override
    public final void A() {
    }

    @Override
    public final void B() {
    }

    @Override
    public final void F0() {
    }

    @Override
    public final void G(int i) {
    }

    @Override
    public final void T1(wq9 wq9Var) {
    }

    @Override
    public final void k2(ArrayList arrayList) {
    }

    @Override
    public final void x(wq9 wq9Var, boolean z) {
    }

    public wh8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public wh8(View view) {
        this.a = (byte) 20;
        if (Build.VERSION.SDK_INT >= 30) {
            ?? hm8Var = new hm8(view, (byte) 20);
            hm8Var.c = view;
            this.b = hm8Var;
            return;
        }
        this.b = new hm8(view, (byte) 20);
    }

    public wh8(lvc lvcVar, kvc kvcVar) {
        this(lvcVar, kvcVar, r43.b);
        this.a = (byte) 28;
        lvcVar.getClass();
    }

    public wh8(lvc lvcVar, kvc kvcVar, t43 t43Var) {
        this.a = (byte) 28;
        lvcVar.getClass();
        kvcVar.getClass();
        t43Var.getClass();
        this.b = new on9(lvcVar, kvcVar, t43Var);
    }

    public wh8(ht4 ht4Var) {
        this(ht4Var.f(), ht4Var.c(), ht4Var.d());
        this.a = (byte) 28;
        ht4Var.getClass();
    }
}
