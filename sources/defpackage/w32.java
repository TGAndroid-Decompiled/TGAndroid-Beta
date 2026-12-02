package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class w32 extends x12 implements xsb, kr7, y94 {
    public final qm0 J;
    public final FrameLayout K;
    public final eu L;
    public final l32 M;
    public final HashMap N;
    public final ArrayList O;
    public boolean P;
    public final q32 Q;
    public final s32 R;
    public final j44 S;
    public final h22 T;
    public final b22 U;
    public n32 V;
    public boolean W;

    public w32(j22 j22Var, atb atbVar, Context context) {
        super(j22Var, atbVar, context);
        this.J = new qm0(0, this, q53.h, 380L, false);
        this.N = new HashMap();
        this.O = new ArrayList();
        this.P = false;
        this.R = new s32(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        b22 b22Var = new b22(this.d, atbVar, context);
        this.U = b22Var;
        h22 h22Var = new h22(context, this.d, new fe1(b22Var, (byte) 20));
        this.T = h22Var;
        b22Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        String M0 = ue6.M0(2131745482, null);
        l7 l7Var = b22Var.r;
        l7Var.setHint(M0);
        l7Var.addTextChangedListener(new b7(this, (byte) 8));
        frameLayout.addView(h22Var, vxe.g());
        FrameLayout.LayoutParams d = vxe.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout.addView(b22Var, d);
        j44 j44Var = new j44(context, atbVar);
        this.S = j44Var;
        j44Var.c();
        j44Var.setText(ue6.M0(2131747941, null));
        addView(j44Var, vxe.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        eu euVar = new eu(this, context, atbVar, (byte) 8);
        this.L = euVar;
        setBlur3Capture(euVar);
        this.r = true;
        this.n = true;
        euVar.x1();
        euVar.setClipToPadding(false);
        getContext();
        l32 l32Var = new l32(this, gl.M(9.0f), euVar, (byte) 0);
        this.M = l32Var;
        euVar.setLayoutManager(l32Var);
        l32Var.P = false;
        euVar.setHorizontalScrollBarEnabled(false);
        euVar.setVerticalScrollBarEnabled(false);
        euVar.setClipToPadding(false);
        addView(euVar, vxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        q32 q32Var = new q32(this, context);
        this.Q = q32Var;
        euVar.setAdapter(q32Var);
        cub.l(euVar, 21, etb.A5, atbVar);
        euVar.setOnItemClickListener(new l0(this, atbVar, (byte) 9));
        euVar.setOnScrollListener(new y(this, (byte) 19));
        euVar.setOnItemLongClickListener(new i32(this));
        FrameLayout.LayoutParams e = vxe.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.T.c;
        addView(frameLayout, e);
        or7.f(this.d.N2).b(this, or7.N);
        f0();
    }

    public int getCurrentTop() {
        eu euVar = this.L;
        if (euVar.getChildCount() != 0) {
            int i = 0;
            View childAt = euVar.getChildAt(0);
            eb9 eb9Var = (eb9) euVar.H(childAt);
            if (eb9Var != null) {
                int paddingTop = euVar.getPaddingTop();
                if (eb9Var.b() == 0 && childAt.getTop() >= 0) {
                    i = childAt.getTop();
                }
                return paddingTop - i;
            }
            return -1000;
        }
        return -1000;
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        j22 j22Var = this.d;
        if (j22Var.y2.Q() > gl.M(20.0f)) {
            i3 = gl.M(8.0f);
            j22Var.J = false;
        } else {
            if (j22Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            j22Var.J = true;
        }
        this.L.w1(0, i3 + j22Var.T.c, 0, this.f);
    }

    @Override
    public final void T(x12 x12Var) {
        this.M.g1(0, 0);
    }

    @Override
    public final void V() {
        this.L.C0(0);
    }

    @Override
    public final boolean W(final boolean z, final int i, int i2, final long j, final boolean z2) {
        HashMap hashMap = this.N;
        int i3 = 0;
        if ((hashMap.size() == 0 && this.V == null) || this.P) {
            return false;
        }
        this.P = true;
        final ArrayList arrayList = new ArrayList(hashMap.size());
        ArrayList arrayList2 = this.O;
        int size = arrayList2.size();
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            arrayList.add(e0(hashMap.get((m32) obj)));
        }
        j22 j22Var = this.d;
        return ij.Y(j22Var.N2, j22Var.k0(), j22Var.f0() + arrayList.size(), new vhc() {
            @Override
            public final void a(Object obj2) {
                w32 w32Var = w32.this;
                n32 n32Var = w32Var.V;
                j22 j22Var2 = w32Var.d;
                String obj3 = j22Var2.j0().getText().toString();
                ((Long) obj2).getClass();
                n32Var.a(arrayList, obj3, z, i, j, z2);
                j22Var2.dismiss();
            }
        }, 0L);
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.U7));
        hashSet.add(Integer.valueOf(etb.T7));
        hashSet.add(Integer.valueOf(etb.S7));
        hashSet.add(Integer.valueOf(etb.R7));
        hashSet.add(Integer.valueOf(etb.Q7));
        hashSet.add(Integer.valueOf(etb.P7));
        hashSet.add(Integer.valueOf(etb.O7));
        hashSet.add(Integer.valueOf(etb.J7));
        hashSet.add(Integer.valueOf(etb.q5));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.i6));
    }

    public final void d0(v32 v32Var, Object obj) {
        boolean z;
        HashMap hashMap = this.N;
        if (hashMap.isEmpty() && !this.W) {
            String a0 = ue6.a0("AttachContactsSlowMode", null, 2131753963, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
            String M0 = ue6.M0(2131689472, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = a0;
            m00.u(null, 2131747545, alertDialog$Builder, null);
            return;
        }
        m32 a = m32.a(obj);
        boolean containsKey = hashMap.containsKey(a);
        ArrayList arrayList = this.O;
        int i = 1;
        if (containsKey) {
            hashMap.remove(a);
            arrayList.remove(a);
            z = false;
        } else {
            hashMap.put(a, obj);
            arrayList.add(a);
            z = true;
        }
        qh2 qh2Var = v32Var.d;
        if (qh2Var.getVisibility() != 0) {
            qh2Var.setVisibility(0);
        }
        qh2Var.a(z, true);
        if (!z) {
            i = 2;
        }
        this.d.m1(i);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        q32 q32Var;
        if (i == or7.N && (q32Var = this.Q) != null) {
            q32Var.f();
        }
    }

    public final org.telegram.tgnet.TLRPC.TL_userContact_old2 e0(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w32.e0(java.lang.Object):org.telegram.tgnet.TLRPC$TL_userContact_old2");
    }

    public final void f0() {
        boolean z;
        int i = 0;
        if (this.L.getAdapter().b() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            i = 8;
        }
        this.S.setVisibility(i);
        g0();
    }

    public final void g0() {
        View childAt;
        j44 j44Var = this.S;
        if (j44Var.getVisibility() != 0 || (childAt = this.L.getChildAt(0)) == null) {
            return;
        }
        j44Var.setTranslationY((childAt.getTop() + (j44Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        eu euVar = this.L;
        if (euVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        View childAt = euVar.getChildAt(0);
        eb9 eb9Var = (eb9) euVar.H(childAt);
        int top = (childAt.getTop() - this.d.T.c) - gl.M(8.0f);
        if (top > 0 && eb9Var != null && eb9Var.b() == 0) {
            i = top;
        } else {
            i = 0;
        }
        qm0 qm0Var = this.J;
        if (top >= 0 && eb9Var != null && eb9Var.b() == 0) {
            qm0Var.a(false, true);
        } else {
            qm0Var.a(true, true);
            top = i;
        }
        this.K.setTranslationY(top);
        return gl.M(12.0f) + top;
    }

    @Override
    public int getFirstOffset() {
        return gl.M(4.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.L.getPaddingTop();
    }

    public ArrayList<TLRPC.User> getSelected() {
        HashMap hashMap = this.N;
        ArrayList<TLRPC.User> arrayList = new ArrayList<>(hashMap.size());
        ArrayList arrayList2 = this.O;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(e0(hashMap.get((m32) obj)));
        }
        return arrayList;
    }

    @Override
    public int getSelectedItemsCount() {
        return this.N.size();
    }

    @Override
    public ArrayList<eub> getThemeDescriptions() {
        ArrayList<eub> arrayList = new ArrayList<>();
        arrayList.add(new eub(this.S, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.c7));
        arrayList.add(new eub(this.S, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.h6));
        int i = etb.q5;
        arrayList.add(new eub(this.L, 0, new Class[]{v32.class}, new String[]{"nameTextView"}, (Drawable[]) null, (dub) null, i));
        return arrayList;
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.S);
        super.j(arrayList);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        g0();
    }

    @Override
    public final boolean r() {
        if (this.U.h()) {
            return true;
        }
        return false;
    }

    public void setDelegate(n32 n32Var) {
        this.V = n32Var;
    }

    public void setMultipleSelectionAllowed(boolean z) {
        this.W = z;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(wl0 wl0Var) {
        b22 b22Var = this.U;
        if (b22Var != null) {
            b22Var.setupBlurredBackground(wl0Var.c(b22Var, izd.a(this.c), false));
        }
    }

    @Override
    public final void updateColors() {
        try {
            b22 b22Var = this.U;
            if (b22Var != null) {
                b22Var.updateColors();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        if (i == 0) {
            this.T.setFadeAlpha(f);
        }
    }

    @Override
    public final void w() {
        or7.f(this.d.N2).n(this, or7.N);
    }

    @Override
    public final void D(float f, int i) {
    }
}
