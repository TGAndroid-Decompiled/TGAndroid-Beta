package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class za1 extends e implements uv7, cq6 {
    public boolean H;
    public boolean I;
    public ArrayList J;
    public final ArrayList K;
    public cn3 L;
    public FrameLayout M;
    public ra1 N;
    public qzc O;
    public tub P;
    public Long Q;
    public fha R;
    public int S;
    public int T;
    public float U;
    public int V;
    public fq0 a;
    public tb6 b;
    public t4f c;
    public View d;
    public m27 e;
    public qu4 f;
    public kp4 h;
    public pa1 n;
    public boolean r;
    public boolean s;
    public tta w;
    public final ArrayList x;
    public boolean y;

    public za1(Bundle bundle) {
        super(bundle);
        this.r = true;
        this.x = new ArrayList();
        this.K = new ArrayList();
    }

    public static void s0(e eVar) {
        eVar.presentFragment(new ta1(du2.m("isCall", true), eVar.getCurrentAccount(), eVar));
    }

    public static void u0(final Context context, int i, h4c h4cVar, String str, final wie wieVar, boolean z, final boolean z2) {
        String str2;
        int i2;
        int i3 = aje.b5;
        int u0 = aje.u0(i3, wieVar);
        final dz0 dz0Var = new dz0(1, wieVar, context, false);
        dz0Var.p0(u0);
        dz0Var.E(u0);
        dz0Var.q0(i3);
        dz0Var.F(i3);
        final String[] strArr = {str};
        LinearLayout j = g59.j(context, 1);
        j.setPadding(0, 0, 0, nm.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j.addView(frameLayout, nqh.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232805);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, nqh.e(-1, -1, 17));
        int M = nm.M(80.0f);
        int i4 = aje.xi;
        ShapeDrawable I = aje.I(M, aje.u0(i4, wieVar));
        yje M2 = cke.M(i4);
        frameLayout2.setBackground(I);
        cke.j(frameLayout2, I, M2, null, wieVar);
        frameLayout.addView(frameLayout2, nqh.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231253);
        int i5 = aje.s6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        cke.s(imageView2, i5, wieVar, mode);
        int i6 = aje.c6;
        wu9 d0 = aje.d0(aje.u0(i6, wieVar), 1, -1);
        yje M3 = cke.M(i6);
        imageView2.setBackground(d0);
        cke.j(imageView2, d0, null, M3, wieVar);
        if (z2) {
            frameLayout.addView(imageView2, nqh.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i7 = aje.A6;
        kd6 a = c0i.a(context, 20.0f, i7, true, wieVar);
        a.setText(ki6.M0(2131749114, null));
        a.setGravity(17);
        j.addView(a, nqh.t(-1, -2, 17, 32, 16, 32, 8));
        kd6 a2 = c0i.a(context, 14.0f, i7, false, wieVar);
        a2.setText(ki6.M0(2131749115, null));
        a2.setGravity(17);
        a2.setMaxWidth(ym5.a(a2.getText(), a2.getPaint()));
        j.addView(a2, nqh.t(-1, -2, 17, 32, 0, 32, 18));
        if (str.startsWith("https://")) {
            str2 = str.substring(8);
        } else {
            str2 = str;
        }
        final FrameLayout frameLayout3 = new FrameLayout(context);
        cxh.b(frameLayout3, 0.01f, 1.2f);
        int i8 = aje.U6;
        wu9 X = aje.X(aje.u0(i8, wieVar), aje.s(aje.u0(i8, wieVar), aje.u0(i6, wieVar)), 12, 12);
        yje M4 = cke.M(i8);
        yje p = cke.p(i8, i6);
        frameLayout3.setBackground(X);
        cke.j(frameLayout3, X, M4, p, wieVar);
        j.addView(frameLayout3, nqh.t(-1, -2, 7, 16, 0, 16, 0));
        kd6 a3 = c0i.a(context, 13.0f, i7, false, wieVar);
        a3.setPadding(nm.M(16.0f), nm.M(14.0f), 0, nm.M(14.0f));
        a3.setText(str2);
        frameLayout3.addView(a3, nqh.d(-1, -1.0f, 119, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(2131231253));
        imageView3.setContentDescription(ki6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        cke.s(imageView3, aje.l5, wieVar, mode);
        frameLayout3.addView(imageView3, nqh.e(40, 48, 21));
        LinearLayout j2 = g59.j(context, 0);
        j.addView(j2, nqh.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        v61 v61Var = new v61(wieVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) ki6.M0(2131749122, null));
        spannableStringBuilder.setSpan(new so2(2131232119, 0), 0, 1, 33);
        v61Var.i(spannableStringBuilder, false, true);
        j2.addView(v61Var, nqh.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        v61 v61Var2 = new v61(wieVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) ki6.M0(2131749116, null));
        spannableStringBuilder2.setSpan(new so2(2131232379, 0), 0, 1, 33);
        v61Var2.i(spannableStringBuilder2, false, true);
        j2.addView(v61Var2, nqh.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        dz0[] dz0VarArr = new dz0[1];
        if (z) {
            xs0 xs0Var = new xs0(context, wieVar, (byte) 1);
            xs0Var.setGravity(17);
            cke.X(xs0Var, aje.t6, wieVar);
            xs0Var.setText(" " + ki6.M0(2131749121, null) + " ");
            xs0Var.setTextSize(14.0f);
            j.addView(xs0Var, nqh.t(190, -2, 1, 28, 12, 28, 8));
            i2 = i;
            ll7 ll7Var = new ll7(str, i2, dz0VarArr, (byte) 9);
            kd6 a4 = c0i.a(context, 14.0f, i7, false, wieVar);
            a4.setText(nm.I2(nm.S2(ki6.M0(2131749120, null), -1, 0, ll7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(ym5.a(a4.getText(), a4.getPaint()));
            j.addView(a4, nqh.t(-1, -2, 17, 32, 8, 32, 12));
            cxh.b(a4, 0.05f, 1.2f);
            a4.setOnClickListener(new o81(ll7Var, (byte) 2));
        } else {
            i2 = i;
        }
        dz0Var.Q = j;
        dz0Var.show();
        dz0VarArr[0] = dz0Var;
        frameLayout3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r4;
                wie wieVar2 = wieVar;
                dz0 dz0Var2 = dz0Var;
                String[] strArr2 = strArr;
                switch (b) {
                    case 0:
                        nm.g(strArr2[0]);
                        new u41(dz0Var2.H, wieVar2).i(ki6.M0(2131748560, null)).j();
                        return;
                    default:
                        nm.g(strArr2[0]);
                        new u41(dz0Var2.H, wieVar2).i(ki6.M0(2131748560, null)).j();
                        return;
                }
            }
        });
        v61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r4;
                wie wieVar2 = wieVar;
                dz0 dz0Var2 = dz0Var;
                String[] strArr2 = strArr;
                switch (b) {
                    case 0:
                        nm.g(strArr2[0]);
                        new u41(dz0Var2.H, wieVar2).i(ki6.M0(2131748560, null)).j();
                        return;
                    default:
                        nm.g(strArr2[0]);
                        new u41(dz0Var2.H, wieVar2).i(ki6.M0(2131748560, null)).j();
                        return;
                }
            }
        });
        final bv bvVar = new bv(h4cVar, i2, strArr, frameLayout3, a3, dz0Var, wieVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                dz0 dz0Var2 = dz0.this;
                uy0 uy0Var = dz0Var2.c;
                wie wieVar2 = wieVar;
                g16 I2 = g16.I(uy0Var, wieVar2, frameLayout3);
                String M0 = ki6.M0(2131751690, null);
                String[] strArr2 = strArr;
                I2.b(2131232118, M0, new fx0(strArr2, dz0Var2, wieVar2, (byte) 13), false);
                I2.b(2131232335, ki6.M0(2131750352, null), new z11(context, strArr2, (byte) 8), false);
                I2.m(2131232123, bvVar, ki6.M0(2131745584, null), z2, true);
                I2.c0();
            }
        });
        v61Var2.setOnClickListener(new yi(context, str, strArr, wieVar, dz0Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new th(dz0Var, wieVar, imageView2, bvVar, (byte) 7));
        }
    }

    @Override
    public final d75 F() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.l7));
        hashSet.add(Integer.valueOf(aje.u6));
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.T8));
        hashSet.add(Integer.valueOf(aje.R8));
        hashSet.add(Integer.valueOf(aje.j6));
        hashSet.add(Integer.valueOf(aje.t9));
        hashSet.add(Integer.valueOf(aje.u9));
        hashSet.add(Integer.valueOf(aje.Rl));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.W6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        if (!this.s) {
            this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        }
        this.simpleActionBar.setTitle(ki6.M0(2131752539, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 17));
        tta a = this.simpleActionBar.E().a(10, 2131231253);
        this.w = a;
        a.setContentDescription(ki6.M0(2131754834, null));
        this.w.e(4, 2131232068, ki6.M0(2131748964, null));
        this.w.Q(4, getMessagesController().w());
        a8 e = this.w.e(3, 2131232123, ki6.M0(2131751512, null));
        int i2 = aje.j7;
        e.d(getThemedColor(i2), getThemedColor(i2));
        t4f t4fVar = new t4f(this, new d(this, (byte) 21), new oa1(this), new oa1(this));
        this.c = t4fVar;
        t4fVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.z1();
        this.c.setSectionsDrawBackground(true);
        this.c.j3.r = false;
        pa1 pa1Var = new pa1((byte) 0, context, this);
        this.n = pa1Var;
        this.fragmentView = pa1Var;
        kp4 kp4Var = new kp4(context, null);
        this.h = kp4Var;
        kp4Var.setViewType(8);
        cke.h(aje.U6, null, this.h);
        this.h.x = false;
        this.a = new fq0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        t4f t4fVar2 = this.c;
        tb6 tb6Var = new tb6(1, false);
        this.b = tb6Var;
        t4fVar2.setLayoutManager(tb6Var);
        t4f t4fVar3 = this.c;
        if (ki6.a0) {
            i = 1;
        } else {
            i = 2;
        }
        t4fVar3.setVerticalScrollbarPosition(i);
        m27 m27Var = new m27(this.c, this.b);
        this.e = m27Var;
        c65 c65Var = this.glassEngine;
        Objects.requireNonNull(c65Var);
        m27Var.h = new ag0(c65Var, (byte) 28);
        this.n.addView(this.c, nqh.e(-1, -1, 3));
        this.n.addView(this.a, nqh.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().b(this.d));
        this.n.addView(this.d, nqh.e(-1, 0, 48));
        this.c.setOnScrollListener(new qa1(this));
        boolean z = this.y;
        fq0 fq0Var = this.a;
        if (z) {
            fq0Var.c();
        } else {
            fq0Var.d();
        }
        qu4 qu4Var = new qu4(this.resourceProvider, context, false);
        this.f = qu4Var;
        qu4Var.c.setImageResource(2131231096);
        this.f.setContentDescription(ki6.M0(2131752577, null));
        this.f.setOnClickListener(new ea1(this, (byte) 1));
        this.n.addView(this.f, qu4.b());
        cn3 cn3Var = new cn3(context);
        this.L = cn3Var;
        cn3Var.setPadding(nm.M(11.0f), nm.M(7.0f) + nm.M(14.0f), nm.M(11.0f), nm.M(7.0f) + nm.M(14.0f));
        this.L.setOnAnimatedHeightChangedListener(new fa1(this, (byte) 1));
        cn3 cn3Var2 = this.L;
        in0 c = getBaseSimpleGlass().c.c(this.L, null, false);
        c.q(ksg.o(this.resourceProvider));
        c.s(nm.M(24.0f));
        c.r(nm.M(7.0f));
        cn3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.M = frameLayout;
        this.L.addView(frameLayout);
        this.L.j(this.M, true, false);
        ra1 ra1Var = new ra1(this, context, this, this.n, this.resourceProvider, (byte) 0);
        this.N = ra1Var;
        this.M.addView(ra1Var);
        this.L.setCallFragmentContextView(this.N);
        this.n.addView(this.L, nqh.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new tz(this, (byte) 5));
        if (this.s) {
            View view2 = this.fragmentView;
            oa1 oa1Var = new oa1(this);
            WeakHashMap weakHashMap = fef.a;
            xdf.i(view2, oa1Var);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int r18, int r19, java.lang.Object... r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.za1.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final boolean e0(MotionEvent motionEvent, boolean z) {
        return true;
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.c, 0, new Class[]{ph6.class}, new String[]{"progressBar"}, (Drawable[]) null, (dke) null, aje.b6));
        qu4 qu4Var = this.f;
        if (qu4Var != null) {
            arrayList.add(new eke(qu4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.I9));
            arrayList.add(new eke(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.J9));
            arrayList.add(new eke(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.K9));
        }
        return arrayList;
    }

    public final void i0(ArrayList arrayList, va1 va1Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        boolean n0 = n0(arrayList);
        ArrayList arrayList2 = this.K;
        if (n0) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList2.remove(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id));
            }
            ji2 ji2Var = va1Var.e;
            if (ji2Var != null) {
                ji2Var.a(false, true);
            }
            w0();
            return;
        }
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Integer valueOf = Integer.valueOf(((TLRPC.Message) arrayList.get(i2)).id);
            if (!arrayList2.contains(valueOf)) {
                arrayList2.add(valueOf);
            }
        }
        ji2 ji2Var2 = va1Var.e;
        if (ji2Var2 != null) {
            ji2Var2.a(true, true);
        }
        w0();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        this.f.setTranslationY(((-this.V) - this.T) - this.U);
    }

    @Override
    public final d75 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k0() {
        t4f t4fVar = this.c;
        dx5 dx5Var = this.mSystemInsets;
        di0.i(t4fVar, dx5Var.b, dx5Var.d, a.getCurrentActionBarHeight() + ((int) this.L.c(nm.M(7.0f))), this.S);
        this.d.getLayoutParams().height = this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + this.mSystemInsets.b + ((int) this.L.c(nm.M(7.0f)));
        ((ViewGroup.MarginLayoutParams) this.L.getLayoutParams()).topMargin = (di0.h(this.mSystemInsets.b) - nm.M(14.0f)) - nm.M(7.0f);
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.setPadding(0, 0, 0, this.V + this.S);
    }

    public final void l0(int i, int i2) {
        if (this.y) {
            return;
        }
        this.y = true;
        fq0 fq0Var = this.a;
        if (fq0Var != null && !this.H) {
            fq0Var.c();
        }
        t4f t4fVar = this.c;
        if (t4fVar != null) {
            t4fVar.j3.O(true);
        }
        n2e n2eVar = new n2e();
        n2eVar.limit = i2;
        n2eVar.peer = new TLObject();
        n2eVar.filter = new TLObject();
        n2eVar.q = "";
        n2eVar.offset_id = i;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(n2eVar, new fg(this, (byte) 10), 2), this.classGuid);
    }

    public final void m0(boolean z) {
        ji2 ji2Var;
        this.simpleActionBar.M();
        this.K.clear();
        int childCount = this.c.getChildCount();
        int i = 0;
        while (true) {
            t4f t4fVar = this.c;
            if (i < childCount) {
                View childAt = t4fVar.getChildAt(i);
                if ((childAt instanceof va1) && (ji2Var = ((va1) childAt).e) != null) {
                    ji2Var.a(false, z);
                }
                i++;
            } else {
                t4fVar.j3.O(true);
                return;
            }
        }
    }

    public final boolean n0(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (this.K.contains(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0(org.telegram.tgnet.TLObject r18, org.telegram.tgnet.TLRPC.TL_error r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.za1.o0(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.simpleActionBar.N()) {
            if (z) {
                m0(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        int i;
        super.onFragmentCreate();
        int i2 = 0;
        l0(0, 50);
        gj7 messagesController = getMessagesController();
        messagesController.getClass();
        this.J = new ArrayList(messagesController.h.keySet());
        fha fhaVar = this.R;
        if (fhaVar != null) {
            fhaVar.a();
            this.R = null;
        }
        yv7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        fha fhaVar2 = new fha(notificationCenter, this);
        fhaVar2.b(1);
        fhaVar2.b(yv7.v);
        fhaVar2.b(yv7.B2);
        fhaVar2.b(yv7.V);
        fhaVar2.b(yv7.x2);
        this.R = fhaVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.r = bundle.getBoolean("needFinishFragment", true);
            this.s = this.arguments.getBoolean("hasMainTabs", false);
        }
        if (this.s) {
            i = nm.M(72.0f);
        } else {
            i = 0;
        }
        this.S = i;
        if (this.s) {
            i2 = nm.M(64.0f);
        }
        this.T = i2;
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        fha fhaVar = this.R;
        if (fhaVar != null) {
            fhaVar.a();
            this.R = null;
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.V = i4;
        k0();
        j0();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        boolean z;
        boolean z2;
        boolean z3;
        if (i != 101 && i != 102 && i != 103) {
            return;
        }
        int length = iArr.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                if (iArr[i2] != 0) {
                    z = false;
                    break;
                }
                i2++;
            } else {
                z = true;
                break;
            }
        }
        rzc rzcVar = null;
        if (iArr.length > 0 && z) {
            if (i == 103) {
                yhf.l(this.P, null, false, null, getParentActivity(), this, getAccountInstance());
                return;
            }
            if (this.O != null) {
                rzcVar = getMessagesController().c2(this.O.id);
            }
            qzc qzcVar = this.O;
            if (i == 102) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i != 102 && (rzcVar == null || !rzcVar.video_calls_available)) {
                z3 = false;
            } else {
                z3 = true;
            }
            yhf.m(qzcVar, z2, z3, getParentActivity(), null, getAccountInstance());
            return;
        }
        yhf.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        super.onResume();
        t4f t4fVar = this.c;
        if (t4fVar != null) {
            t4fVar.j3.O(true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            t4f t4fVar = this.c;
            if (t4fVar != null) {
                int childCount = t4fVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof va1) {
                        ((va1) childAt).d.x(0);
                    }
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void p0(ze zeVar, TLObject tLObject, HashSet hashSet, j4c j4cVar, boolean z, TLRPC.TL_error tL_error) {
        zeVar.dismiss();
        if (tLObject instanceof ogd) {
            ogd ogdVar = (ogd) tLObject;
            getMessagesController().q4(ogdVar.users, false);
            getMessagesController().j4(ogdVar.chats, false);
            if (ogdVar.participants.isEmpty()) {
                showDialog(new e33(getParentActivity(), hashSet));
            } else {
                yhf.g(getParentActivity(), this.currentAccount, j4cVar, z, ogdVar.call, null);
            }
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                showDialog(new e33(getParentActivity(), hashSet));
            } else {
                u41.b0(this).g0(tL_error, false);
            }
        }
    }

    public final void q0(ze zeVar, TLObject tLObject, HashSet hashSet, j4c j4cVar, boolean z, TLRPC.TL_error tL_error) {
        zeVar.dismiss();
        if (tLObject instanceof ogd) {
            ogd ogdVar = (ogd) tLObject;
            getMessagesController().q4(ogdVar.users, false);
            getMessagesController().j4(ogdVar.chats, false);
            if (ogdVar.participants.isEmpty()) {
                showDialog(new e33(getParentActivity(), hashSet));
            } else {
                yhf.g(getParentActivity(), this.currentAccount, j4cVar, z, ogdVar.call, null);
            }
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                showDialog(new e33(getParentActivity(), hashSet));
            } else {
                u41.b0(this).g0(tL_error, false);
            }
        }
    }

    public final void r0(d3f d3fVar, View view) {
        int i = d3fVar.d;
        if (i == 2) {
            t0(true);
            n41 J = u41.b0(this).J(2131623990, nm.X2(ki6.M0(2131749100, null)), ki6.M0(2131743334, null), 5000, true, new fa1(this, (byte) 0));
            J.j = 5000;
            J.j();
        } else if (i == 1) {
            s0(this);
        } else {
            Object obj = d3fVar.H;
            boolean z = obj instanceof wa1;
            int i2 = yv7.s;
            if (z) {
                wa1 wa1Var = (wa1) obj;
                ArrayList arrayList = wa1Var.c;
                if (this.simpleActionBar.N()) {
                    i0(arrayList, (va1) view);
                } else if (wa1Var.a != 0 && !arrayList.isEmpty()) {
                    boolean z2 = wa1Var.e;
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList2 = wa1Var.b;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayList2.get(i3);
                        i3++;
                        hashSet.add(Long.valueOf(((qzc) obj2).id));
                    }
                    ?? tLObject = new TLObject();
                    tLObject.msg_id = ((TLRPC.Message) arrayList.get(0)).id;
                    ze zeVar = new ze(3, null, getParentActivity());
                    ?? tLMethod = new TLMethod();
                    tLMethod.call = tLObject;
                    tLMethod.limit = getMessagesController().r4.M3.f();
                    zeVar.setOnCancelListener(new ha1(this, getConnectionsManager().sendRequest(tLMethod, new ga1(this, zeVar, hashSet, tLObject, z2, (byte) 0)), (byte) 0));
                    zeVar.r(600L);
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", xa7.E0((TLRPC.Message) arrayList.get(0)));
                    bundle.putInt("message_id", ((TLRPC.Message) arrayList.get(0)).id);
                    getNotificationCenter().k(i2, new Object[0]);
                    presentFragment(new yv1(bundle), this.r);
                }
            } else if (view instanceof ya1) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", ((ya1) view).c.id);
                getNotificationCenter().k(i2, new Object[0]);
                presentFragment(new yv1(bundle2), this.r);
            }
        }
    }

    public final void t0(boolean z) {
        if (z == getUserConfig().a0) {
            return;
        }
        b6f userConfig = getUserConfig();
        if (userConfig.a0 != z) {
            userConfig.a0 = z;
            userConfig.u(false);
        }
        this.c.j3.O(true);
        tta ttaVar = this.w;
        if (ttaVar != null) {
            ttaVar.Q(4, getMessagesController().w());
        }
        yv7.f(this.currentAccount).k(yv7.X5, new Object[0]);
    }

    @Override
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(boolean z) {
        int i;
        int M;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        ze zeVar = alertDialog$Builder.a;
        if (z) {
            zeVar.V = ki6.M0(2131751512, null);
            zeVar.X = ki6.M0(2131751511, null);
        } else {
            zeVar.V = ki6.M0(2131751482, null);
            zeVar.X = ki6.M0(2131751422, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        ni2 ni2Var = new ni2(getParentActivity(), 1);
        ni2Var.setBackground(aje.L0(false));
        ni2Var.e(ki6.M0(2131751481, null), "", false, false, false);
        if (ki6.a0) {
            i = nm.M(8.0f);
        } else {
            i = 0;
        }
        if (ki6.a0) {
            M = 0;
        } else {
            M = nm.M(8.0f);
        }
        ni2Var.setPadding(i, 0, M, 0);
        frameLayout.addView(ni2Var, nqh.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        ni2Var.setOnClickListener(new kf(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(ki6.M0(2131751521, null), new ii(this, z, zArr, (byte) 2));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        showDialog(zeVar);
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            cke.X(textView, aje.k7, null);
        }
    }

    public final void w0() {
        boolean z;
        boolean N = this.simpleActionBar.N();
        ArrayList arrayList = this.K;
        if (N) {
            z = true;
            if (arrayList.isEmpty()) {
                m0(true);
                return;
            }
        } else {
            mta mtaVar = this.simpleActionBar;
            if (mtaVar.e == null) {
                mtaVar.B().c(2, 2131232123, nm.M(54.0f), ki6.M0(2131751521, null));
            }
            this.simpleActionBar.h0();
            z = false;
        }
        this.simpleActionBar.Z(arrayList.size(), z);
    }

    @Override
    public final void y() {
        if (this.b.K0() < 15) {
            this.c.E0(0);
            return;
        }
        m27 m27Var = this.e;
        m27Var.b = 1;
        m27Var.d(0, 0, false, false);
    }

    public za1() {
        this(null);
    }

    @Override
    public final void L() {
    }
}
