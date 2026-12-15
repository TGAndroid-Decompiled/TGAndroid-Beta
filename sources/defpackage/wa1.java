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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class wa1 extends e implements ov7, yp6 {
    public boolean E;
    public boolean F;
    public ArrayList G;
    public final ArrayList H;
    public rm3 I;
    public FrameLayout J;
    public ma1 K;
    public TLRPC.User L;
    public TLRPC.Chat M;
    public Long N;
    public q9d O;
    public int P;
    public int Q;
    public float R;
    public int S;
    public sp0 a;
    public ob6 b;
    public yjc c;
    public View d;
    public l27 e;
    public wt4 f;
    public ro4 h;
    public ka1 n;
    public boolean r;
    public boolean s;
    public jva w;
    public final ArrayList x;
    public boolean y;

    public wa1(Bundle bundle) {
        super(bundle);
        this.r = true;
        this.x = new ArrayList();
        this.H = new ArrayList();
    }

    public static void l0(e eVar) {
        eVar.presentFragment(new qa1(zu2.j("isCall", true), eVar.getCurrentAccount(), eVar));
    }

    public static void n0(final Context context, int i, TLRPC.InputGroupCall inputGroupCall, String str, final ayb aybVar, boolean z, final boolean z2) {
        String str2;
        int i2;
        final byte b;
        int i3 = eyb.b5;
        int u0 = eyb.u0(i3, aybVar);
        final vy0 vy0Var = new vy0(1, aybVar, context, false);
        vy0Var.o0(u0);
        vy0Var.H(u0);
        vy0Var.p0(i3);
        vy0Var.I(i3);
        final String[] strArr = {str};
        LinearLayout i4 = qs9.i(context, 1);
        i4.setPadding(0, 0, 0, bm.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        i4.addView(frameLayout, j3f.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232800);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, j3f.e(-1, -1, 17));
        int M = bm.M(80.0f);
        int i5 = eyb.xi;
        ShapeDrawable H = eyb.H(M, eyb.u0(i5, aybVar));
        czb M2 = gzb.M(i5);
        frameLayout2.setBackground(H);
        gzb.j(frameLayout2, H, M2, null, aybVar);
        frameLayout.addView(frameLayout2, j3f.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231250);
        int i6 = eyb.s6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        gzb.s(imageView2, i6, aybVar, mode);
        int i7 = eyb.c6;
        xv9 c0 = eyb.c0(eyb.u0(i7, aybVar), 1, -1);
        czb M3 = gzb.M(i7);
        imageView2.setBackground(c0);
        gzb.j(imageView2, c0, null, M3, aybVar);
        if (z2) {
            frameLayout.addView(imageView2, j3f.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i8 = eyb.A6;
        gd6 a = mbf.a(context, 20.0f, i8, true, aybVar);
        a.setText(ii6.M0(2131749193, null));
        a.setGravity(17);
        i4.addView(a, j3f.t(-1, -2, 17, 32, 16, 32, 8));
        gd6 a2 = mbf.a(context, 14.0f, i8, false, aybVar);
        a2.setText(ii6.M0(2131749194, null));
        a2.setGravity(17);
        a2.setMaxWidth(vm5.a(a2.getText(), a2.getPaint()));
        i4.addView(a2, j3f.t(-1, -2, 17, 32, 0, 32, 18));
        if (str.startsWith("https://")) {
            str2 = str.substring(8);
        } else {
            str2 = str;
        }
        final FrameLayout frameLayout3 = new FrameLayout(context);
        t9f.b(frameLayout3, 0.01f, 1.2f);
        int i9 = eyb.U6;
        xv9 W = eyb.W(eyb.u0(i9, aybVar), eyb.s(eyb.u0(i9, aybVar), eyb.u0(i7, aybVar)), 12, 12);
        czb M4 = gzb.M(i9);
        czb p = gzb.p(i9, i7);
        frameLayout3.setBackground(W);
        gzb.j(frameLayout3, W, M4, p, aybVar);
        i4.addView(frameLayout3, j3f.t(-1, -2, 7, 16, 0, 16, 0));
        gd6 a3 = mbf.a(context, 13.0f, i8, false, aybVar);
        a3.setPadding(bm.M(16.0f), bm.M(14.0f), 0, bm.M(14.0f));
        a3.setText(str2);
        frameLayout3.addView(a3, j3f.d(-1, -1.0f, 119, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(2131231250));
        imageView3.setContentDescription(ii6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        gzb.s(imageView3, eyb.l5, aybVar, mode);
        frameLayout3.addView(imageView3, j3f.e(40, 48, 21));
        LinearLayout i10 = qs9.i(context, 0);
        i4.addView(i10, j3f.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        o61 o61Var = new o61(aybVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) ii6.M0(2131749201, null));
        spannableStringBuilder.setSpan(new ip2(2131232114, 0), 0, 1, 33);
        o61Var.i(spannableStringBuilder, false, true);
        i10.addView(o61Var, j3f.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        o61 o61Var2 = new o61(aybVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) ii6.M0(2131749195, null));
        spannableStringBuilder2.setSpan(new ip2(2131232374, 0), 0, 1, 33);
        o61Var2.i(spannableStringBuilder2, false, true);
        i10.addView(o61Var2, j3f.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        vy0[] vy0VarArr = new vy0[1];
        if (z) {
            na1 na1Var = new na1(context, aybVar);
            na1Var.setGravity(17);
            gzb.X(na1Var, eyb.t6, aybVar);
            na1Var.setText(" " + ii6.M0(2131749200, null) + " ");
            na1Var.setTextSize(14.0f);
            i4.addView(na1Var, j3f.t(190, -2, 1, 28, 12, 28, 8));
            i2 = i;
            ql7 ql7Var = new ql7(str, i2, vy0VarArr, (byte) 9);
            gd6 a4 = mbf.a(context, 14.0f, i8, false, aybVar);
            a4.setText(bm.G2(bm.Q2(ii6.M0(2131749199, null), -1, 0, ql7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(vm5.a(a4.getText(), a4.getPaint()));
            i4.addView(a4, j3f.t(-1, -2, 17, 32, 8, 32, 12));
            t9f.b(a4, 0.05f, 1.2f);
            b = 1;
            a4.setOnClickListener(new x81(ql7Var, (byte) 1));
        } else {
            i2 = i;
            b = 1;
        }
        vy0Var.N = i4;
        vy0Var.show();
        vy0VarArr[0] = vy0Var;
        frameLayout3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b2 = r4;
                ayb aybVar2 = aybVar;
                vy0 vy0Var2 = vy0Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        bm.g(strArr2[0]);
                        new m41(vy0Var2.E, aybVar2).i(ii6.M0(2131748639, null)).j();
                        return;
                    default:
                        bm.g(strArr2[0]);
                        new m41(vy0Var2.E, aybVar2).i(ii6.M0(2131748639, null)).j();
                        return;
                }
            }
        });
        o61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b2 = b;
                ayb aybVar2 = aybVar;
                vy0 vy0Var2 = vy0Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        bm.g(strArr2[0]);
                        new m41(vy0Var2.E, aybVar2).i(ii6.M0(2131748639, null)).j();
                        return;
                    default:
                        bm.g(strArr2[0]);
                        new m41(vy0Var2.E, aybVar2).i(ii6.M0(2131748639, null)).j();
                        return;
                }
            }
        });
        final pu puVar = new pu(inputGroupCall, i2, strArr, frameLayout3, a3, vy0Var, aybVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                vy0 vy0Var2 = vy0.this;
                my0 my0Var = vy0Var2.c;
                ayb aybVar2 = aybVar;
                t06 I = t06.I(my0Var, aybVar2, frameLayout3);
                String M0 = ii6.M0(2131751726, null);
                String[] strArr2 = strArr;
                I.b(2131232113, M0, new xw0(strArr2, vy0Var2, aybVar2, (byte) 13), false);
                I.b(2131232330, ii6.M0(2131750423, null), new i41(context, strArr2, (byte) 6), false);
                I.m(2131232118, puVar, ii6.M0(2131745662, null), z2, true);
                I.c0();
            }
        });
        o61Var2.setOnClickListener(new hi(context, str, strArr, aybVar, vy0Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new wg(vy0Var, aybVar, imageView2, puVar, (byte) 7));
        }
    }

    @Override
    public final n55 B() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        return true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eyb.F6));
        hashSet.add(Integer.valueOf(eyb.V6));
        hashSet.add(Integer.valueOf(eyb.l7));
        hashSet.add(Integer.valueOf(eyb.u6));
        hashSet.add(Integer.valueOf(eyb.O7));
        hashSet.add(Integer.valueOf(eyb.N7));
        hashSet.add(Integer.valueOf(eyb.M7));
        hashSet.add(Integer.valueOf(eyb.L7));
        hashSet.add(Integer.valueOf(eyb.K7));
        hashSet.add(Integer.valueOf(eyb.J7));
        hashSet.add(Integer.valueOf(eyb.I7));
        hashSet.add(Integer.valueOf(eyb.D7));
        hashSet.add(Integer.valueOf(eyb.T8));
        hashSet.add(Integer.valueOf(eyb.R8));
        hashSet.add(Integer.valueOf(eyb.j6));
        hashSet.add(Integer.valueOf(eyb.t9));
        hashSet.add(Integer.valueOf(eyb.u9));
        hashSet.add(Integer.valueOf(eyb.Rl));
        hashSet.add(Integer.valueOf(eyb.v6));
        hashSet.add(Integer.valueOf(eyb.W6));
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.X6));
        hashSet.add(Integer.valueOf(eyb.n8));
        hashSet.add(Integer.valueOf(eyb.u8));
        hashSet.add(Integer.valueOf(eyb.p8));
        hashSet.add(Integer.valueOf(eyb.m8));
    }

    public final void b0(ArrayList arrayList, sa1 sa1Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        boolean g0 = g0(arrayList);
        ArrayList arrayList2 = this.H;
        if (g0) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList2.remove(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id));
            }
            yi2 yi2Var = sa1Var.e;
            if (yi2Var != null) {
                yi2Var.a(false, true);
            }
            p0();
            return;
        }
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Integer valueOf = Integer.valueOf(((TLRPC.Message) arrayList.get(i2)).id);
            if (!arrayList2.contains(valueOf)) {
                arrayList2.add(valueOf);
            }
        }
        yi2 yi2Var2 = sa1Var.e;
        if (yi2Var2 != null) {
            yi2Var2.a(true, true);
        }
        p0();
    }

    public final void c0() {
        this.f.setTranslationY(((-this.S) - this.Q) - this.R);
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        if (!this.s) {
            this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        }
        this.simpleActionBar.setTitle(ii6.M0(2131752571, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 17));
        jva a = this.simpleActionBar.D().a(10, 2131231250);
        this.w = a;
        a.setContentDescription(ii6.M0(2131754834, null));
        this.w.e(4, 2131232063, ii6.M0(2131749043, null));
        this.w.Q(4, getMessagesController().w());
        c8 e = this.w.e(3, 2131232118, ii6.M0(2131751548, null));
        int i2 = eyb.j7;
        e.d(getThemedColor(i2), getThemedColor(i2));
        yjc yjcVar = new yjc(this, new c(this, (byte) 21), new ja1(this), new ja1(this));
        this.c = yjcVar;
        yjcVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.y1();
        this.c.setSectionsDrawBackground(true);
        this.c.h3.r = false;
        ka1 ka1Var = new ka1((byte) 0, context, this);
        this.n = ka1Var;
        this.fragmentView = ka1Var;
        ro4 ro4Var = new ro4(context, null);
        this.h = ro4Var;
        ro4Var.setViewType(8);
        gzb.h(eyb.U6, null, this.h);
        this.h.x = false;
        this.a = new sp0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        yjc yjcVar2 = this.c;
        ob6 ob6Var = new ob6(1, false);
        this.b = ob6Var;
        yjcVar2.setLayoutManager(ob6Var);
        yjc yjcVar3 = this.c;
        if (ii6.a0) {
            i = 1;
        } else {
            i = 2;
        }
        yjcVar3.setVerticalScrollbarPosition(i);
        l27 l27Var = new l27(this.c, this.b);
        this.e = l27Var;
        m45 m45Var = this.glassEngine;
        Objects.requireNonNull(m45Var);
        l27Var.h = new mh0(m45Var, (byte) 26);
        this.n.addView(this.c, j3f.e(-1, -1, 3));
        this.n.addView(this.a, j3f.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().b(this.d));
        this.n.addView(this.d, j3f.e(-1, 0, 48));
        this.c.setOnScrollListener(new la1(this));
        boolean z = this.y;
        sp0 sp0Var = this.a;
        if (z) {
            sp0Var.c();
        } else {
            sp0Var.d();
        }
        wt4 wt4Var = new wt4(this.resourceProvider, context, false);
        this.f = wt4Var;
        wt4Var.c.setImageResource(2131231095);
        this.f.setContentDescription(ii6.M0(2131752609, null));
        this.f.setOnClickListener(new z91(this, (byte) 1));
        this.n.addView(this.f, wt4.b());
        rm3 rm3Var = new rm3(context);
        this.I = rm3Var;
        rm3Var.setPadding(bm.M(11.0f), bm.M(7.0f) + bm.M(14.0f), bm.M(11.0f), bm.M(7.0f) + bm.M(14.0f));
        this.I.setOnAnimatedHeightChangedListener(new aa1(this, (byte) 1));
        rm3 rm3Var2 = this.I;
        rm0 c = getBaseSimpleGlass().c.c(this.I, null, false);
        c.q(s4e.n(this.resourceProvider));
        c.s(bm.M(24.0f));
        c.r(bm.M(7.0f));
        rm3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.J = frameLayout;
        this.I.addView(frameLayout);
        this.I.j(this.J, true, false);
        ma1 ma1Var = new ma1(this, context, this, this.n, this.resourceProvider);
        this.K = ma1Var;
        this.J.addView(ma1Var);
        this.I.setCallFragmentContextView(this.K);
        this.n.addView(this.I, j3f.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new dz(this, (byte) 4));
        if (this.s) {
            View view2 = this.fragmentView;
            ja1 ja1Var = new ja1(this);
            WeakHashMap weakHashMap = trc.a;
            lrc.i(view2, ja1Var);
        }
        return this.fragmentView;
    }

    public final void d0() {
        yjc yjcVar = this.c;
        vw5 vw5Var = this.mSystemInsets;
        oh0.i(yjcVar, vw5Var.b, vw5Var.d, a.getCurrentActionBarHeight() + ((int) this.I.c(bm.M(7.0f))), this.P);
        this.d.getLayoutParams().height = this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + this.mSystemInsets.b + ((int) this.I.c(bm.M(7.0f)));
        ((ViewGroup.MarginLayoutParams) this.I.getLayoutParams()).topMargin = (oh0.h(this.mSystemInsets.b) - bm.M(14.0f)) - bm.M(7.0f);
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.setPadding(0, 0, 0, this.S + this.P);
    }

    @Override
    public final void didReceivedNotification(int r18, int r19, java.lang.Object... r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa1.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e0(int i, int i2) {
        if (this.y) {
            return;
        }
        this.y = true;
        sp0 sp0Var = this.a;
        if (sp0Var != null && !this.E) {
            sp0Var.c();
        }
        yjc yjcVar = this.c;
        if (yjcVar != null) {
            yjcVar.h3.O(true);
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        tL_messages_search.limit = i2;
        tL_messages_search.peer = new TLRPC.TL_inputPeerEmpty();
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterPhoneCalls();
        tL_messages_search.q = "";
        tL_messages_search.offset_id = i;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_search, new tf(this, (byte) 10), 2), this.classGuid);
    }

    public final void f0(boolean z) {
        yi2 yi2Var;
        this.simpleActionBar.L();
        this.H.clear();
        int childCount = this.c.getChildCount();
        int i = 0;
        while (true) {
            yjc yjcVar = this.c;
            if (i < childCount) {
                View childAt = yjcVar.getChildAt(i);
                if ((childAt instanceof sa1) && (yi2Var = ((sa1) childAt).e) != null) {
                    yi2Var.a(false, z);
                }
                i++;
            } else {
                yjcVar.h3.O(true);
                return;
            }
        }
    }

    public final boolean g0(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (this.H.contains(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final eg9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new izb(this.c, 0, new Class[]{nh6.class}, new String[]{"progressBar"}, (Drawable[]) null, (hzb) null, eyb.b6));
        wt4 wt4Var = this.f;
        if (wt4Var != null) {
            arrayList.add(new izb(wt4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.I9));
            arrayList.add(new izb(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.J9));
            arrayList.add(new izb(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.K9));
        }
        return arrayList;
    }

    public final void h0(org.telegram.tgnet.TLObject r18, org.telegram.tgnet.TLRPC.TL_error r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa1.h0(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    public final void i0(de deVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        deVar.dismiss();
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            getMessagesController().k4(groupcall.users, false);
            getMessagesController().d4(groupcall.chats, false);
            if (groupcall.participants.isEmpty()) {
                showDialog(new c43(getParentActivity(), hashSet));
            } else {
                jvc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
            }
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                showDialog(new c43(getParentActivity(), hashSet));
            } else {
                m41.b0(this).g0(tL_error, false);
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final n55 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(de deVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        deVar.dismiss();
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            getMessagesController().k4(groupcall.users, false);
            getMessagesController().d4(groupcall.chats, false);
            if (groupcall.participants.isEmpty()) {
                showDialog(new c43(getParentActivity(), hashSet));
            } else {
                jvc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
            }
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                showDialog(new c43(getParentActivity(), hashSet));
            } else {
                m41.b0(this).g0(tL_error, false);
            }
        }
    }

    public final void k0(iic iicVar, View view) {
        int i = iicVar.d;
        if (i == 2) {
            m0(true);
            e41 J = m41.b0(this).J(2131623990, bm.V2(ii6.M0(2131749179, null)), ii6.M0(2131743443, null), 5000, true, new aa1(this, (byte) 0));
            J.j = 5000;
            J.j();
        } else if (i == 1) {
            l0(this);
        } else {
            Object obj = iicVar.H;
            boolean z = obj instanceof ta1;
            int i2 = sv7.s;
            if (z) {
                ta1 ta1Var = (ta1) obj;
                ArrayList arrayList = ta1Var.c;
                if (this.simpleActionBar.M()) {
                    b0(arrayList, (sa1) view);
                } else if (ta1Var.a != 0 && !arrayList.isEmpty()) {
                    boolean z2 = ta1Var.e;
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList2 = ta1Var.b;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayList2.get(i3);
                        i3++;
                        hashSet.add(Long.valueOf(((TLRPC.User) obj2).id));
                    }
                    TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                    tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) arrayList.get(0)).id;
                    de deVar = new de(3, null, getParentActivity());
                    TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                    getgroupcall.call = tL_inputGroupCallInviteMessage;
                    getgroupcall.limit = getMessagesController().n4.F3.f();
                    deVar.setOnCancelListener(new ca1(this, getConnectionsManager().sendRequest(getgroupcall, new ba1(this, deVar, hashSet, tL_inputGroupCallInviteMessage, z2, (byte) 0)), (byte) 0));
                    deVar.r(600L);
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", bb7.B0((TLRPC.Message) arrayList.get(0)));
                    bundle.putInt("message_id", ((TLRPC.Message) arrayList.get(0)).id);
                    getNotificationCenter().k(i2, new Object[0]);
                    presentFragment(new gw1(bundle), this.r);
                }
            } else if (view instanceof va1) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", ((va1) view).c.id);
                getNotificationCenter().k(i2, new Object[0]);
                presentFragment(new gw1(bundle2), this.r);
            }
        }
    }

    public final void m0(boolean z) {
        if (z == getUserConfig().X) {
            return;
        }
        glc userConfig = getUserConfig();
        if (userConfig.X != z) {
            userConfig.X = z;
            userConfig.u(false);
        }
        this.c.h3.O(true);
        jva jvaVar = this.w;
        if (jvaVar != null) {
            jvaVar.Q(4, getMessagesController().w());
        }
        sv7.f(this.currentAccount).k(sv7.T5, new Object[0]);
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0(boolean z) {
        int i;
        int M;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        de deVar = alertDialog$Builder.a;
        if (z) {
            deVar.S = ii6.M0(2131751548, null);
            deVar.U = ii6.M0(2131751547, null);
        } else {
            deVar.S = ii6.M0(2131751518, null);
            deVar.U = ii6.M0(2131751458, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        dj2 dj2Var = new dj2(getParentActivity(), 1);
        dj2Var.setBackground(eyb.K0(false));
        dj2Var.e(ii6.M0(2131751517, null), "", false, false, false);
        if (ii6.a0) {
            i = bm.M(8.0f);
        } else {
            i = 0;
        }
        if (ii6.a0) {
            M = 0;
        } else {
            M = bm.M(8.0f);
        }
        dj2Var.setPadding(i, 0, M, 0);
        frameLayout.addView(dj2Var, j3f.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        dj2Var.setOnClickListener(new xe(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(ii6.M0(2131751557, null), new vh(this, z, zArr, (byte) 2));
        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
        showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            gzb.X(textView, eyb.k7, null);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.simpleActionBar.M()) {
            if (z) {
                f0(true);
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
        e0(0, 50);
        mj7 messagesController = getMessagesController();
        messagesController.getClass();
        this.G = new ArrayList(messagesController.h.keySet());
        q9d q9dVar = this.O;
        if (q9dVar != null) {
            q9dVar.a();
            this.O = null;
        }
        sv7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        q9d q9dVar2 = new q9d(notificationCenter, this);
        q9dVar2.b(1);
        q9dVar2.b(sv7.v);
        q9dVar2.b(sv7.B2);
        q9dVar2.b(sv7.V);
        q9dVar2.b(sv7.x2);
        this.O = q9dVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.r = bundle.getBoolean("needFinishFragment", true);
            this.s = this.arguments.getBoolean("hasMainTabs", false);
        }
        if (this.s) {
            i = bm.M(72.0f);
        } else {
            i = 0;
        }
        this.P = i;
        if (this.s) {
            i2 = bm.M(64.0f);
        }
        this.Q = i2;
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        q9d q9dVar = this.O;
        if (q9dVar != null) {
            q9dVar.a();
            this.O = null;
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.S = i4;
        d0();
        c0();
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
        TLRPC.UserFull userFull = null;
        if (iArr.length > 0 && z) {
            if (i == 103) {
                jvc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
                return;
            }
            if (this.L != null) {
                userFull = getMessagesController().Y1(this.L.id);
            }
            TLRPC.User user = this.L;
            if (i == 102) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i != 102 && (userFull == null || !userFull.video_calls_available)) {
                z3 = false;
            } else {
                z3 = true;
            }
            jvc.m(user, z2, z3, getParentActivity(), null, getAccountInstance());
            return;
        }
        jvc.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        super.onResume();
        yjc yjcVar = this.c;
        if (yjcVar != null) {
            yjcVar.h3.O(true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            yjc yjcVar = this.c;
            if (yjcVar != null) {
                int childCount = yjcVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof sa1) {
                        ((sa1) childAt).d.A(0);
                    }
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void p0() {
        boolean z;
        boolean M = this.simpleActionBar.M();
        ArrayList arrayList = this.H;
        if (M) {
            z = true;
            if (arrayList.isEmpty()) {
                f0(true);
                return;
            }
        } else {
            cva cvaVar = this.simpleActionBar;
            if (cvaVar.e == null) {
                cvaVar.A().c(2, 2131232118, bm.M(54.0f), ii6.M0(2131751557, null));
            }
            this.simpleActionBar.f0();
            z = false;
        }
        this.simpleActionBar.Y(arrayList.size(), z);
    }

    @Override
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void w() {
        if (this.b.K0() < 15) {
            this.c.D0(0);
            return;
        }
        l27 l27Var = this.e;
        l27Var.b = 1;
        l27Var.d(0, 0, false, false);
    }

    public wa1() {
        this(null);
    }

    @Override
    public final void H() {
    }
}
