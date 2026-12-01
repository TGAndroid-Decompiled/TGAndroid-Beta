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
public final class w91 extends e implements jr7, lm6 {
    public boolean E;
    public boolean F;
    public ArrayList G;
    public final ArrayList H;
    public bl3 I;
    public FrameLayout J;
    public m91 K;
    public TLRPC.User L;
    public TLRPC.Chat M;
    public Long N;
    public rda O;
    public int P;
    public int Q;
    public float R;
    public int S;
    public uo0 a;
    public b86 b;
    public tec c;
    public View d;
    public lz6 e;
    public yr4 f;
    public sm4 h;
    public k91 n;
    public boolean r;
    public boolean s;
    public rqa w;
    public final ArrayList x;
    public boolean y;

    public w91(Bundle bundle) {
        super(bundle);
        this.r = true;
        this.x = new ArrayList();
        this.H = new ArrayList();
    }

    public static void j0(e eVar) {
        eVar.presentFragment(new q91(et2.l("isCall", true), eVar.getCurrentAccount(), eVar));
    }

    public static void l0(final Context context, int i, TLRPC.InputGroupCall inputGroupCall, String str, final ysb ysbVar, boolean z, final boolean z2) {
        String str2;
        int i2;
        final byte b;
        int i3 = ctb.h5;
        int v0 = ctb.v0(i3, ysbVar);
        final yx0 yx0Var = new yx0(1, ysbVar, context, false);
        yx0Var.o0(v0);
        yx0Var.H(v0);
        yx0Var.p0(i3);
        yx0Var.I(i3);
        final String[] strArr = {str};
        LinearLayout i4 = mm9.i(context, 1);
        i4.setPadding(0, 0, 0, gl.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        i4.addView(frameLayout, uxe.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232792);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, uxe.e(-1, -1, 17));
        int M = gl.M(80.0f);
        int i5 = ctb.Fi;
        ShapeDrawable K = ctb.K(M, ctb.v0(i5, ysbVar));
        wtb M2 = aub.M(i5);
        frameLayout2.setBackground(K);
        aub.j(frameLayout2, K, M2, null, ysbVar);
        frameLayout.addView(frameLayout2, uxe.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231250);
        int i6 = ctb.y6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        aub.s(imageView2, i6, ysbVar, mode);
        int i7 = ctb.i6;
        rf0 f0 = ctb.f0(ctb.v0(i7, ysbVar), 1, -1);
        wtb M3 = aub.M(i7);
        imageView2.setBackground(f0);
        aub.j(imageView2, f0, null, M3, ysbVar);
        if (z2) {
            frameLayout.addView(imageView2, uxe.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i8 = ctb.G6;
        t96 a = u5f.a(context, 20.0f, i8, true, ysbVar);
        a.setText(ve6.M0(2131749218, null));
        a.setGravity(17);
        i4.addView(a, uxe.t(-1, -2, 17, 32, 16, 32, 8));
        t96 a2 = u5f.a(context, 14.0f, i8, false, ysbVar);
        a2.setText(ve6.M0(2131749219, null));
        a2.setGravity(17);
        a2.setMaxWidth(lj5.a(a2.getText(), a2.getPaint()));
        i4.addView(a2, uxe.t(-1, -2, 17, 32, 0, 32, 18));
        if (str.startsWith("https://")) {
            str2 = str.substring(8);
        } else {
            str2 = str;
        }
        final FrameLayout frameLayout3 = new FrameLayout(context);
        f4f.b(frameLayout3, 0.01f, 1.2f);
        int i9 = ctb.a7;
        rf0 Z = ctb.Z(ctb.v0(i9, ysbVar), ctb.v(ctb.v0(i9, ysbVar), ctb.v0(i7, ysbVar)), 12, 12);
        wtb M4 = aub.M(i9);
        wtb p = aub.p(i9, i7);
        frameLayout3.setBackground(Z);
        aub.j(frameLayout3, Z, M4, p, ysbVar);
        i4.addView(frameLayout3, uxe.t(-1, -2, 7, 16, 0, 16, 0));
        t96 a3 = u5f.a(context, 13.0f, i8, false, ysbVar);
        a3.setPadding(gl.M(16.0f), gl.M(14.0f), 0, gl.M(14.0f));
        a3.setText(str2);
        frameLayout3.addView(a3, uxe.d(-1, -1.0f, 119, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(2131231250));
        imageView3.setContentDescription(ve6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        aub.s(imageView3, ctb.r5, ysbVar, mode);
        frameLayout3.addView(imageView3, uxe.e(40, 48, 21));
        LinearLayout i10 = mm9.i(context, 0);
        i4.addView(i10, uxe.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        o51 o51Var = new o51(ysbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) ve6.M0(2131749226, null));
        spannableStringBuilder.setSpan(new zn2(2131232112, 0), 0, 1, 33);
        o51Var.i(spannableStringBuilder, false, true);
        i10.addView(o51Var, uxe.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        o51 o51Var2 = new o51(ysbVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) ve6.M0(2131749220, null));
        spannableStringBuilder2.setSpan(new zn2(2131232372, 0), 0, 1, 33);
        o51Var2.i(spannableStringBuilder2, false, true);
        i10.addView(o51Var2, uxe.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        yx0[] yx0VarArr = new yx0[1];
        if (z) {
            n91 n91Var = new n91(context, ysbVar);
            n91Var.setGravity(17);
            aub.X(n91Var, ctb.z6, ysbVar);
            n91Var.setText(" " + ve6.M0(2131749225, null) + " ");
            n91Var.setTextSize(14.0f);
            i4.addView(n91Var, uxe.t(190, -2, 1, 28, 12, 28, 8));
            i2 = i;
            mi7 mi7Var = new mi7(str, i2, yx0VarArr, (byte) 9);
            t96 a4 = u5f.a(context, 14.0f, i8, false, ysbVar);
            a4.setText(gl.E2(gl.O2(ve6.M0(2131749224, null), -1, 0, mi7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(lj5.a(a4.getText(), a4.getPaint()));
            i4.addView(a4, uxe.t(-1, -2, 17, 32, 8, 32, 12));
            f4f.b(a4, 0.05f, 1.2f);
            b = 0;
            a4.setOnClickListener(new f91(mi7Var, (byte) 0));
        } else {
            i2 = i;
            b = 0;
        }
        yx0Var.N = i4;
        yx0Var.show();
        yx0VarArr[b] = yx0Var;
        frameLayout3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b2 = b;
                ysb ysbVar2 = ysbVar;
                yx0 yx0Var2 = yx0Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        gl.g(strArr2[0]);
                        new p31(yx0Var2.E, ysbVar2).i(ve6.M0(2131748667, null)).j();
                        return;
                    default:
                        gl.g(strArr2[0]);
                        new p31(yx0Var2.E, ysbVar2).i(ve6.M0(2131748667, null)).j();
                        return;
                }
            }
        });
        o51Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b2 = b;
                ysb ysbVar2 = ysbVar;
                yx0 yx0Var2 = yx0Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        gl.g(strArr2[0]);
                        new p31(yx0Var2.E, ysbVar2).i(ve6.M0(2131748667, null)).j();
                        return;
                    default:
                        gl.g(strArr2[0]);
                        new p31(yx0Var2.E, ysbVar2).i(ve6.M0(2131748667, null)).j();
                        return;
                }
            }
        });
        final qt qtVar = new qt(inputGroupCall, i2, strArr, frameLayout3, a3, yx0Var, ysbVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                yx0 yx0Var2 = yx0.this;
                px0 px0Var = yx0Var2.c;
                ysb ysbVar2 = ysbVar;
                ix5 I = ix5.I(px0Var, ysbVar2, frameLayout3);
                String M0 = ve6.M0(2131751724, null);
                String[] strArr2 = strArr;
                I.b(2131232111, M0, new fv0(strArr2, yx0Var2, ysbVar2, (byte) 14), false);
                I.b(2131232328, ve6.M0(2131750425, null), new l31(context, strArr2, (byte) 5), false);
                I.m(2131232116, qtVar, ve6.M0(2131745742, null), z2, true);
                I.c0();
            }
        });
        o51Var2.setOnClickListener(new mh(context, str, strArr, ysbVar, yx0Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new bg(yx0Var, ysbVar, imageView2, qtVar, (byte) 7));
        }
    }

    @Override
    public final h25 A() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final boolean W(MotionEvent motionEvent, boolean z) {
        return true;
    }

    public final void Z(ArrayList arrayList, s91 s91Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        boolean e0 = e0(arrayList);
        ArrayList arrayList2 = this.H;
        if (e0) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList2.remove(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id));
            }
            qh2 qh2Var = s91Var.e;
            if (qh2Var != null) {
                qh2Var.a(false, true);
            }
            n0();
            return;
        }
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Integer valueOf = Integer.valueOf(((TLRPC.Message) arrayList.get(i2)).id);
            if (!arrayList2.contains(valueOf)) {
                arrayList2.add(valueOf);
            }
        }
        qh2 qh2Var2 = s91Var.e;
        if (qh2Var2 != null) {
            qh2Var2.a(true, true);
        }
        n0();
    }

    public final void a0() {
        this.f.setTranslationY(((-this.S) - this.Q) - this.R);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.L6));
        hashSet.add(Integer.valueOf(ctb.b7));
        hashSet.add(Integer.valueOf(ctb.r7));
        hashSet.add(Integer.valueOf(ctb.A6));
        hashSet.add(Integer.valueOf(ctb.U7));
        hashSet.add(Integer.valueOf(ctb.T7));
        hashSet.add(Integer.valueOf(ctb.S7));
        hashSet.add(Integer.valueOf(ctb.R7));
        hashSet.add(Integer.valueOf(ctb.Q7));
        hashSet.add(Integer.valueOf(ctb.P7));
        hashSet.add(Integer.valueOf(ctb.O7));
        hashSet.add(Integer.valueOf(ctb.J7));
        hashSet.add(Integer.valueOf(ctb.Z8));
        hashSet.add(Integer.valueOf(ctb.X8));
        hashSet.add(Integer.valueOf(ctb.p6));
        hashSet.add(Integer.valueOf(ctb.z9));
        hashSet.add(Integer.valueOf(ctb.A9));
        hashSet.add(Integer.valueOf(ctb.Zl));
        hashSet.add(Integer.valueOf(ctb.B6));
        hashSet.add(Integer.valueOf(ctb.c7));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.s8));
    }

    public final void b0() {
        tec tecVar = this.c;
        lt5 lt5Var = this.mSystemInsets;
        pg0.i(tecVar, lt5Var.b, lt5Var.d, a.getCurrentActionBarHeight() + ((int) this.I.c(gl.M(7.0f))), this.P);
        this.d.getLayoutParams().height = this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + this.mSystemInsets.b + ((int) this.I.c(gl.M(7.0f)));
        ((ViewGroup.MarginLayoutParams) this.I.getLayoutParams()).topMargin = (pg0.h(this.mSystemInsets.b) - gl.M(14.0f)) - gl.M(7.0f);
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.setPadding(0, 0, 0, this.S + this.P);
    }

    public final void c0(int i, int i2) {
        if (this.y) {
            return;
        }
        this.y = true;
        uo0 uo0Var = this.a;
        if (uo0Var != null && !this.E) {
            uo0Var.c();
        }
        tec tecVar = this.c;
        if (tecVar != null) {
            tecVar.g3.O(true);
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        tL_messages_search.limit = i2;
        tL_messages_search.peer = new TLRPC.TL_inputPeerEmpty();
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterPhoneCalls();
        tL_messages_search.q = "";
        tL_messages_search.offset_id = i;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_search, new xe(this, (byte) 10), 2), this.classGuid);
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        if (!this.s) {
            this.simpleActionBar.setBackButtonDrawable(new qd0(false));
        }
        this.simpleActionBar.setTitle(ve6.M0(2131752569, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 16));
        rqa a = this.simpleActionBar.F().a(10, 2131231250);
        this.w = a;
        a.setContentDescription(ve6.M0(2131754834, null));
        this.w.e(4, 2131232061, ve6.M0(2131749068, null));
        this.w.Q(4, getMessagesController().w());
        a8 e = this.w.e(3, 2131232116, ve6.M0(2131751546, null));
        int i2 = ctb.p7;
        e.d(getThemedColor(i2), getThemedColor(i2));
        tec tecVar = new tec(this, new c(this, (byte) 21), new j91(this), new j91(this));
        this.c = tecVar;
        tecVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.x1();
        this.c.setSectionsDrawBackground(true);
        this.c.g3.r = false;
        k91 k91Var = new k91((byte) 0, context, this);
        this.n = k91Var;
        this.fragmentView = k91Var;
        sm4 sm4Var = new sm4(context, null);
        this.h = sm4Var;
        sm4Var.setViewType(8);
        aub.h(ctb.a7, null, this.h);
        this.h.x = false;
        this.a = new uo0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        tec tecVar2 = this.c;
        b86 b86Var = new b86(1, false);
        this.b = b86Var;
        tecVar2.setLayoutManager(b86Var);
        tec tecVar3 = this.c;
        if (ve6.a0) {
            i = 1;
        } else {
            i = 2;
        }
        tecVar3.setVerticalScrollbarPosition(i);
        lz6 lz6Var = new lz6(this.c, this.b);
        this.e = lz6Var;
        k15 k15Var = this.glassEngine;
        Objects.requireNonNull(k15Var);
        lz6Var.n = new ng0(k15Var, (byte) 26);
        this.n.addView(this.c, uxe.e(-1, -1, 3));
        this.n.addView(this.a, uxe.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().b(this.d));
        this.n.addView(this.d, uxe.e(-1, 0, 48));
        this.c.setOnScrollListener(new l91(this));
        boolean z = this.y;
        uo0 uo0Var = this.a;
        if (z) {
            uo0Var.c();
        } else {
            uo0Var.d();
        }
        yr4 yr4Var = new yr4(this.resourceProvider, context, false);
        this.f = yr4Var;
        yr4Var.c.setImageResource(2131231095);
        this.f.setContentDescription(ve6.M0(2131752607, null));
        this.f.setOnClickListener(new y81(this, (byte) 1));
        this.n.addView(this.f, yr4.b());
        bl3 bl3Var = new bl3(context);
        this.I = bl3Var;
        bl3Var.setPadding(gl.M(11.0f), gl.M(7.0f) + gl.M(14.0f), gl.M(11.0f), gl.M(7.0f) + gl.M(14.0f));
        this.I.setOnAnimatedHeightChangedListener(new z81(this, (byte) 1));
        bl3 bl3Var2 = this.I;
        ul0 c = getBaseSimpleGlass().c.c(this.I, null, false);
        c.q(hzd.n(this.resourceProvider));
        c.s(gl.M(24.0f));
        c.r(gl.M(7.0f));
        bl3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.J = frameLayout;
        this.I.addView(frameLayout);
        this.I.j(this.J, true, false);
        m91 m91Var = new m91(this, context, this, this.n, this.resourceProvider);
        this.K = m91Var;
        this.J.addView(m91Var);
        this.I.setCallFragmentContextView(this.K);
        this.n.addView(this.I, uxe.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new fy(this, (byte) 4));
        if (this.s) {
            View view2 = this.fragmentView;
            j91 j91Var = new j91(this);
            WeakHashMap weakHashMap = lmc.a;
            dmc.i(view2, j91Var);
        }
        return this.fragmentView;
    }

    public final void d0(boolean z) {
        qh2 qh2Var;
        this.simpleActionBar.M();
        this.H.clear();
        int childCount = this.c.getChildCount();
        int i = 0;
        while (true) {
            tec tecVar = this.c;
            if (i < childCount) {
                View childAt = tecVar.getChildAt(i);
                if ((childAt instanceof s91) && (qh2Var = ((s91) childAt).e) != null) {
                    qh2Var.a(false, z);
                }
                i++;
            } else {
                tecVar.g3.O(true);
                return;
            }
        }
    }

    @Override
    public final void didReceivedNotification(int r18, int r19, java.lang.Object... r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w91.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final boolean e0(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (this.H.contains(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id))) {
                return true;
            }
        }
        return false;
    }

    public final void f0(org.telegram.tgnet.TLObject r18, org.telegram.tgnet.TLRPC.TL_error r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w91.f0(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    public final void g0(hd hdVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        hdVar.dismiss();
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            getMessagesController().j4(groupcall.users, false);
            getMessagesController().c4(groupcall.chats, false);
            if (groupcall.participants.isEmpty()) {
                showDialog(new n23(getParentActivity(), hashSet));
            } else {
                dqc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
            }
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                showDialog(new n23(getParentActivity(), hashSet));
            } else {
                p31.b0(this).g0(tL_error, false);
            }
        }
    }

    @Override
    public final tb9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cub(this.c, 0, new Class[]{ae6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bub) null, ctb.h6));
        yr4 yr4Var = this.f;
        if (yr4Var != null) {
            arrayList.add(new cub(yr4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.O9));
            arrayList.add(new cub(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.P9));
            arrayList.add(new cub(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.Q9));
        }
        return arrayList;
    }

    public final void h0(hd hdVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        hdVar.dismiss();
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            getMessagesController().j4(groupcall.users, false);
            getMessagesController().c4(groupcall.chats, false);
            if (groupcall.participants.isEmpty()) {
                showDialog(new n23(getParentActivity(), hashSet));
            } else {
                dqc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
            }
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                showDialog(new n23(getParentActivity(), hashSet));
            } else {
                p31.b0(this).g0(tL_error, false);
            }
        }
    }

    public final void i0(fdc fdcVar, View view) {
        int i = fdcVar.d;
        if (i == 2) {
            k0(true);
            h31 J = p31.b0(this).J(2131623990, gl.T2(ve6.M0(2131749204, null)), ve6.M0(2131743532, null), 5000, true, new z81(this, (byte) 0));
            J.j = 5000;
            J.j();
        } else if (i == 1) {
            j0(this);
        } else {
            Object obj = fdcVar.H;
            boolean z = obj instanceof t91;
            int i2 = nr7.s;
            if (z) {
                t91 t91Var = (t91) obj;
                ArrayList arrayList = t91Var.c;
                if (this.simpleActionBar.N()) {
                    Z(arrayList, (s91) view);
                } else if (t91Var.a != 0 && !arrayList.isEmpty()) {
                    boolean z2 = t91Var.e;
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList2 = t91Var.b;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayList2.get(i3);
                        i3++;
                        hashSet.add(Long.valueOf(((TLRPC.User) obj2).id));
                    }
                    TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                    tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) arrayList.get(0)).id;
                    hd hdVar = new hd(3, null, getParentActivity());
                    TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                    getgroupcall.call = tL_inputGroupCallInviteMessage;
                    getgroupcall.limit = getMessagesController().l4.F3.f();
                    hdVar.setOnCancelListener(new b91(this, getConnectionsManager().sendRequest(getgroupcall, new a91(this, hdVar, hashSet, tL_inputGroupCallInviteMessage, z2, (byte) 0)), (byte) 0));
                    hdVar.q(600L);
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", a87.B0((TLRPC.Message) arrayList.get(0)));
                    bundle.putInt("message_id", ((TLRPC.Message) arrayList.get(0)).id);
                    getNotificationCenter().k(i2, new Object[0]);
                    presentFragment(new ov1(bundle), this.r);
                }
            } else if (view instanceof v91) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", ((v91) view).c.id);
                getNotificationCenter().k(i2, new Object[0]);
                presentFragment(new ov1(bundle2), this.r);
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final h25 j() {
        return getBaseSimpleGlass().e();
    }

    public final void k0(boolean z) {
        if (z == getUserConfig().X) {
            return;
        }
        bgc userConfig = getUserConfig();
        if (userConfig.X != z) {
            userConfig.X = z;
            userConfig.u(false);
        }
        this.c.g3.O(true);
        rqa rqaVar = this.w;
        if (rqaVar != null) {
            rqaVar.Q(4, getMessagesController().w());
        }
        nr7.f(this.currentAccount).k(nr7.R5, new Object[0]);
    }

    public final void m0(boolean z) {
        int i;
        int M;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        hd hdVar = alertDialog$Builder.a;
        if (z) {
            hdVar.S = ve6.M0(2131751546, null);
            hdVar.U = ve6.M0(2131751545, null);
        } else {
            hdVar.S = ve6.M0(2131751516, null);
            hdVar.U = ve6.M0(2131751456, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        vh2 vh2Var = new vh2(getParentActivity(), 1);
        vh2Var.setBackground(ctb.L0(false));
        vh2Var.e(ve6.M0(2131751515, null), "", false, false, false);
        if (ve6.a0) {
            i = gl.M(8.0f);
        } else {
            i = 0;
        }
        if (ve6.a0) {
            M = 0;
        } else {
            M = gl.M(8.0f);
        }
        vh2Var.setPadding(i, 0, M, 0);
        frameLayout.addView(vh2Var, uxe.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        vh2Var.setOnClickListener(new ce(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(ve6.M0(2131751555, null), new ah(this, z, zArr, (byte) 2));
        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
        showDialog(hdVar);
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            aub.X(textView, ctb.q7, null);
        }
    }

    public final void n0() {
        boolean z;
        boolean N = this.simpleActionBar.N();
        ArrayList arrayList = this.H;
        if (N) {
            z = true;
            if (arrayList.isEmpty()) {
                d0(true);
                return;
            }
        } else {
            kqa kqaVar = this.simpleActionBar;
            if (kqaVar.e == null) {
                kqaVar.A().c(2, 2131232116, gl.M(54.0f), ve6.M0(2131751555, null));
            }
            this.simpleActionBar.g0();
            z = false;
        }
        this.simpleActionBar.Z(arrayList.size(), z);
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.simpleActionBar.N()) {
            if (z) {
                d0(true);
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
        c0(0, 50);
        fg7 messagesController = getMessagesController();
        messagesController.getClass();
        this.G = new ArrayList(messagesController.h.keySet());
        rda rdaVar = this.O;
        if (rdaVar != null) {
            rdaVar.a();
            this.O = null;
        }
        nr7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        rda rdaVar2 = new rda(notificationCenter, this);
        rdaVar2.b(1);
        rdaVar2.b(nr7.v);
        rdaVar2.b(nr7.z2);
        rdaVar2.b(nr7.T);
        rdaVar2.b(nr7.v2);
        this.O = rdaVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.r = bundle.getBoolean("needFinishFragment", true);
            this.s = this.arguments.getBoolean("hasMainTabs", false);
        }
        if (this.s) {
            i = gl.M(72.0f);
        } else {
            i = 0;
        }
        this.P = i;
        if (this.s) {
            i2 = gl.M(64.0f);
        }
        this.Q = i2;
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        rda rdaVar = this.O;
        if (rdaVar != null) {
            rdaVar.a();
            this.O = null;
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.S = i4;
        b0();
        a0();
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
                dqc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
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
            dqc.m(user, z2, z3, getParentActivity(), null, getAccountInstance());
            return;
        }
        dqc.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        super.onResume();
        tec tecVar = this.c;
        if (tecVar != null) {
            tecVar.g3.O(true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            tec tecVar = this.c;
            if (tecVar != null) {
                int childCount = tecVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof s91) {
                        ((s91) childAt).d.z(0);
                    }
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void u() {
        if (this.b.K0() < 15) {
            this.c.C0(0);
            return;
        }
        lz6 lz6Var = this.e;
        lz6Var.b = 1;
        lz6Var.n(0, 0, false, false);
    }

    @Override
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public w91() {
        this(null);
    }
}
