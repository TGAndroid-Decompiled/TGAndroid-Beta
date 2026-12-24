package org.telegram.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.UsersSelectActivity;
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements f38, View.OnClickListener {
    public int H;
    public en I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final boolean N;
    public int O;
    public final ArrayList P;
    public boolean Q;
    public boolean R;
    public mv6 S;
    public ArrayList T;
    public lp5 U;
    public int V;
    public int W;
    public le a;
    public wxc b;
    public n7 c;
    public uo9 d;
    public pt4 e;
    public bp5 f;
    public vxc h;
    public txc n;
    public wy4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.S = new mv6();
        this.T = new ArrayList();
        this.N = z;
        this.O = i;
        this.P = arrayList;
        this.y = (byte) 0;
        this.K = true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.Ki));
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.s6));
        hashSet.add(Integer.valueOf(l8c.h6));
        hashSet.add(Integer.valueOf(l8c.Y6));
        hashSet.add(Integer.valueOf(l8c.Z6));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
        hashSet.add(Integer.valueOf(l8c.X5));
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        Object N0;
        int i3;
        float f;
        float f2;
        this.R = false;
        this.Q = false;
        this.T.clear();
        this.S.b();
        this.U = null;
        if (this.y == 1) {
            Activity parentActivity = getParentActivity();
            ?? frameLayout = new FrameLayout(parentActivity);
            frameLayout.a = true;
            frameLayout.b = cn.M(8.0f);
            kp kpVar = new kp(parentActivity, true, true, true);
            frameLayout.c = kpVar;
            int i4 = l8c.u8;
            n9c.U(kpVar, i4, null);
            kpVar.setTextSize(cn.M(18.0f));
            kpVar.setGravity(3);
            kpVar.setTypeface(cn.o());
            kpVar.setPadding(0, cn.M(6.0f), 0, cn.M(12.0f));
            frameLayout.addView(kpVar);
            kp kpVar2 = new kp(parentActivity, true, true, true);
            frameLayout.d = kpVar2;
            kpVar2.setTag(Integer.valueOf(l8c.v8));
            n9c.U(kpVar2, i4, null);
            kpVar2.setTextSize(cn.M(14.0f));
            kpVar2.setGravity(3);
            kpVar2.setPadding(0, 0, cn.M(10.0f), 0);
            frameLayout.addView(kpVar2);
            kpVar.getDrawable().K = true;
            kpVar2.getDrawable().K = true;
            m93 m93Var = m93.f;
            kpVar.b(1.0f, 150L, m93Var);
            kpVar2.b(1.0f, 150L, m93Var);
            frameLayout.setClipChildren(false);
            this.I = frameLayout;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = xo6.a0;
            if (z) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            if (z) {
                f2 = 64.0f;
            } else {
                f2 = 0.0f;
            }
            aVar.addView((View) frameLayout, mgf.d(-1, -1.0f, 0, f, 0.0f, f2, 0.0f));
            this.actionBar.setAllowOverlayTitle(false);
        }
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setAllowOverlayTitle(true);
        byte b = this.y;
        boolean z2 = this.N;
        if (b != 0 && b != 2) {
            if (b == 1) {
                k0();
            }
        } else {
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2) {
                aVar2.setTitle(xo6.M0(2131750728, null));
            } else {
                aVar2.setTitle(xo6.M0(2131750652, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new v49(this, (byte) 29));
        v8 v8Var = new v8(this, context, (byte) 1);
        this.fragmentView = v8Var;
        le leVar = new le(this, context, (byte) 6);
        this.a = leVar;
        leVar.setVerticalScrollBarEnabled(false);
        cn.y3(this.a, l8c.v0(null, l8c.X5, false));
        v8Var.addView(this.a);
        wxc wxcVar = new wxc(this, context);
        this.b = wxcVar;
        this.a.addView(wxcVar, mgf.c(-2.0f, -1));
        this.b.setOnClickListener(new View.OnClickListener(this) {
            public final UsersSelectActivity b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                UsersSelectActivity usersSelectActivity = this.b;
                switch (b2) {
                    case 0:
                        usersSelectActivity.c.clearFocus();
                        usersSelectActivity.c.requestFocus();
                        cn.I3(usersSelectActivity.c);
                        return;
                    default:
                        usersSelectActivity.j0();
                        return;
                }
            }
        });
        n7 n7Var = new n7((byte) 9, context, this);
        this.c = n7Var;
        n7Var.setTextSize(1, 16.0f);
        n9c.A(this.c, l8c.Gi, null);
        n9c.X(this.c, l8c.A6, null);
        n9c.v(this.c, l8c.Hi, null);
        this.c.setCursorWidth(1.5f);
        n7 n7Var2 = this.c;
        n7Var2.setInputType(n7Var2.getInputType() | 176);
        this.c.setSingleLine(true);
        this.c.setBackgroundDrawable(null);
        this.c.setVerticalScrollBarEnabled(false);
        this.c.setHorizontalScrollBarEnabled(false);
        this.c.setTextIsSelectable(false);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setImeOptions(268435462);
        n7 n7Var3 = this.c;
        int i5 = 5;
        if (xo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        n7Var3.setGravity(i | 16);
        this.b.addView(this.c);
        this.c.setHintText(xo6.M0(2131745327, null));
        this.c.setCustomSelectionActionModeCallback(new lf8((byte) 4));
        this.c.setOnKeyListener(new wo5(this, (byte) 1));
        this.c.addTextChangedListener(new os6(this, (byte) 26));
        pt4 pt4Var = new pt4(context, null);
        this.e = pt4Var;
        pt4Var.setViewType(10);
        pt4 pt4Var2 = this.e;
        pt4Var2.x = false;
        pt4Var2.setItemsCount(3);
        pt4 pt4Var3 = this.e;
        int i6 = l8c.A8;
        int i7 = l8c.c6;
        pt4Var3.e(i6, i7, i7);
        v8Var.addView(this.e);
        bp5 bp5Var = new bp5(context, this.e, 1, null, (byte) 2);
        this.f = bp5Var;
        bp5Var.e(j03.r(this.currentAccount).y(), true);
        this.f.d.setText(xo6.M0(2131747789, null));
        v8Var.addView(this.f);
        di6 di6Var = new di6(1, false);
        uo9 uo9Var = new uo9(context, null);
        this.d = uo9Var;
        uo9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        uo9 uo9Var2 = this.d;
        vxc vxcVar = new vxc(this, context);
        this.h = vxcVar;
        uo9Var2.setAdapter(vxcVar);
        this.d.setLayoutManager(di6Var);
        this.d.setVerticalScrollBarEnabled(false);
        uo9 uo9Var3 = this.d;
        if (xo6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        uo9Var3.setVerticalScrollbarPosition(i2);
        this.d.i(new ym3((byte) 16));
        v8Var.addView(this.d);
        this.d.setOnItemClickListener(new k0(this, context, (byte) 25));
        this.d.setOnScrollListener(new ucb(this, (byte) 14));
        this.s = wy4.b();
        wy4 wy4Var = new wy4(this.resourceProvider, context, false);
        this.r = wy4Var;
        wy4Var.setImageResource(2131231204);
        v8Var.addView(this.r, this.s);
        this.r.setOnClickListener(new View.OnClickListener(this) {
            public final UsersSelectActivity b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                UsersSelectActivity usersSelectActivity = this.b;
                switch (b2) {
                    case 0:
                        usersSelectActivity.c.clearFocus();
                        usersSelectActivity.c.requestFocus();
                        cn.I3(usersSelectActivity.c);
                        return;
                    default:
                        usersSelectActivity.j0();
                        return;
                }
            }
        });
        this.r.setContentDescription(xo6.M0(2131747816, null));
        if (!z2) {
            i5 = 3;
        }
        for (int i8 = 1; i8 <= i5; i8++) {
            String str = "non_contacts";
            if (this.y == 2) {
                if (i8 == 1) {
                    str = "existing_chats";
                    i3 = 1;
                } else if (i8 == 2 && !this.M) {
                    str = "new_chats";
                    i3 = 2;
                } else {
                    if (i8 == (!this.M ? 1 : 0) + 2) {
                        str = "contacts";
                        i3 = 4;
                    }
                    i3 = 8;
                }
            } else if (z2) {
                if (i8 == 1) {
                    int i9 = pq7.A5;
                    i3 = 1;
                    str = "contacts";
                } else if (i8 == 2) {
                    int i10 = pq7.A5;
                    i3 = 2;
                } else if (i8 == 3) {
                    int i11 = pq7.A5;
                    str = "groups";
                    i3 = 4;
                } else if (i8 == 4) {
                    int i12 = pq7.A5;
                    str = "channels";
                    i3 = 8;
                } else {
                    int i13 = pq7.A5;
                    str = "bots";
                    i3 = 16;
                }
            } else if (i8 == 1) {
                int i14 = pq7.A5;
                str = "muted";
                i3 = 32;
            } else if (i8 == 2) {
                int i15 = pq7.A5;
                str = "read";
                i3 = 64;
            } else {
                int i16 = pq7.A5;
                str = "archived";
                i3 = 128;
            }
            if ((this.O & i3) != 0) {
                lp5 lp5Var = new lp5(this.c.getContext(), str);
                this.b.a(lp5Var, false);
                lp5Var.setOnClickListener(this);
            }
        }
        ArrayList arrayList = this.P;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i17 = 0; i17 < size; i17++) {
                Long l = (Long) arrayList.get(i17);
                if (l.longValue() > 0) {
                    N0 = getMessagesController().a2(l);
                } else {
                    N0 = getMessagesController().N0(Long.valueOf(-l.longValue()));
                }
                if (N0 != null) {
                    lp5 lp5Var2 = new lp5(this.c.getContext(), N0);
                    this.b.a(lp5Var2, false);
                    lp5Var2.setOnClickListener(this);
                }
            }
        }
        k0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.N) {
            bp5 bp5Var = this.f;
            if (bp5Var != null) {
                bp5Var.e(false, true);
            }
            vxc vxcVar = this.h;
            if (vxcVar != null) {
                vxcVar.f();
            }
        } else if (i == 2) {
            if (this.d != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.d.getChildCount();
                int i3 = pq7.A5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.d.getChildAt(i4);
                        if (childAt instanceof mp5) {
                            ((mp5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == j38.T) {
            removeSelfFromStack();
        }
    }

    public int getContainerHeight() {
        return this.H;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X5));
        arrayList.add(new p9c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.f7));
        arrayList.add(new p9c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.g7));
        arrayList.add(new p9c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.h7));
        arrayList.add(new p9c(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.W6));
        arrayList.add(new p9c(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.b6));
        arrayList.add(new p9c(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Gi));
        arrayList.add(new p9c(this.d, 4, new Class[]{mp5.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, l8c.Ji));
        arrayList.add(new p9c(this.d, 4, new Class[]{mp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.c7));
        arrayList.add(new p9c(this.d, 4, new Class[]{mp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.d7));
        arrayList.add(new p9c(this.d, 4, new Class[]{mp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.e7));
        arrayList.add(new p9c(this.b, 0, new Class[]{lp5.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Li));
        arrayList.add(new p9c(this.b, 0, new Class[]{lp5.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Mi));
        return arrayList;
    }

    public final void h0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.h0():void");
    }

    public final void i0(android.content.Context r17, android.view.View r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.i0(android.content.Context, android.view.View, int):void");
    }

    public final void j0() {
        mv6 mv6Var = this.S;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < mv6Var.m(); i++) {
            if (mv6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(mv6Var.j(i)));
            }
        }
        txc txcVar = this.n;
        if (txcVar != null) {
            txcVar.a(this.O, arrayList);
        }
        finishFragment();
    }

    public final void k0() {
        cx2 cx2Var;
        byte b = this.y;
        if (b == 0) {
            if (getUserConfig().p()) {
                cx2Var = getMessagesController().r4.r1;
            } else {
                cx2Var = getMessagesController().r4.q1;
            }
            int f = cx2Var.f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(xo6.a0("MembersCountZero", null, 2131748255, xo6.G(f, "Chats", new Object[0])));
            } else {
                aVar.setSubtitle(String.format(xo6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
            }
        } else if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            en enVar = this.I;
            if (i2 == 0) {
                enVar.getTitle().c(xo6.M0(2131745221, null), true, true);
                int i3 = this.W;
                en enVar2 = this.I;
                if (i3 > 0) {
                    enVar2.getSubtitleTextView().c(xo6.M0(2131745220, null), true, true);
                    return;
                } else {
                    enVar2.getSubtitleTextView().c(xo6.M0(2131745218, null), true, true);
                    return;
                }
            }
            kp title = enVar.getTitle();
            int i4 = this.x;
            title.setText(xo6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.W;
            en enVar3 = this.I;
            if (i5 > 0) {
                enVar3.getSubtitleTextView().setText(xo6.M0(2131745219, null));
            } else {
                enVar3.getSubtitleTextView().setText(xo6.M0(2131745217, null));
            }
        }
    }

    @Override
    public final void onClick(View view) {
        lp5 lp5Var = (lp5) view;
        if (lp5Var.H) {
            this.U = null;
            this.b.b(lp5Var);
            if (this.y == 2) {
                if (lp5Var.getUid() == -9223372036854775800L) {
                    this.O &= -2;
                } else if (lp5Var.getUid() == -9223372036854775799L) {
                    this.O &= -3;
                } else if (lp5Var.getUid() == Long.MIN_VALUE) {
                    this.O &= -5;
                } else if (lp5Var.getUid() == -9223372036854775807L) {
                    this.O &= -9;
                }
            } else if (lp5Var.getUid() == Long.MIN_VALUE) {
                int i = this.O;
                int i2 = pq7.A5;
                this.O = i & (-2);
            } else if (lp5Var.getUid() == -9223372036854775807L) {
                int i3 = this.O;
                int i4 = pq7.A5;
                this.O = i3 & (-3);
            } else if (lp5Var.getUid() == -9223372036854775806L) {
                int i5 = this.O;
                int i6 = pq7.A5;
                this.O = i5 & (-5);
            } else if (lp5Var.getUid() == -9223372036854775805L) {
                int i7 = this.O;
                int i8 = pq7.A5;
                this.O = i7 & (-9);
            } else if (lp5Var.getUid() == -9223372036854775804L) {
                int i9 = this.O;
                int i10 = pq7.A5;
                this.O = i9 & (-17);
            } else if (lp5Var.getUid() == -9223372036854775803L) {
                int i11 = this.O;
                int i12 = pq7.A5;
                this.O = i11 & (-33);
            } else if (lp5Var.getUid() == -9223372036854775802L) {
                int i13 = this.O;
                int i14 = pq7.A5;
                this.O = i13 & (-65);
            } else if (lp5Var.getUid() == -9223372036854775801L) {
                int i15 = this.O;
                int i16 = pq7.A5;
                this.O = i15 & (-129);
            }
            k0();
            h0();
            return;
        }
        lp5 lp5Var2 = this.U;
        if (lp5Var2 != null) {
            lp5Var2.a();
        }
        this.U = lp5Var;
        lp5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        j38.f(this.currentAccount).b(this, j38.N);
        j38.f(this.currentAccount).b(this, 2);
        j38.f(this.currentAccount).b(this, j38.T);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        j38.f(this.currentAccount).n(this, j38.N);
        j38.f(this.currentAccount).n(this, 2);
        j38.f(this.currentAccount).n(this, j38.T);
    }

    @Override
    public final void onResume() {
        super.onResume();
        n7 n7Var = this.c;
        if (n7Var != null) {
            n7Var.requestFocus();
        }
        cn.Z2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n7 n7Var = this.c;
            if (n7Var != null) {
                n9c.l(n7Var, 34, l8c.Gi, null);
                n9c.v(this.c, l8c.Hi, null);
            }
            uo9 uo9Var = this.d;
            if (uo9Var != null) {
                uo9Var.F1();
            }
            le leVar = this.a;
            if (leVar != null) {
                cn.y3(leVar, l8c.v0(null, l8c.X5, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof lp5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.H = i;
        wxc wxcVar = this.b;
        if (wxcVar != null) {
            wxcVar.requestLayout();
        }
    }
}
