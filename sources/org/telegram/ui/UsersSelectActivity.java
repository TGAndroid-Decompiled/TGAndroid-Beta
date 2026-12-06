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
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements ut7, View.OnClickListener {
    public int E;
    public wl F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final boolean K;
    public int L;
    public final ArrayList M;
    public boolean N;
    public boolean O;
    public qm6 P;
    public ArrayList Q;
    public ih5 R;
    public int S;
    public int T;
    public kd a;
    public zjc b;
    public n7 c;
    public ce9 d;
    public wn4 e;
    public xg5 f;
    public yjc h;
    public wjc n;
    public ct4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.P = new qm6();
        this.Q = new ArrayList();
        this.K = z;
        this.L = i;
        this.M = arrayList;
        this.y = (byte) 0;
        this.H = true;
    }

    public final void a0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.a0():void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.Qi));
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.y6));
        hashSet.add(Integer.valueOf(svb.n6));
        hashSet.add(Integer.valueOf(svb.e7));
        hashSet.add(Integer.valueOf(svb.f7));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
        hashSet.add(Integer.valueOf(svb.d6));
    }

    public final void b0(android.content.Context r17, android.view.View r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.b0(android.content.Context, android.view.View, int):void");
    }

    public final void c0() {
        qm6 qm6Var = this.P;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < qm6Var.m(); i++) {
            if (qm6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(qm6Var.j(i)));
            }
        }
        wjc wjcVar = this.n;
        if (wjcVar != null) {
            wjcVar.d(this.L, arrayList);
        }
        finishFragment();
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        int i3;
        Object M0;
        int i4;
        float f;
        float f2;
        this.O = false;
        this.N = false;
        this.Q.clear();
        this.P.b();
        this.R = null;
        if (this.y == 1) {
            Activity parentActivity = getParentActivity();
            ?? frameLayout = new FrameLayout(parentActivity);
            frameLayout.a = true;
            frameLayout.b = ul.M(8.0f);
            ao aoVar = new ao(parentActivity, true, true, true);
            frameLayout.c = aoVar;
            int i5 = svb.A8;
            qwb.U(aoVar, i5, null);
            aoVar.setTextSize(ul.M(18.0f));
            aoVar.setGravity(3);
            aoVar.setTypeface(ul.o());
            aoVar.setPadding(0, ul.M(6.0f), 0, ul.M(12.0f));
            frameLayout.addView(aoVar);
            ao aoVar2 = new ao(parentActivity, true, true, true);
            frameLayout.d = aoVar2;
            aoVar2.setTag(Integer.valueOf(svb.B8));
            qwb.U(aoVar2, i5, null);
            aoVar2.setTextSize(ul.M(14.0f));
            aoVar2.setGravity(3);
            aoVar2.setPadding(0, 0, ul.M(10.0f), 0);
            frameLayout.addView(aoVar2);
            aoVar.getDrawable().K = true;
            aoVar2.getDrawable().K = true;
            n63 n63Var = n63.f;
            aoVar.b(1.0f, 150L, n63Var);
            aoVar2.b(1.0f, 150L, n63Var);
            frameLayout.setClipChildren(false);
            this.F = frameLayout;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = fg6.a0;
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
            aVar.addView((View) frameLayout, n0f.d(-1, -1.0f, 0, f, 0.0f, f2, 0.0f));
            this.actionBar.setAllowOverlayTitle(false);
        }
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        byte b = this.y;
        boolean z2 = this.K;
        if (b != 0 && b != 2) {
            if (b == 1) {
                d0();
            }
        } else {
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2) {
                aVar2.setTitle(fg6.M0(2131750763, null));
            } else {
                aVar2.setTitle(fg6.M0(2131750687, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new qu8(this, (byte) 26));
        u8 u8Var = new u8(this, context, (byte) 2);
        this.fragmentView = u8Var;
        kd kdVar = new kd(this, context, (byte) 6);
        this.a = kdVar;
        kdVar.setVerticalScrollBarEnabled(false);
        ul.w3(this.a, svb.x0(null, svb.d6, false));
        u8Var.addView(this.a);
        zjc zjcVar = new zjc(this, context);
        this.b = zjcVar;
        this.a.addView(zjcVar, n0f.c(-2.0f, -1));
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
                        ul.G3(usersSelectActivity.c);
                        return;
                    default:
                        usersSelectActivity.c0();
                        return;
                }
            }
        });
        n7 n7Var = new n7((byte) 9, context, this);
        this.c = n7Var;
        n7Var.setTextSize(1, 16.0f);
        qwb.A(this.c, svb.Mi, null);
        qwb.X(this.c, svb.G6, null);
        qwb.v(this.c, svb.Ni, null);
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
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        n7Var3.setGravity(i | 16);
        this.b.addView(this.c);
        this.c.setHintText(fg6.M0(2131745441, null));
        this.c.setCustomSelectionActionModeCallback(new f58((byte) 4));
        this.c.setOnKeyListener(new sg5(this, (byte) 1));
        this.c.addTextChangedListener(new fm6(this, (byte) 23));
        wn4 wn4Var = new wn4(context, null);
        this.e = wn4Var;
        wn4Var.setViewType(10);
        wn4 wn4Var2 = this.e;
        wn4Var2.x = false;
        wn4Var2.setItemsCount(3);
        wn4 wn4Var3 = this.e;
        int i6 = svb.G8;
        int i7 = svb.i6;
        wn4Var3.e(i6, i7, i7);
        u8Var.addView(this.e);
        xg5 xg5Var = new xg5(context, this.e, 1, null, (byte) 2);
        this.f = xg5Var;
        xg5Var.e(nx2.r(this.currentAccount).y(), true);
        this.f.d.setText(fg6.M0(2131747902, null));
        u8Var.addView(this.f);
        l96 l96Var = new l96(1, false);
        ce9 ce9Var = new ce9(context, null);
        this.d = ce9Var;
        ce9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        ce9 ce9Var2 = this.d;
        yjc yjcVar = new yjc(this, context);
        this.h = yjcVar;
        ce9Var2.setAdapter(yjcVar);
        this.d.setLayoutManager(l96Var);
        this.d.setVerticalScrollBarEnabled(false);
        ce9 ce9Var3 = this.d;
        if (fg6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        ce9Var3.setVerticalScrollbarPosition(i2);
        this.d.i(new hs1((byte) 16));
        u8Var.addView(this.d);
        this.d.setOnItemClickListener(new l0(this, context, (byte) 24));
        this.d.setOnScrollListener(new y6b(this, (byte) 10));
        this.s = ct4.b();
        ct4 ct4Var = new ct4(this.resourceProvider, context, false);
        this.r = ct4Var;
        ct4Var.setImageResource(2131231201);
        u8Var.addView(this.r, this.s);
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
                        ul.G3(usersSelectActivity.c);
                        return;
                    default:
                        usersSelectActivity.c0();
                        return;
                }
            }
        });
        this.r.setContentDescription(fg6.M0(2131747929, null));
        if (z2) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        for (int i8 = 1; i8 <= i3; i8++) {
            String str = "non_contacts";
            if (this.y == 2) {
                if (i8 == 1) {
                    str = "existing_chats";
                    i4 = 1;
                } else if (i8 == 2 && !this.J) {
                    str = "new_chats";
                    i4 = 2;
                } else {
                    if (i8 == (!this.J ? 1 : 0) + 2) {
                        str = "contacts";
                        i4 = 4;
                    }
                    i4 = 8;
                }
            } else if (z2) {
                if (i8 == 1) {
                    int i9 = qh7.w5;
                    i4 = 1;
                    str = "contacts";
                } else if (i8 == 2) {
                    int i10 = qh7.w5;
                    i4 = 2;
                } else if (i8 == 3) {
                    int i11 = qh7.w5;
                    str = "groups";
                    i4 = 4;
                } else if (i8 == 4) {
                    int i12 = qh7.w5;
                    str = "channels";
                    i4 = 8;
                } else {
                    int i13 = qh7.w5;
                    str = "bots";
                    i4 = 16;
                }
            } else if (i8 == 1) {
                int i14 = qh7.w5;
                str = "muted";
                i4 = 32;
            } else if (i8 == 2) {
                int i15 = qh7.w5;
                str = "read";
                i4 = 64;
            } else {
                int i16 = qh7.w5;
                str = "archived";
                i4 = 128;
            }
            if ((this.L & i4) != 0) {
                ih5 ih5Var = new ih5(this.c.getContext(), str);
                this.b.a(ih5Var, false);
                ih5Var.setOnClickListener(this);
            }
        }
        ArrayList arrayList = this.M;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i17 = 0; i17 < size; i17++) {
                Long l = (Long) arrayList.get(i17);
                if (l.longValue() > 0) {
                    M0 = getMessagesController().X1(l);
                } else {
                    M0 = getMessagesController().M0(Long.valueOf(-l.longValue()));
                }
                if (M0 != null) {
                    ih5 ih5Var2 = new ih5(this.c.getContext(), M0);
                    this.b.a(ih5Var2, false);
                    ih5Var2.setOnClickListener(this);
                }
            }
        }
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        cu2 cu2Var;
        byte b = this.y;
        if (b == 0) {
            if (getUserConfig().p()) {
                cu2Var = getMessagesController().n4.n1;
            } else {
                cu2Var = getMessagesController().n4.m1;
            }
            int f = cu2Var.f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(fg6.a0("MembersCountZero", null, 2131748363, fg6.G(f, "Chats", new Object[0])));
            } else {
                aVar.setSubtitle(String.format(fg6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
            }
        } else if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            wl wlVar = this.F;
            if (i2 == 0) {
                wlVar.getTitle().c(fg6.M0(2131745341, null), true, true);
                int i3 = this.T;
                wl wlVar2 = this.F;
                if (i3 > 0) {
                    wlVar2.getSubtitleTextView().c(fg6.M0(2131745340, null), true, true);
                    return;
                } else {
                    wlVar2.getSubtitleTextView().c(fg6.M0(2131745338, null), true, true);
                    return;
                }
            }
            ao title = wlVar.getTitle();
            int i4 = this.x;
            title.setText(fg6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.T;
            wl wlVar3 = this.F;
            if (i5 > 0) {
                wlVar3.getSubtitleTextView().setText(fg6.M0(2131745339, null));
            } else {
                wlVar3.getSubtitleTextView().setText(fg6.M0(2131745337, null));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.N) {
            xg5 xg5Var = this.f;
            if (xg5Var != null) {
                xg5Var.e(false, true);
            }
            yjc yjcVar = this.h;
            if (yjcVar != null) {
                yjcVar.f();
            }
        } else if (i == 2) {
            if (this.d != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.d.getChildCount();
                int i3 = qh7.w5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.d.getChildAt(i4);
                        if (childAt instanceof jh5) {
                            ((jh5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == yt7.T) {
            removeSelfFromStack();
        }
    }

    public int getContainerHeight() {
        return this.E;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.d6));
        arrayList.add(new swb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.l7));
        arrayList.add(new swb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.m7));
        arrayList.add(new swb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.n7));
        arrayList.add(new swb(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.c7));
        arrayList.add(new swb(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.h6));
        arrayList.add(new swb(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Mi));
        arrayList.add(new swb(this.d, 4, new Class[]{jh5.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, svb.Pi));
        arrayList.add(new swb(this.d, 4, new Class[]{jh5.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.i7));
        arrayList.add(new swb(this.d, 4, new Class[]{jh5.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.j7));
        arrayList.add(new swb(this.d, 4, new Class[]{jh5.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.k7));
        arrayList.add(new swb(this.b, 0, new Class[]{ih5.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Ri));
        arrayList.add(new swb(this.b, 0, new Class[]{ih5.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Si));
        return arrayList;
    }

    @Override
    public final void onClick(View view) {
        ih5 ih5Var = (ih5) view;
        if (ih5Var.E) {
            this.R = null;
            this.b.b(ih5Var);
            if (this.y == 2) {
                if (ih5Var.getUid() == -9223372036854775800L) {
                    this.L &= -2;
                } else if (ih5Var.getUid() == -9223372036854775799L) {
                    this.L &= -3;
                } else if (ih5Var.getUid() == Long.MIN_VALUE) {
                    this.L &= -5;
                } else if (ih5Var.getUid() == -9223372036854775807L) {
                    this.L &= -9;
                }
            } else if (ih5Var.getUid() == Long.MIN_VALUE) {
                int i = this.L;
                int i2 = qh7.w5;
                this.L = i & (-2);
            } else if (ih5Var.getUid() == -9223372036854775807L) {
                int i3 = this.L;
                int i4 = qh7.w5;
                this.L = i3 & (-3);
            } else if (ih5Var.getUid() == -9223372036854775806L) {
                int i5 = this.L;
                int i6 = qh7.w5;
                this.L = i5 & (-5);
            } else if (ih5Var.getUid() == -9223372036854775805L) {
                int i7 = this.L;
                int i8 = qh7.w5;
                this.L = i7 & (-9);
            } else if (ih5Var.getUid() == -9223372036854775804L) {
                int i9 = this.L;
                int i10 = qh7.w5;
                this.L = i9 & (-17);
            } else if (ih5Var.getUid() == -9223372036854775803L) {
                int i11 = this.L;
                int i12 = qh7.w5;
                this.L = i11 & (-33);
            } else if (ih5Var.getUid() == -9223372036854775802L) {
                int i13 = this.L;
                int i14 = qh7.w5;
                this.L = i13 & (-65);
            } else if (ih5Var.getUid() == -9223372036854775801L) {
                int i15 = this.L;
                int i16 = qh7.w5;
                this.L = i15 & (-129);
            }
            d0();
            a0();
            return;
        }
        ih5 ih5Var2 = this.R;
        if (ih5Var2 != null) {
            ih5Var2.a();
        }
        this.R = ih5Var;
        ih5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        yt7.f(this.currentAccount).b(this, yt7.N);
        yt7.f(this.currentAccount).b(this, 2);
        yt7.f(this.currentAccount).b(this, yt7.T);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yt7.f(this.currentAccount).n(this, yt7.N);
        yt7.f(this.currentAccount).n(this, 2);
        yt7.f(this.currentAccount).n(this, yt7.T);
    }

    @Override
    public final void onResume() {
        super.onResume();
        n7 n7Var = this.c;
        if (n7Var != null) {
            n7Var.requestFocus();
        }
        ul.X2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n7 n7Var = this.c;
            if (n7Var != null) {
                qwb.l(n7Var, 34, svb.Mi, null);
                qwb.v(this.c, svb.Ni, null);
            }
            ce9 ce9Var = this.d;
            if (ce9Var != null) {
                ce9Var.E1();
            }
            kd kdVar = this.a;
            if (kdVar != null) {
                ul.w3(kdVar, svb.x0(null, svb.d6, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof ih5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.E = i;
        zjc zjcVar = this.b;
        if (zjcVar != null) {
            zjcVar.requestLayout();
        }
    }
}
