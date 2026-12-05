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
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements nt7, View.OnClickListener {
    public int E;
    public rl F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final boolean K;
    public int L;
    public final ArrayList M;
    public boolean N;
    public boolean O;
    public lm6 P;
    public ArrayList Q;
    public ch5 R;
    public int S;
    public int T;
    public gd a;
    public sjc b;
    public m7 c;
    public td9 d;
    public vn4 e;
    public rg5 f;
    public rjc h;
    public pjc n;
    public at4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.P = new lm6();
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
        hashSet.add(Integer.valueOf(lvb.T7));
        hashSet.add(Integer.valueOf(lvb.Si));
        hashSet.add(Integer.valueOf(lvb.U7));
        hashSet.add(Integer.valueOf(lvb.S7));
        hashSet.add(Integer.valueOf(lvb.R7));
        hashSet.add(Integer.valueOf(lvb.Q7));
        hashSet.add(Integer.valueOf(lvb.P7));
        hashSet.add(Integer.valueOf(lvb.O7));
        hashSet.add(Integer.valueOf(lvb.J7));
        hashSet.add(Integer.valueOf(lvb.y6));
        hashSet.add(Integer.valueOf(lvb.n6));
        hashSet.add(Integer.valueOf(lvb.e7));
        hashSet.add(Integer.valueOf(lvb.f7));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.i6));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
        hashSet.add(Integer.valueOf(lvb.d6));
    }

    public final void b0(android.content.Context r17, android.view.View r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.b0(android.content.Context, android.view.View, int):void");
    }

    public final void c0() {
        lm6 lm6Var = this.P;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < lm6Var.m(); i++) {
            if (lm6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(lm6Var.j(i)));
            }
        }
        pjc pjcVar = this.n;
        if (pjcVar != null) {
            pjcVar.a(this.L, arrayList);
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
            frameLayout.b = pl.M(8.0f);
            vn vnVar = new vn(parentActivity, true, true, true);
            frameLayout.c = vnVar;
            int i5 = lvb.A8;
            jwb.U(vnVar, i5, null);
            vnVar.setTextSize(pl.M(18.0f));
            vnVar.setGravity(3);
            vnVar.setTypeface(pl.o());
            vnVar.setPadding(0, pl.M(6.0f), 0, pl.M(12.0f));
            frameLayout.addView(vnVar);
            vn vnVar2 = new vn(parentActivity, true, true, true);
            frameLayout.d = vnVar2;
            vnVar2.setTag(Integer.valueOf(lvb.B8));
            jwb.U(vnVar2, i5, null);
            vnVar2.setTextSize(pl.M(14.0f));
            vnVar2.setGravity(3);
            vnVar2.setPadding(0, 0, pl.M(10.0f), 0);
            frameLayout.addView(vnVar2);
            vnVar.getDrawable().K = true;
            vnVar2.getDrawable().K = true;
            j63 j63Var = j63.f;
            vnVar.b(1.0f, 150L, j63Var);
            vnVar2.b(1.0f, 150L, j63Var);
            frameLayout.setClipChildren(false);
            this.F = frameLayout;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = ag6.a0;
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
            aVar.addView((View) frameLayout, j0f.d(-1, -1.0f, 0, f, 0.0f, f2, 0.0f));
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
                aVar2.setTitle(ag6.M0(2131750762, null));
            } else {
                aVar2.setTitle(ag6.M0(2131750686, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new ku8(this, (byte) 26));
        t8 t8Var = new t8(this, context, (byte) 2);
        this.fragmentView = t8Var;
        gd gdVar = new gd(this, context, (byte) 6);
        this.a = gdVar;
        gdVar.setVerticalScrollBarEnabled(false);
        pl.w3(this.a, lvb.w0(null, lvb.d6, false));
        t8Var.addView(this.a);
        sjc sjcVar = new sjc(this, context);
        this.b = sjcVar;
        this.a.addView(sjcVar, j0f.c(-2.0f, -1));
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
                        pl.G3(usersSelectActivity.c);
                        return;
                    default:
                        usersSelectActivity.c0();
                        return;
                }
            }
        });
        m7 m7Var = new m7((byte) 9, context, this);
        this.c = m7Var;
        m7Var.setTextSize(1, 16.0f);
        jwb.A(this.c, lvb.Oi, null);
        jwb.X(this.c, lvb.G6, null);
        jwb.v(this.c, lvb.Pi, null);
        this.c.setCursorWidth(1.5f);
        m7 m7Var2 = this.c;
        m7Var2.setInputType(m7Var2.getInputType() | 176);
        this.c.setSingleLine(true);
        this.c.setBackgroundDrawable(null);
        this.c.setVerticalScrollBarEnabled(false);
        this.c.setHorizontalScrollBarEnabled(false);
        this.c.setTextIsSelectable(false);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setImeOptions(268435462);
        m7 m7Var3 = this.c;
        if (ag6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        m7Var3.setGravity(i | 16);
        this.b.addView(this.c);
        this.c.setHintText(ag6.M0(2131745440, null));
        this.c.setCustomSelectionActionModeCallback(new y48((byte) 4));
        this.c.setOnKeyListener(new mg5(this, (byte) 1));
        this.c.addTextChangedListener(new am6(this, (byte) 23));
        vn4 vn4Var = new vn4(context, null);
        this.e = vn4Var;
        vn4Var.setViewType(10);
        vn4 vn4Var2 = this.e;
        vn4Var2.x = false;
        vn4Var2.setItemsCount(3);
        vn4 vn4Var3 = this.e;
        int i6 = lvb.G8;
        int i7 = lvb.i6;
        vn4Var3.e(i6, i7, i7);
        t8Var.addView(this.e);
        rg5 rg5Var = new rg5(context, this.e, 1, null, (byte) 2);
        this.f = rg5Var;
        rg5Var.e(ix2.r(this.currentAccount).y(), true);
        this.f.d.setText(ag6.M0(2131747901, null));
        t8Var.addView(this.f);
        g96 g96Var = new g96(1, false);
        td9 td9Var = new td9(context, null);
        this.d = td9Var;
        td9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        td9 td9Var2 = this.d;
        rjc rjcVar = new rjc(this, context);
        this.h = rjcVar;
        td9Var2.setAdapter(rjcVar);
        this.d.setLayoutManager(g96Var);
        this.d.setVerticalScrollBarEnabled(false);
        td9 td9Var3 = this.d;
        if (ag6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        td9Var3.setVerticalScrollbarPosition(i2);
        this.d.i(new bs1((byte) 16));
        t8Var.addView(this.d);
        this.d.setOnItemClickListener(new l0(this, context, (byte) 24));
        this.d.setOnScrollListener(new p6b(this, (byte) 10));
        this.s = at4.b();
        at4 at4Var = new at4(this.resourceProvider, context, false);
        this.r = at4Var;
        at4Var.setImageResource(2131231201);
        t8Var.addView(this.r, this.s);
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
                        pl.G3(usersSelectActivity.c);
                        return;
                    default:
                        usersSelectActivity.c0();
                        return;
                }
            }
        });
        this.r.setContentDescription(ag6.M0(2131747928, null));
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
                    int i9 = kh7.u5;
                    i4 = 1;
                    str = "contacts";
                } else if (i8 == 2) {
                    int i10 = kh7.u5;
                    i4 = 2;
                } else if (i8 == 3) {
                    int i11 = kh7.u5;
                    str = "groups";
                    i4 = 4;
                } else if (i8 == 4) {
                    int i12 = kh7.u5;
                    str = "channels";
                    i4 = 8;
                } else {
                    int i13 = kh7.u5;
                    str = "bots";
                    i4 = 16;
                }
            } else if (i8 == 1) {
                int i14 = kh7.u5;
                str = "muted";
                i4 = 32;
            } else if (i8 == 2) {
                int i15 = kh7.u5;
                str = "read";
                i4 = 64;
            } else {
                int i16 = kh7.u5;
                str = "archived";
                i4 = 128;
            }
            if ((this.L & i4) != 0) {
                ch5 ch5Var = new ch5(this.c.getContext(), str);
                this.b.a(ch5Var, false);
                ch5Var.setOnClickListener(this);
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
                    ch5 ch5Var2 = new ch5(this.c.getContext(), M0);
                    this.b.a(ch5Var2, false);
                    ch5Var2.setOnClickListener(this);
                }
            }
        }
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        yt2 yt2Var;
        byte b = this.y;
        if (b == 0) {
            if (getUserConfig().p()) {
                yt2Var = getMessagesController().n4.n1;
            } else {
                yt2Var = getMessagesController().n4.m1;
            }
            int f = yt2Var.f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(ag6.a0("MembersCountZero", null, 2131748362, ag6.G(f, "Chats", new Object[0])));
            } else {
                aVar.setSubtitle(String.format(ag6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
            }
        } else if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            rl rlVar = this.F;
            if (i2 == 0) {
                rlVar.getTitle().c(ag6.M0(2131745340, null), true, true);
                int i3 = this.T;
                rl rlVar2 = this.F;
                if (i3 > 0) {
                    rlVar2.getSubtitleTextView().c(ag6.M0(2131745339, null), true, true);
                    return;
                } else {
                    rlVar2.getSubtitleTextView().c(ag6.M0(2131745337, null), true, true);
                    return;
                }
            }
            vn title = rlVar.getTitle();
            int i4 = this.x;
            title.setText(ag6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.T;
            rl rlVar3 = this.F;
            if (i5 > 0) {
                rlVar3.getSubtitleTextView().setText(ag6.M0(2131745338, null));
            } else {
                rlVar3.getSubtitleTextView().setText(ag6.M0(2131745336, null));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.N) {
            rg5 rg5Var = this.f;
            if (rg5Var != null) {
                rg5Var.e(false, true);
            }
            rjc rjcVar = this.h;
            if (rjcVar != null) {
                rjcVar.f();
            }
        } else if (i == 2) {
            if (this.d != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.d.getChildCount();
                int i3 = kh7.u5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.d.getChildAt(i4);
                        if (childAt instanceof dh5) {
                            ((dh5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == rt7.T) {
            removeSelfFromStack();
        }
    }

    public int getContainerHeight() {
        return this.E;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lwb(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.d6));
        arrayList.add(new lwb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.l7));
        arrayList.add(new lwb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.m7));
        arrayList.add(new lwb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.n7));
        arrayList.add(new lwb(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.c7));
        arrayList.add(new lwb(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.h6));
        arrayList.add(new lwb(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Oi));
        arrayList.add(new lwb(this.d, 4, new Class[]{dh5.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, lvb.Ri));
        arrayList.add(new lwb(this.d, 4, new Class[]{dh5.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.i7));
        arrayList.add(new lwb(this.d, 4, new Class[]{dh5.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.j7));
        arrayList.add(new lwb(this.d, 4, new Class[]{dh5.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.k7));
        arrayList.add(new lwb(this.b, 0, new Class[]{ch5.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Ti));
        arrayList.add(new lwb(this.b, 0, new Class[]{ch5.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Ui));
        return arrayList;
    }

    @Override
    public final void onClick(View view) {
        ch5 ch5Var = (ch5) view;
        if (ch5Var.E) {
            this.R = null;
            this.b.b(ch5Var);
            if (this.y == 2) {
                if (ch5Var.getUid() == -9223372036854775800L) {
                    this.L &= -2;
                } else if (ch5Var.getUid() == -9223372036854775799L) {
                    this.L &= -3;
                } else if (ch5Var.getUid() == Long.MIN_VALUE) {
                    this.L &= -5;
                } else if (ch5Var.getUid() == -9223372036854775807L) {
                    this.L &= -9;
                }
            } else if (ch5Var.getUid() == Long.MIN_VALUE) {
                int i = this.L;
                int i2 = kh7.u5;
                this.L = i & (-2);
            } else if (ch5Var.getUid() == -9223372036854775807L) {
                int i3 = this.L;
                int i4 = kh7.u5;
                this.L = i3 & (-3);
            } else if (ch5Var.getUid() == -9223372036854775806L) {
                int i5 = this.L;
                int i6 = kh7.u5;
                this.L = i5 & (-5);
            } else if (ch5Var.getUid() == -9223372036854775805L) {
                int i7 = this.L;
                int i8 = kh7.u5;
                this.L = i7 & (-9);
            } else if (ch5Var.getUid() == -9223372036854775804L) {
                int i9 = this.L;
                int i10 = kh7.u5;
                this.L = i9 & (-17);
            } else if (ch5Var.getUid() == -9223372036854775803L) {
                int i11 = this.L;
                int i12 = kh7.u5;
                this.L = i11 & (-33);
            } else if (ch5Var.getUid() == -9223372036854775802L) {
                int i13 = this.L;
                int i14 = kh7.u5;
                this.L = i13 & (-65);
            } else if (ch5Var.getUid() == -9223372036854775801L) {
                int i15 = this.L;
                int i16 = kh7.u5;
                this.L = i15 & (-129);
            }
            d0();
            a0();
            return;
        }
        ch5 ch5Var2 = this.R;
        if (ch5Var2 != null) {
            ch5Var2.a();
        }
        this.R = ch5Var;
        ch5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        rt7.f(this.currentAccount).b(this, rt7.N);
        rt7.f(this.currentAccount).b(this, 2);
        rt7.f(this.currentAccount).b(this, rt7.T);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rt7.f(this.currentAccount).n(this, rt7.N);
        rt7.f(this.currentAccount).n(this, 2);
        rt7.f(this.currentAccount).n(this, rt7.T);
    }

    @Override
    public final void onResume() {
        super.onResume();
        m7 m7Var = this.c;
        if (m7Var != null) {
            m7Var.requestFocus();
        }
        pl.X2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            m7 m7Var = this.c;
            if (m7Var != null) {
                jwb.l(m7Var, 34, lvb.Oi, null);
                jwb.v(this.c, lvb.Pi, null);
            }
            td9 td9Var = this.d;
            if (td9Var != null) {
                td9Var.D1();
            }
            gd gdVar = this.a;
            if (gdVar != null) {
                pl.w3(gdVar, lvb.w0(null, lvb.d6, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof ch5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.E = i;
        sjc sjcVar = this.b;
        if (sjcVar != null) {
            sjcVar.requestLayout();
        }
    }
}
