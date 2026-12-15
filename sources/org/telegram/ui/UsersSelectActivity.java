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
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements qv7, View.OnClickListener {
    public int E;
    public dm F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final boolean K;
    public int L;
    public final ArrayList M;
    public boolean N;
    public boolean O;
    public wo6 P;
    public ArrayList Q;
    public lj5 R;
    public int S;
    public int T;
    public jd a;
    public omc b;
    public n7 c;
    public gg9 d;
    public ro4 e;
    public bj5 f;
    public nmc h;
    public lmc n;
    public wt4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.P = new wo6();
        this.Q = new ArrayList();
        this.K = z;
        this.L = i;
        this.M = arrayList;
        this.y = (byte) 0;
        this.H = true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.N7));
        hashSet.add(Integer.valueOf(gyb.Ki));
        hashSet.add(Integer.valueOf(gyb.O7));
        hashSet.add(Integer.valueOf(gyb.M7));
        hashSet.add(Integer.valueOf(gyb.L7));
        hashSet.add(Integer.valueOf(gyb.K7));
        hashSet.add(Integer.valueOf(gyb.J7));
        hashSet.add(Integer.valueOf(gyb.I7));
        hashSet.add(Integer.valueOf(gyb.D7));
        hashSet.add(Integer.valueOf(gyb.s6));
        hashSet.add(Integer.valueOf(gyb.h6));
        hashSet.add(Integer.valueOf(gyb.Y6));
        hashSet.add(Integer.valueOf(gyb.Z6));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.c6));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.m8));
        hashSet.add(Integer.valueOf(gyb.X5));
    }

    public final void b0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.b0():void");
    }

    public final void c0(android.content.Context r17, android.view.View r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.c0(android.content.Context, android.view.View, int):void");
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        Object M0;
        int i3;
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
            frameLayout.b = bm.M(8.0f);
            jo joVar = new jo(parentActivity, true, true, true);
            frameLayout.c = joVar;
            int i4 = gyb.u8;
            izb.U(joVar, i4, null);
            joVar.setTextSize(bm.M(18.0f));
            joVar.setGravity(3);
            joVar.setTypeface(bm.o());
            joVar.setPadding(0, bm.M(6.0f), 0, bm.M(12.0f));
            frameLayout.addView(joVar);
            jo joVar2 = new jo(parentActivity, true, true, true);
            frameLayout.d = joVar2;
            joVar2.setTag(Integer.valueOf(gyb.v8));
            izb.U(joVar2, i4, null);
            joVar2.setTextSize(bm.M(14.0f));
            joVar2.setGravity(3);
            joVar2.setPadding(0, 0, bm.M(10.0f), 0);
            frameLayout.addView(joVar2);
            joVar.getDrawable().K = true;
            joVar2.getDrawable().K = true;
            f73 f73Var = f73.f;
            joVar.b(1.0f, 150L, f73Var);
            joVar2.b(1.0f, 150L, f73Var);
            frameLayout.setClipChildren(false);
            this.F = frameLayout;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = ki6.a0;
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
            aVar.addView((View) frameLayout, l3f.d(-1, -1.0f, 0, f, 0.0f, f2, 0.0f));
            this.actionBar.setAllowOverlayTitle(false);
        }
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        byte b = this.y;
        boolean z2 = this.K;
        if (b != 0 && b != 2) {
            if (b == 1) {
                e0();
            }
        } else {
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2) {
                aVar2.setTitle(ki6.M0(2131750764, null));
            } else {
                aVar2.setTitle(ki6.M0(2131750688, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new rw8(this, (byte) 26));
        v8 v8Var = new v8(this, context, (byte) 1);
        this.fragmentView = v8Var;
        jd jdVar = new jd(this, context, (byte) 6);
        this.a = jdVar;
        jdVar.setVerticalScrollBarEnabled(false);
        bm.x3(this.a, gyb.v0(null, gyb.X5, false));
        v8Var.addView(this.a);
        omc omcVar = new omc(this, context);
        this.b = omcVar;
        this.a.addView(omcVar, l3f.c(-2.0f, -1));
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
                        bm.H3(usersSelectActivity.c);
                        return;
                    default:
                        usersSelectActivity.d0();
                        return;
                }
            }
        });
        n7 n7Var = new n7((byte) 9, context, this);
        this.c = n7Var;
        n7Var.setTextSize(1, 16.0f);
        izb.A(this.c, gyb.Gi, null);
        izb.X(this.c, gyb.A6, null);
        izb.v(this.c, gyb.Hi, null);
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
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        n7Var3.setGravity(i | 16);
        this.b.addView(this.c);
        this.c.setHintText(ki6.M0(2131745408, null));
        this.c.setCustomSelectionActionModeCallback(new i78((byte) 4));
        this.c.setOnKeyListener(new wi5(this, (byte) 1));
        this.c.addTextChangedListener(new sm6(this, (byte) 25));
        ro4 ro4Var = new ro4(context, null);
        this.e = ro4Var;
        ro4Var.setViewType(10);
        ro4 ro4Var2 = this.e;
        ro4Var2.x = false;
        ro4Var2.setItemsCount(3);
        ro4 ro4Var3 = this.e;
        int i6 = gyb.A8;
        int i7 = gyb.c6;
        ro4Var3.e(i6, i7, i7);
        v8Var.addView(this.e);
        bj5 bj5Var = new bj5(context, this.e, 1, null, (byte) 2);
        this.f = bj5Var;
        bj5Var.e(by2.r(this.currentAccount).y(), true);
        this.f.d.setText(ki6.M0(2131747869, null));
        v8Var.addView(this.f);
        qb6 qb6Var = new qb6(1, false);
        gg9 gg9Var = new gg9(context, null);
        this.d = gg9Var;
        gg9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        gg9 gg9Var2 = this.d;
        nmc nmcVar = new nmc(this, context);
        this.h = nmcVar;
        gg9Var2.setAdapter(nmcVar);
        this.d.setLayoutManager(qb6Var);
        this.d.setVerticalScrollBarEnabled(false);
        gg9 gg9Var3 = this.d;
        if (ki6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        gg9Var3.setVerticalScrollbarPosition(i2);
        this.d.i(new js1((byte) 17));
        v8Var.addView(this.d);
        this.d.setOnItemClickListener(new l0(this, context, (byte) 24));
        this.d.setOnScrollListener(new r8b(this, (byte) 11));
        this.s = wt4.b();
        wt4 wt4Var = new wt4(this.resourceProvider, context, false);
        this.r = wt4Var;
        wt4Var.setImageResource(2131231201);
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
                        bm.H3(usersSelectActivity.c);
                        return;
                    default:
                        usersSelectActivity.d0();
                        return;
                }
            }
        });
        this.r.setContentDescription(ki6.M0(2131747896, null));
        if (!z2) {
            i5 = 3;
        }
        for (int i8 = 1; i8 <= i5; i8++) {
            String str = "non_contacts";
            if (this.y == 2) {
                if (i8 == 1) {
                    str = "existing_chats";
                    i3 = 1;
                } else if (i8 == 2 && !this.J) {
                    str = "new_chats";
                    i3 = 2;
                } else {
                    if (i8 == (!this.J ? 1 : 0) + 2) {
                        str = "contacts";
                        i3 = 4;
                    }
                    i3 = 8;
                }
            } else if (z2) {
                if (i8 == 1) {
                    int i9 = oj7.w5;
                    i3 = 1;
                    str = "contacts";
                } else if (i8 == 2) {
                    int i10 = oj7.w5;
                    i3 = 2;
                } else if (i8 == 3) {
                    int i11 = oj7.w5;
                    str = "groups";
                    i3 = 4;
                } else if (i8 == 4) {
                    int i12 = oj7.w5;
                    str = "channels";
                    i3 = 8;
                } else {
                    int i13 = oj7.w5;
                    str = "bots";
                    i3 = 16;
                }
            } else if (i8 == 1) {
                int i14 = oj7.w5;
                str = "muted";
                i3 = 32;
            } else if (i8 == 2) {
                int i15 = oj7.w5;
                str = "read";
                i3 = 64;
            } else {
                int i16 = oj7.w5;
                str = "archived";
                i3 = 128;
            }
            if ((this.L & i3) != 0) {
                lj5 lj5Var = new lj5(this.c.getContext(), str);
                this.b.a(lj5Var, false);
                lj5Var.setOnClickListener(this);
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
                    lj5 lj5Var2 = new lj5(this.c.getContext(), M0);
                    this.b.a(lj5Var2, false);
                    lj5Var2.setOnClickListener(this);
                }
            }
        }
        e0();
        return this.fragmentView;
    }

    public final void d0() {
        wo6 wo6Var = this.P;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < wo6Var.m(); i++) {
            if (wo6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(wo6Var.j(i)));
            }
        }
        lmc lmcVar = this.n;
        if (lmcVar != null) {
            lmcVar.a(this.L, arrayList);
        }
        finishFragment();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.N) {
            bj5 bj5Var = this.f;
            if (bj5Var != null) {
                bj5Var.e(false, true);
            }
            nmc nmcVar = this.h;
            if (nmcVar != null) {
                nmcVar.f();
            }
        } else if (i == 2) {
            if (this.d != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.d.getChildCount();
                int i3 = oj7.w5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.d.getChildAt(i4);
                        if (childAt instanceof mj5) {
                            ((mj5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == uv7.T) {
            removeSelfFromStack();
        }
    }

    public final void e0() {
        su2 su2Var;
        byte b = this.y;
        if (b == 0) {
            if (getUserConfig().p()) {
                su2Var = getMessagesController().n4.l1;
            } else {
                su2Var = getMessagesController().n4.k1;
            }
            int f = su2Var.f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(ki6.a0("MembersCountZero", null, 2131748337, ki6.G(f, "Chats", new Object[0])));
            } else {
                aVar.setSubtitle(String.format(ki6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
            }
        } else if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            dm dmVar = this.F;
            if (i2 == 0) {
                dmVar.getTitle().c(ki6.M0(2131745302, null), true, true);
                int i3 = this.T;
                dm dmVar2 = this.F;
                if (i3 > 0) {
                    dmVar2.getSubtitleTextView().c(ki6.M0(2131745301, null), true, true);
                    return;
                } else {
                    dmVar2.getSubtitleTextView().c(ki6.M0(2131745299, null), true, true);
                    return;
                }
            }
            jo title = dmVar.getTitle();
            int i4 = this.x;
            title.setText(ki6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.T;
            dm dmVar3 = this.F;
            if (i5 > 0) {
                dmVar3.getSubtitleTextView().setText(ki6.M0(2131745300, null));
            } else {
                dmVar3.getSubtitleTextView().setText(ki6.M0(2131745298, null));
            }
        }
    }

    public int getContainerHeight() {
        return this.E;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kzb(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.X5));
        arrayList.add(new kzb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.f7));
        arrayList.add(new kzb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.g7));
        arrayList.add(new kzb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.h7));
        arrayList.add(new kzb(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.W6));
        arrayList.add(new kzb(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.b6));
        arrayList.add(new kzb(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Gi));
        arrayList.add(new kzb(this.d, 4, new Class[]{mj5.class}, new String[]{"textView"}, (Drawable[]) null, (jzb) null, gyb.Ji));
        arrayList.add(new kzb(this.d, 4, new Class[]{mj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.c7));
        arrayList.add(new kzb(this.d, 4, new Class[]{mj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.d7));
        arrayList.add(new kzb(this.d, 4, new Class[]{mj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.e7));
        arrayList.add(new kzb(this.b, 0, new Class[]{lj5.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Li));
        arrayList.add(new kzb(this.b, 0, new Class[]{lj5.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Mi));
        return arrayList;
    }

    @Override
    public final void onClick(View view) {
        lj5 lj5Var = (lj5) view;
        if (lj5Var.E) {
            this.R = null;
            this.b.b(lj5Var);
            if (this.y == 2) {
                if (lj5Var.getUid() == -9223372036854775800L) {
                    this.L &= -2;
                } else if (lj5Var.getUid() == -9223372036854775799L) {
                    this.L &= -3;
                } else if (lj5Var.getUid() == Long.MIN_VALUE) {
                    this.L &= -5;
                } else if (lj5Var.getUid() == -9223372036854775807L) {
                    this.L &= -9;
                }
            } else if (lj5Var.getUid() == Long.MIN_VALUE) {
                int i = this.L;
                int i2 = oj7.w5;
                this.L = i & (-2);
            } else if (lj5Var.getUid() == -9223372036854775807L) {
                int i3 = this.L;
                int i4 = oj7.w5;
                this.L = i3 & (-3);
            } else if (lj5Var.getUid() == -9223372036854775806L) {
                int i5 = this.L;
                int i6 = oj7.w5;
                this.L = i5 & (-5);
            } else if (lj5Var.getUid() == -9223372036854775805L) {
                int i7 = this.L;
                int i8 = oj7.w5;
                this.L = i7 & (-9);
            } else if (lj5Var.getUid() == -9223372036854775804L) {
                int i9 = this.L;
                int i10 = oj7.w5;
                this.L = i9 & (-17);
            } else if (lj5Var.getUid() == -9223372036854775803L) {
                int i11 = this.L;
                int i12 = oj7.w5;
                this.L = i11 & (-33);
            } else if (lj5Var.getUid() == -9223372036854775802L) {
                int i13 = this.L;
                int i14 = oj7.w5;
                this.L = i13 & (-65);
            } else if (lj5Var.getUid() == -9223372036854775801L) {
                int i15 = this.L;
                int i16 = oj7.w5;
                this.L = i15 & (-129);
            }
            e0();
            b0();
            return;
        }
        lj5 lj5Var2 = this.R;
        if (lj5Var2 != null) {
            lj5Var2.a();
        }
        this.R = lj5Var;
        lj5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        uv7.f(this.currentAccount).b(this, uv7.N);
        uv7.f(this.currentAccount).b(this, 2);
        uv7.f(this.currentAccount).b(this, uv7.T);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        uv7.f(this.currentAccount).n(this, uv7.N);
        uv7.f(this.currentAccount).n(this, 2);
        uv7.f(this.currentAccount).n(this, uv7.T);
    }

    @Override
    public final void onResume() {
        super.onResume();
        n7 n7Var = this.c;
        if (n7Var != null) {
            n7Var.requestFocus();
        }
        bm.Y2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n7 n7Var = this.c;
            if (n7Var != null) {
                izb.l(n7Var, 34, gyb.Gi, null);
                izb.v(this.c, gyb.Hi, null);
            }
            gg9 gg9Var = this.d;
            if (gg9Var != null) {
                gg9Var.E1();
            }
            jd jdVar = this.a;
            if (jdVar != null) {
                bm.x3(jdVar, gyb.v0(null, gyb.X5, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof lj5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.E = i;
        omc omcVar = this.b;
        if (omcVar != null) {
            omcVar.requestLayout();
        }
    }
}
