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
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements a38, View.OnClickListener {
    public int H;
    public cn I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final boolean N;
    public int O;
    public final ArrayList P;
    public boolean Q;
    public boolean R;
    public fv6 S;
    public ArrayList T;
    public cp5 U;
    public int V;
    public int W;
    public le a;
    public che b;
    public n7 c;
    public oo9 d;
    public it4 e;
    public so5 f;
    public bhe h;
    public zge n;
    public qy4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.S = new fv6();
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
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.Ki));
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.s6));
        hashSet.add(Integer.valueOf(ord.h6));
        hashSet.add(Integer.valueOf(ord.Y6));
        hashSet.add(Integer.valueOf(ord.Z6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
        hashSet.add(Integer.valueOf(ord.X5));
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        Object O0;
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
            frameLayout.b = an.M(8.0f);
            ip ipVar = new ip(parentActivity, true, true, true);
            frameLayout.c = ipVar;
            int i4 = ord.u8;
            qsd.U(ipVar, i4, null);
            ipVar.setTextSize(an.M(18.0f));
            ipVar.setGravity(3);
            ipVar.setTypeface(an.o());
            ipVar.setPadding(0, an.M(6.0f), 0, an.M(12.0f));
            frameLayout.addView(ipVar);
            ip ipVar2 = new ip(parentActivity, true, true, true);
            frameLayout.d = ipVar2;
            ipVar2.setTag(Integer.valueOf(ord.v8));
            qsd.U(ipVar2, i4, null);
            ipVar2.setTextSize(an.M(14.0f));
            ipVar2.setGravity(3);
            ipVar2.setPadding(0, 0, an.M(10.0f), 0);
            frameLayout.addView(ipVar2);
            ipVar.getDrawable().K = true;
            ipVar2.getDrawable().K = true;
            d93 d93Var = d93.f;
            ipVar.b(1.0f, 150L, d93Var);
            ipVar2.b(1.0f, 150L, d93Var);
            frameLayout.setClipChildren(false);
            this.I = frameLayout;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = qo6.a0;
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
            aVar.addView((View) frameLayout, tzg.d(-1, -1.0f, 0, f, 0.0f, f2, 0.0f));
            this.actionBar.setAllowOverlayTitle(false);
        }
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setAllowOverlayTitle(true);
        byte b = this.y;
        boolean z2 = this.N;
        if (b != 0 && b != 2) {
            if (b == 1) {
                l0();
            }
        } else {
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2) {
                aVar2.setTitle(qo6.M0(2131750728, null));
            } else {
                aVar2.setTitle(qo6.M0(2131750652, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new q49(this, (byte) 29));
        v8 v8Var = new v8(this, context, (byte) 1);
        this.fragmentView = v8Var;
        le leVar = new le(this, context, (byte) 6);
        this.a = leVar;
        leVar.setVerticalScrollBarEnabled(false);
        an.z3(this.a, ord.v0(null, ord.X5, false));
        v8Var.addView(this.a);
        che cheVar = new che(this, context);
        this.b = cheVar;
        this.a.addView(cheVar, tzg.c(-2.0f, -1));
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
                        an.J3(usersSelectActivity.c);
                        return;
                    default:
                        usersSelectActivity.k0();
                        return;
                }
            }
        });
        n7 n7Var = new n7((byte) 9, context, this);
        this.c = n7Var;
        n7Var.setTextSize(1, 16.0f);
        qsd.A(this.c, ord.Gi, null);
        qsd.X(this.c, ord.A6, null);
        qsd.v(this.c, ord.Hi, null);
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
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        n7Var3.setGravity(i | 16);
        this.b.addView(this.c);
        this.c.setHintText(qo6.M0(2131745330, null));
        this.c.setCustomSelectionActionModeCallback(new gf8((byte) 4));
        this.c.setOnKeyListener(new no5(this, (byte) 1));
        this.c.addTextChangedListener(new is6(this, (byte) 27));
        it4 it4Var = new it4(context, null);
        this.e = it4Var;
        it4Var.setViewType(10);
        it4 it4Var2 = this.e;
        it4Var2.x = false;
        it4Var2.setItemsCount(3);
        it4 it4Var3 = this.e;
        int i6 = ord.A8;
        int i7 = ord.c6;
        it4Var3.e(i6, i7, i7);
        v8Var.addView(this.e);
        so5 so5Var = new so5(context, this.e, 1, null, (byte) 2);
        this.f = so5Var;
        so5Var.e(b03.r(this.currentAccount).y(), true);
        this.f.d.setText(qo6.M0(2131747792, null));
        v8Var.addView(this.f);
        xh6 xh6Var = new xh6(1, false);
        oo9 oo9Var = new oo9(context, null);
        this.d = oo9Var;
        oo9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        oo9 oo9Var2 = this.d;
        bhe bheVar = new bhe(this, context);
        this.h = bheVar;
        oo9Var2.setAdapter(bheVar);
        this.d.setLayoutManager(xh6Var);
        this.d.setVerticalScrollBarEnabled(false);
        oo9 oo9Var3 = this.d;
        if (qo6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        oo9Var3.setVerticalScrollbarPosition(i2);
        this.d.i(new rm3((byte) 16));
        v8Var.addView(this.d);
        this.d.setOnItemClickListener(new k0(this, context, (byte) 25));
        this.d.setOnScrollListener(new ncb(this, (byte) 14));
        this.s = qy4.b();
        qy4 qy4Var = new qy4(this.resourceProvider, context, false);
        this.r = qy4Var;
        qy4Var.setImageResource(2131231204);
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
                        an.J3(usersSelectActivity.c);
                        return;
                    default:
                        usersSelectActivity.k0();
                        return;
                }
            }
        });
        this.r.setContentDescription(qo6.M0(2131747819, null));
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
                    int i9 = kq7.A5;
                    i3 = 1;
                    str = "contacts";
                } else if (i8 == 2) {
                    int i10 = kq7.A5;
                    i3 = 2;
                } else if (i8 == 3) {
                    int i11 = kq7.A5;
                    str = "groups";
                    i3 = 4;
                } else if (i8 == 4) {
                    int i12 = kq7.A5;
                    str = "channels";
                    i3 = 8;
                } else {
                    int i13 = kq7.A5;
                    str = "bots";
                    i3 = 16;
                }
            } else if (i8 == 1) {
                int i14 = kq7.A5;
                str = "muted";
                i3 = 32;
            } else if (i8 == 2) {
                int i15 = kq7.A5;
                str = "read";
                i3 = 64;
            } else {
                int i16 = kq7.A5;
                str = "archived";
                i3 = 128;
            }
            if ((this.O & i3) != 0) {
                cp5 cp5Var = new cp5(this.c.getContext(), str);
                this.b.a(cp5Var, false);
                cp5Var.setOnClickListener(this);
            }
        }
        ArrayList arrayList = this.P;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i17 = 0; i17 < size; i17++) {
                Long l = (Long) arrayList.get(i17);
                if (l.longValue() > 0) {
                    O0 = getMessagesController().b2(l);
                } else {
                    O0 = getMessagesController().O0(Long.valueOf(-l.longValue()));
                }
                if (O0 != null) {
                    cp5 cp5Var2 = new cp5(this.c.getContext(), O0);
                    this.b.a(cp5Var2, false);
                    cp5Var2.setOnClickListener(this);
                }
            }
        }
        l0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.N) {
            so5 so5Var = this.f;
            if (so5Var != null) {
                so5Var.e(false, true);
            }
            bhe bheVar = this.h;
            if (bheVar != null) {
                bheVar.f();
            }
        } else if (i == 2) {
            if (this.d != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.d.getChildCount();
                int i3 = kq7.A5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.d.getChildAt(i4);
                        if (childAt instanceof dp5) {
                            ((dp5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == e38.T) {
            removeSelfFromStack();
        }
    }

    public int getContainerHeight() {
        return this.H;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
        arrayList.add(new ssd(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.f7));
        arrayList.add(new ssd(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.g7));
        arrayList.add(new ssd(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.h7));
        arrayList.add(new ssd(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.W6));
        arrayList.add(new ssd(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.b6));
        arrayList.add(new ssd(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Gi));
        arrayList.add(new ssd(this.d, 4, new Class[]{dp5.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, ord.Ji));
        arrayList.add(new ssd(this.d, 4, new Class[]{dp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.c7));
        arrayList.add(new ssd(this.d, 4, new Class[]{dp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.d7));
        arrayList.add(new ssd(this.d, 4, new Class[]{dp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.e7));
        arrayList.add(new ssd(this.b, 0, new Class[]{cp5.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Li));
        arrayList.add(new ssd(this.b, 0, new Class[]{cp5.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Mi));
        return arrayList;
    }

    public final void i0() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.i0():void");
    }

    public final void j0(android.content.Context r17, android.view.View r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.j0(android.content.Context, android.view.View, int):void");
    }

    public final void k0() {
        fv6 fv6Var = this.S;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < fv6Var.m(); i++) {
            if (fv6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(fv6Var.j(i)));
            }
        }
        zge zgeVar = this.n;
        if (zgeVar != null) {
            zgeVar.c(this.O, arrayList);
        }
        finishFragment();
    }

    public final void l0() {
        uw2 uw2Var;
        byte b = this.y;
        if (b == 0) {
            if (getUserConfig().p()) {
                uw2Var = getMessagesController().r4.t1;
            } else {
                uw2Var = getMessagesController().r4.s1;
            }
            int f = uw2Var.f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(qo6.a0("MembersCountZero", null, 2131748258, qo6.G(f, "Chats", new Object[0])));
            } else {
                aVar.setSubtitle(String.format(qo6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
            }
        } else if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            cn cnVar = this.I;
            if (i2 == 0) {
                cnVar.getTitle().c(qo6.M0(2131745224, null), true, true);
                int i3 = this.W;
                cn cnVar2 = this.I;
                if (i3 > 0) {
                    cnVar2.getSubtitleTextView().c(qo6.M0(2131745223, null), true, true);
                    return;
                } else {
                    cnVar2.getSubtitleTextView().c(qo6.M0(2131745221, null), true, true);
                    return;
                }
            }
            ip title = cnVar.getTitle();
            int i4 = this.x;
            title.setText(qo6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.W;
            cn cnVar3 = this.I;
            if (i5 > 0) {
                cnVar3.getSubtitleTextView().setText(qo6.M0(2131745222, null));
            } else {
                cnVar3.getSubtitleTextView().setText(qo6.M0(2131745220, null));
            }
        }
    }

    @Override
    public final void onClick(View view) {
        cp5 cp5Var = (cp5) view;
        if (cp5Var.H) {
            this.U = null;
            this.b.b(cp5Var);
            if (this.y == 2) {
                if (cp5Var.getUid() == -9223372036854775800L) {
                    this.O &= -2;
                } else if (cp5Var.getUid() == -9223372036854775799L) {
                    this.O &= -3;
                } else if (cp5Var.getUid() == Long.MIN_VALUE) {
                    this.O &= -5;
                } else if (cp5Var.getUid() == -9223372036854775807L) {
                    this.O &= -9;
                }
            } else if (cp5Var.getUid() == Long.MIN_VALUE) {
                int i = this.O;
                int i2 = kq7.A5;
                this.O = i & (-2);
            } else if (cp5Var.getUid() == -9223372036854775807L) {
                int i3 = this.O;
                int i4 = kq7.A5;
                this.O = i3 & (-3);
            } else if (cp5Var.getUid() == -9223372036854775806L) {
                int i5 = this.O;
                int i6 = kq7.A5;
                this.O = i5 & (-5);
            } else if (cp5Var.getUid() == -9223372036854775805L) {
                int i7 = this.O;
                int i8 = kq7.A5;
                this.O = i7 & (-9);
            } else if (cp5Var.getUid() == -9223372036854775804L) {
                int i9 = this.O;
                int i10 = kq7.A5;
                this.O = i9 & (-17);
            } else if (cp5Var.getUid() == -9223372036854775803L) {
                int i11 = this.O;
                int i12 = kq7.A5;
                this.O = i11 & (-33);
            } else if (cp5Var.getUid() == -9223372036854775802L) {
                int i13 = this.O;
                int i14 = kq7.A5;
                this.O = i13 & (-65);
            } else if (cp5Var.getUid() == -9223372036854775801L) {
                int i15 = this.O;
                int i16 = kq7.A5;
                this.O = i15 & (-129);
            }
            l0();
            i0();
            return;
        }
        cp5 cp5Var2 = this.U;
        if (cp5Var2 != null) {
            cp5Var2.a();
        }
        this.U = cp5Var;
        cp5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        e38.f(this.currentAccount).b(this, e38.N);
        e38.f(this.currentAccount).b(this, 2);
        e38.f(this.currentAccount).b(this, e38.T);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        e38.f(this.currentAccount).n(this, e38.N);
        e38.f(this.currentAccount).n(this, 2);
        e38.f(this.currentAccount).n(this, e38.T);
    }

    @Override
    public final void onResume() {
        super.onResume();
        n7 n7Var = this.c;
        if (n7Var != null) {
            n7Var.requestFocus();
        }
        an.a3(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n7 n7Var = this.c;
            if (n7Var != null) {
                qsd.l(n7Var, 34, ord.Gi, null);
                qsd.v(this.c, ord.Hi, null);
            }
            oo9 oo9Var = this.d;
            if (oo9Var != null) {
                oo9Var.F1();
            }
            le leVar = this.a;
            if (leVar != null) {
                an.z3(leVar, ord.v0(null, ord.X5, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof cp5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.H = i;
        che cheVar = this.b;
        if (cheVar != null) {
            cheVar.requestLayout();
        }
    }
}
