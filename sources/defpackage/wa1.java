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
public final class wa1 extends e implements kv7, vp6 {
    public boolean E;
    public boolean F;
    public ArrayList G;
    public final ArrayList H;
    public qm3 I;
    public FrameLayout J;
    public ma1 K;
    public TLRPC.User L;
    public TLRPC.Chat M;
    public Long N;
    public f9d O;
    public int P;
    public int Q;
    public float R;
    public int S;
    public sp0 a;
    public lb6 b;
    public pjc c;
    public View d;
    public h27 e;
    public tt4 f;
    public oo4 h;
    public ka1 n;
    public boolean r;
    public boolean s;
    public fva w;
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

    public static void n0(final Context context, int i, TLRPC.InputGroupCall inputGroupCall, String str, final rxb rxbVar, boolean z, final boolean z2) {
        String str2;
        int i2;
        final byte b;
        int i3 = vxb.b5;
        int u0 = vxb.u0(i3, rxbVar);
        final vy0 vy0Var = new vy0(1, rxbVar, context, false);
        vy0Var.o0(u0);
        vy0Var.H(u0);
        vy0Var.p0(i3);
        vy0Var.I(i3);
        final String[] strArr = {str};
        LinearLayout i4 = ms9.i(context, 1);
        i4.setPadding(0, 0, 0, bm.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        i4.addView(frameLayout, x2f.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232800);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, x2f.e(-1, -1, 17));
        int M = bm.M(80.0f);
        int i5 = vxb.xi;
        ShapeDrawable H = vxb.H(M, vxb.u0(i5, rxbVar));
        tyb M2 = xyb.M(i5);
        frameLayout2.setBackground(H);
        xyb.j(frameLayout2, H, M2, null, rxbVar);
        frameLayout.addView(frameLayout2, x2f.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231250);
        int i6 = vxb.s6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        xyb.s(imageView2, i6, rxbVar, mode);
        int i7 = vxb.c6;
        tv9 c0 = vxb.c0(vxb.u0(i7, rxbVar), 1, -1);
        tyb M3 = xyb.M(i7);
        imageView2.setBackground(c0);
        xyb.j(imageView2, c0, null, M3, rxbVar);
        if (z2) {
            frameLayout.addView(imageView2, x2f.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i8 = vxb.A6;
        dd6 a = abf.a(context, 20.0f, i8, true, rxbVar);
        a.setText(fi6.M0(2131749193, null));
        a.setGravity(17);
        i4.addView(a, x2f.t(-1, -2, 17, 32, 16, 32, 8));
        dd6 a2 = abf.a(context, 14.0f, i8, false, rxbVar);
        a2.setText(fi6.M0(2131749194, null));
        a2.setGravity(17);
        a2.setMaxWidth(sm5.a(a2.getText(), a2.getPaint()));
        i4.addView(a2, x2f.t(-1, -2, 17, 32, 0, 32, 18));
        if (str.startsWith("https://")) {
            str2 = str.substring(8);
        } else {
            str2 = str;
        }
        final FrameLayout frameLayout3 = new FrameLayout(context);
        h9f.b(frameLayout3, 0.01f, 1.2f);
        int i9 = vxb.U6;
        tv9 W = vxb.W(vxb.u0(i9, rxbVar), vxb.s(vxb.u0(i9, rxbVar), vxb.u0(i7, rxbVar)), 12, 12);
        tyb M4 = xyb.M(i9);
        tyb p = xyb.p(i9, i7);
        frameLayout3.setBackground(W);
        xyb.j(frameLayout3, W, M4, p, rxbVar);
        i4.addView(frameLayout3, x2f.t(-1, -2, 7, 16, 0, 16, 0));
        dd6 a3 = abf.a(context, 13.0f, i8, false, rxbVar);
        a3.setPadding(bm.M(16.0f), bm.M(14.0f), 0, bm.M(14.0f));
        a3.setText(str2);
        frameLayout3.addView(a3, x2f.d(-1, -1.0f, 119, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(2131231250));
        imageView3.setContentDescription(fi6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        xyb.s(imageView3, vxb.l5, rxbVar, mode);
        frameLayout3.addView(imageView3, x2f.e(40, 48, 21));
        LinearLayout i10 = ms9.i(context, 0);
        i4.addView(i10, x2f.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        o61 o61Var = new o61(rxbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) fi6.M0(2131749201, null));
        spannableStringBuilder.setSpan(new ip2(2131232114, 0), 0, 1, 33);
        o61Var.i(spannableStringBuilder, false, true);
        i10.addView(o61Var, x2f.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        o61 o61Var2 = new o61(rxbVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) fi6.M0(2131749195, null));
        spannableStringBuilder2.setSpan(new ip2(2131232374, 0), 0, 1, 33);
        o61Var2.i(spannableStringBuilder2, false, true);
        i10.addView(o61Var2, x2f.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        vy0[] vy0VarArr = new vy0[1];
        if (z) {
            na1 na1Var = new na1(context, rxbVar);
            na1Var.setGravity(17);
            xyb.X(na1Var, vxb.t6, rxbVar);
            na1Var.setText(" " + fi6.M0(2131749200, null) + " ");
            na1Var.setTextSize(14.0f);
            i4.addView(na1Var, x2f.t(190, -2, 1, 28, 12, 28, 8));
            i2 = i;
            ml7 ml7Var = new ml7(str, i2, vy0VarArr, (byte) 9);
            dd6 a4 = abf.a(context, 14.0f, i8, false, rxbVar);
            a4.setText(bm.G2(bm.Q2(fi6.M0(2131749199, null), -1, 0, ml7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(sm5.a(a4.getText(), a4.getPaint()));
            i4.addView(a4, x2f.t(-1, -2, 17, 32, 8, 32, 12));
            h9f.b(a4, 0.05f, 1.2f);
            b = 1;
            a4.setOnClickListener(new x81(ml7Var, (byte) 1));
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
                rxb rxbVar2 = rxbVar;
                vy0 vy0Var2 = vy0Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        bm.g(strArr2[0]);
                        new m41(vy0Var2.E, rxbVar2).i(fi6.M0(2131748639, null)).j();
                        return;
                    default:
                        bm.g(strArr2[0]);
                        new m41(vy0Var2.E, rxbVar2).i(fi6.M0(2131748639, null)).j();
                        return;
                }
            }
        });
        o61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b2 = b;
                rxb rxbVar2 = rxbVar;
                vy0 vy0Var2 = vy0Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        bm.g(strArr2[0]);
                        new m41(vy0Var2.E, rxbVar2).i(fi6.M0(2131748639, null)).j();
                        return;
                    default:
                        bm.g(strArr2[0]);
                        new m41(vy0Var2.E, rxbVar2).i(fi6.M0(2131748639, null)).j();
                        return;
                }
            }
        });
        final pu puVar = new pu(inputGroupCall, i2, strArr, frameLayout3, a3, vy0Var, rxbVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                vy0 vy0Var2 = vy0.this;
                my0 my0Var = vy0Var2.c;
                rxb rxbVar2 = rxbVar;
                q06 I = q06.I(my0Var, rxbVar2, frameLayout3);
                String M0 = fi6.M0(2131751726, null);
                String[] strArr2 = strArr;
                I.b(2131232113, M0, new xw0(strArr2, vy0Var2, rxbVar2, (byte) 13), false);
                I.b(2131232330, fi6.M0(2131750423, null), new i41(context, strArr2, (byte) 6), false);
                I.m(2131232118, puVar, fi6.M0(2131745662, null), z2, true);
                I.c0();
            }
        });
        o61Var2.setOnClickListener(new hi(context, str, strArr, rxbVar, vy0Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new wg(vy0Var, rxbVar, imageView2, puVar, (byte) 7));
        }
    }

    @Override
    public final k55 B() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        return true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.F6));
        hashSet.add(Integer.valueOf(vxb.V6));
        hashSet.add(Integer.valueOf(vxb.l7));
        hashSet.add(Integer.valueOf(vxb.u6));
        hashSet.add(Integer.valueOf(vxb.O7));
        hashSet.add(Integer.valueOf(vxb.N7));
        hashSet.add(Integer.valueOf(vxb.M7));
        hashSet.add(Integer.valueOf(vxb.L7));
        hashSet.add(Integer.valueOf(vxb.K7));
        hashSet.add(Integer.valueOf(vxb.J7));
        hashSet.add(Integer.valueOf(vxb.I7));
        hashSet.add(Integer.valueOf(vxb.D7));
        hashSet.add(Integer.valueOf(vxb.T8));
        hashSet.add(Integer.valueOf(vxb.R8));
        hashSet.add(Integer.valueOf(vxb.j6));
        hashSet.add(Integer.valueOf(vxb.t9));
        hashSet.add(Integer.valueOf(vxb.u9));
        hashSet.add(Integer.valueOf(vxb.Rl));
        hashSet.add(Integer.valueOf(vxb.v6));
        hashSet.add(Integer.valueOf(vxb.W6));
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.m8));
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
        this.simpleActionBar.setTitle(fi6.M0(2131752571, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 17));
        fva a = this.simpleActionBar.D().a(10, 2131231250);
        this.w = a;
        a.setContentDescription(fi6.M0(2131754834, null));
        this.w.e(4, 2131232063, fi6.M0(2131749043, null));
        this.w.Q(4, getMessagesController().w());
        c8 e = this.w.e(3, 2131232118, fi6.M0(2131751548, null));
        int i2 = vxb.j7;
        e.d(getThemedColor(i2), getThemedColor(i2));
        pjc pjcVar = new pjc(this, new c(this, (byte) 21), new ja1(this), new ja1(this));
        this.c = pjcVar;
        pjcVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.y1();
        this.c.setSectionsDrawBackground(true);
        this.c.h3.r = false;
        ka1 ka1Var = new ka1((byte) 0, context, this);
        this.n = ka1Var;
        this.fragmentView = ka1Var;
        oo4 oo4Var = new oo4(context, null);
        this.h = oo4Var;
        oo4Var.setViewType(8);
        xyb.h(vxb.U6, null, this.h);
        this.h.x = false;
        this.a = new sp0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        pjc pjcVar2 = this.c;
        lb6 lb6Var = new lb6(1, false);
        this.b = lb6Var;
        pjcVar2.setLayoutManager(lb6Var);
        pjc pjcVar3 = this.c;
        if (fi6.a0) {
            i = 1;
        } else {
            i = 2;
        }
        pjcVar3.setVerticalScrollbarPosition(i);
        h27 h27Var = new h27(this.c, this.b);
        this.e = h27Var;
        j45 j45Var = this.glassEngine;
        Objects.requireNonNull(j45Var);
        h27Var.h = new mh0(j45Var, (byte) 26);
        this.n.addView(this.c, x2f.e(-1, -1, 3));
        this.n.addView(this.a, x2f.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().b(this.d));
        this.n.addView(this.d, x2f.e(-1, 0, 48));
        this.c.setOnScrollListener(new la1(this));
        boolean z = this.y;
        sp0 sp0Var = this.a;
        if (z) {
            sp0Var.c();
        } else {
            sp0Var.d();
        }
        tt4 tt4Var = new tt4(this.resourceProvider, context, false);
        this.f = tt4Var;
        tt4Var.c.setImageResource(2131231095);
        this.f.setContentDescription(fi6.M0(2131752609, null));
        this.f.setOnClickListener(new z91(this, (byte) 1));
        this.n.addView(this.f, tt4.b());
        qm3 qm3Var = new qm3(context);
        this.I = qm3Var;
        qm3Var.setPadding(bm.M(11.0f), bm.M(7.0f) + bm.M(14.0f), bm.M(11.0f), bm.M(7.0f) + bm.M(14.0f));
        this.I.setOnAnimatedHeightChangedListener(new aa1(this, (byte) 1));
        qm3 qm3Var2 = this.I;
        rm0 c = getBaseSimpleGlass().c.c(this.I, null, false);
        c.q(g4e.n(this.resourceProvider));
        c.s(bm.M(24.0f));
        c.r(bm.M(7.0f));
        qm3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.J = frameLayout;
        this.I.addView(frameLayout);
        this.I.j(this.J, true, false);
        ma1 ma1Var = new ma1(this, context, this, this.n, this.resourceProvider);
        this.K = ma1Var;
        this.J.addView(ma1Var);
        this.I.setCallFragmentContextView(this.K);
        this.n.addView(this.I, x2f.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new dz(this, (byte) 4));
        if (this.s) {
            View view2 = this.fragmentView;
            ja1 ja1Var = new ja1(this);
            WeakHashMap weakHashMap = jrc.a;
            brc.i(view2, ja1Var);
        }
        return this.fragmentView;
    }

    public final void d0() {
        pjc pjcVar = this.c;
        sw5 sw5Var = this.mSystemInsets;
        oh0.i(pjcVar, sw5Var.b, sw5Var.d, a.getCurrentActionBarHeight() + ((int) this.I.c(bm.M(7.0f))), this.P);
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
        pjc pjcVar = this.c;
        if (pjcVar != null) {
            pjcVar.h3.O(true);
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
            pjc pjcVar = this.c;
            if (i < childCount) {
                View childAt = pjcVar.getChildAt(i);
                if ((childAt instanceof sa1) && (yi2Var = ((sa1) childAt).e) != null) {
                    yi2Var.a(false, z);
                }
                i++;
            } else {
                pjcVar.h3.O(true);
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
    public final ag9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zyb(this.c, 0, new Class[]{kh6.class}, new String[]{"progressBar"}, (Drawable[]) null, (yyb) null, vxb.b6));
        tt4 tt4Var = this.f;
        if (tt4Var != null) {
            arrayList.add(new zyb(tt4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.I9));
            arrayList.add(new zyb(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.J9));
            arrayList.add(new zyb(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.K9));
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
                zuc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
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
    public final k55 j() {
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
                zuc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
            }
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                showDialog(new c43(getParentActivity(), hashSet));
            } else {
                m41.b0(this).g0(tL_error, false);
            }
        }
    }

    public final void k0(zhc zhcVar, View view) {
        int i = zhcVar.d;
        if (i == 2) {
            m0(true);
            e41 J = m41.b0(this).J(2131623990, bm.V2(fi6.M0(2131749179, null)), fi6.M0(2131743443, null), 5000, true, new aa1(this, (byte) 0));
            J.j = 5000;
            J.j();
        } else if (i == 1) {
            l0(this);
        } else {
            Object obj = zhcVar.H;
            boolean z = obj instanceof ta1;
            int i2 = ov7.s;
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
                    bundle.putLong("user_id", xa7.B0((TLRPC.Message) arrayList.get(0)));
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
        wkc userConfig = getUserConfig();
        if (userConfig.X != z) {
            userConfig.X = z;
            userConfig.u(false);
        }
        this.c.h3.O(true);
        fva fvaVar = this.w;
        if (fvaVar != null) {
            fvaVar.Q(4, getMessagesController().w());
        }
        ov7.f(this.currentAccount).k(ov7.T5, new Object[0]);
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
            deVar.S = fi6.M0(2131751548, null);
            deVar.U = fi6.M0(2131751547, null);
        } else {
            deVar.S = fi6.M0(2131751518, null);
            deVar.U = fi6.M0(2131751458, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        dj2 dj2Var = new dj2(getParentActivity(), 1);
        dj2Var.setBackground(vxb.K0(false));
        dj2Var.e(fi6.M0(2131751517, null), "", false, false, false);
        if (fi6.a0) {
            i = bm.M(8.0f);
        } else {
            i = 0;
        }
        if (fi6.a0) {
            M = 0;
        } else {
            M = bm.M(8.0f);
        }
        dj2Var.setPadding(i, 0, M, 0);
        frameLayout.addView(dj2Var, x2f.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        dj2Var.setOnClickListener(new xe(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(fi6.M0(2131751557, null), new vh(this, z, zArr, (byte) 2));
        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            xyb.X(textView, vxb.k7, null);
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
        ij7 messagesController = getMessagesController();
        messagesController.getClass();
        this.G = new ArrayList(messagesController.h.keySet());
        f9d f9dVar = this.O;
        if (f9dVar != null) {
            f9dVar.a();
            this.O = null;
        }
        ov7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        f9d f9dVar2 = new f9d(notificationCenter, this);
        f9dVar2.b(1);
        f9dVar2.b(ov7.v);
        f9dVar2.b(ov7.B2);
        f9dVar2.b(ov7.V);
        f9dVar2.b(ov7.x2);
        this.O = f9dVar2;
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
        f9d f9dVar = this.O;
        if (f9dVar != null) {
            f9dVar.a();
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
                zuc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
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
            zuc.m(user, z2, z3, getParentActivity(), null, getAccountInstance());
            return;
        }
        zuc.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        super.onResume();
        pjc pjcVar = this.c;
        if (pjcVar != null) {
            pjcVar.h3.O(true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            pjc pjcVar = this.c;
            if (pjcVar != null) {
                int childCount = pjcVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof sa1) {
                        ((sa1) childAt).d.A(0);
                    }
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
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
            yua yuaVar = this.simpleActionBar;
            if (yuaVar.e == null) {
                yuaVar.A().c(2, 2131232118, bm.M(54.0f), fi6.M0(2131751557, null));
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
    public final void v() {
        if (this.b.K0() < 15) {
            this.c.D0(0);
            return;
        }
        h27 h27Var = this.e;
        h27Var.b = 1;
        h27Var.d(0, 0, false, false);
    }

    public wa1() {
        this(null);
    }

    @Override
    public final void H() {
    }
}
