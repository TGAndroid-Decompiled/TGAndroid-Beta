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
public class UsersSelectActivity extends org.telegram.ui.ActionBar.e implements hq7, View.OnClickListener {
    public int E;
    public jl F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final boolean K;
    public int L;
    public final ArrayList M;
    public boolean N;
    public boolean O;
    public ik6 P;
    public ArrayList Q;
    public bf5 R;
    public int S;
    public int T;
    public yc a;
    public agc b;
    public l7 c;
    public ra9 d;
    public ul4 e;
    public qe5 f;
    public zfc h;
    public xfc n;
    public br4 r;
    public FrameLayout.LayoutParams s;
    public boolean w;
    public int x;
    public byte y;

    public UsersSelectActivity(int i, ArrayList arrayList, boolean z) {
        super(null);
        this.P = new ik6();
        this.Q = new ArrayList();
        this.K = z;
        this.L = i;
        this.M = arrayList;
        this.y = (byte) 0;
        this.H = true;
    }

    public final void Z() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.Z():void");
    }

    public final void a0(android.content.Context r17, android.view.View r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.UsersSelectActivity.a0(android.content.Context, android.view.View, int):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.Si));
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.y6));
        hashSet.add(Integer.valueOf(xrb.n6));
        hashSet.add(Integer.valueOf(xrb.e7));
        hashSet.add(Integer.valueOf(xrb.f7));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
        hashSet.add(Integer.valueOf(xrb.d6));
    }

    public final void b0() {
        ik6 ik6Var = this.P;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < ik6Var.m(); i++) {
            if (ik6Var.j(i) > -9223372036854775799L) {
                arrayList.add(Long.valueOf(ik6Var.j(i)));
            }
        }
        xfc xfcVar = this.n;
        if (xfcVar != null) {
            xfcVar.a(this.L, arrayList);
        }
        finishFragment();
    }

    public final void c0() {
        ns2 ns2Var;
        byte b = this.y;
        if (b == 0) {
            if (getUserConfig().p()) {
                ns2Var = getMessagesController().l4.l1;
            } else {
                ns2Var = getMessagesController().l4.k1;
            }
            int f = ns2Var.f();
            int i = this.x;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (i == 0) {
                aVar.setSubtitle(xd6.a0("MembersCountZero", null, 2131748365, xd6.G(f, "Chats", new Object[0])));
            } else {
                aVar.setSubtitle(String.format(xd6.J0(i, "MembersCountSelected"), Integer.valueOf(this.x), Integer.valueOf(f)));
            }
        } else if (b == 1) {
            this.actionBar.setTitle("");
            this.actionBar.setSubtitle("");
            int i2 = this.x;
            jl jlVar = this.F;
            if (i2 == 0) {
                jlVar.getTitle().c(xd6.M0(2131745388, null), true, true);
                int i3 = this.T;
                jl jlVar2 = this.F;
                if (i3 > 0) {
                    jlVar2.getSubtitleTextView().c(xd6.M0(2131745387, null), true, true);
                    return;
                } else {
                    jlVar2.getSubtitleTextView().c(xd6.M0(2131745385, null), true, true);
                    return;
                }
            }
            in title = jlVar.getTitle();
            int i4 = this.x;
            title.setText(xd6.G(i4, "Chats", Integer.valueOf(i4)));
            int i5 = this.T;
            jl jlVar3 = this.F;
            if (i5 > 0) {
                jlVar3.getSubtitleTextView().setText(xd6.M0(2131745386, null));
            } else {
                jlVar3.getSubtitleTextView().setText(xd6.M0(2131745384, null));
            }
        }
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
            frameLayout.b = hl.M(8.0f);
            in inVar = new in(parentActivity, true, true, true);
            frameLayout.c = inVar;
            int i4 = xrb.A8;
            vsb.U(inVar, i4, null);
            inVar.setTextSize(hl.M(18.0f));
            inVar.setGravity(3);
            inVar.setTypeface(hl.o());
            inVar.setPadding(0, hl.M(6.0f), 0, hl.M(12.0f));
            frameLayout.addView(inVar);
            in inVar2 = new in(parentActivity, true, true, true);
            frameLayout.d = inVar2;
            inVar2.setTag(Integer.valueOf(xrb.B8));
            vsb.U(inVar2, i4, null);
            inVar2.setTextSize(hl.M(14.0f));
            inVar2.setGravity(3);
            inVar2.setPadding(0, 0, hl.M(10.0f), 0);
            frameLayout.addView(inVar2);
            inVar.getDrawable().K = true;
            inVar2.getDrawable().K = true;
            v43 v43Var = v43.f;
            inVar.b(1.0f, 150L, v43Var);
            inVar2.b(1.0f, 150L, v43Var);
            frameLayout.setClipChildren(false);
            this.F = frameLayout;
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            boolean z = xd6.a0;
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
            aVar.addView((View) frameLayout, rwe.d(-1, -1.0f, 0, f, 0.0f, f2, 0.0f));
            this.actionBar.setAllowOverlayTitle(false);
        }
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        byte b = this.y;
        boolean z2 = this.K;
        if (b != 0 && b != 2) {
            if (b == 1) {
                c0();
            }
        } else {
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (z2) {
                aVar2.setTitle(xd6.M0(2131750762, null));
            } else {
                aVar2.setTitle(xd6.M0(2131750686, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new fr8(this, (byte) 27));
        s8 s8Var = new s8(this, context, (byte) 2);
        this.fragmentView = s8Var;
        yc ycVar = new yc(this, context, (byte) 6);
        this.a = ycVar;
        ycVar.setVerticalScrollBarEnabled(false);
        hl.v3(this.a, xrb.w0(null, xrb.d6, false));
        s8Var.addView(this.a);
        agc agcVar = new agc(this, context);
        this.b = agcVar;
        this.a.addView(agcVar, rwe.c(-2.0f, -1));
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
                        hl.F3(usersSelectActivity.c);
                        return;
                    default:
                        usersSelectActivity.b0();
                        return;
                }
            }
        });
        l7 l7Var = new l7((byte) 9, context, this);
        this.c = l7Var;
        l7Var.setTextSize(1, 16.0f);
        vsb.A(this.c, xrb.Oi, null);
        vsb.X(this.c, xrb.G6, null);
        vsb.v(this.c, xrb.Pi, null);
        this.c.setCursorWidth(1.5f);
        l7 l7Var2 = this.c;
        l7Var2.setInputType(l7Var2.getInputType() | 176);
        this.c.setSingleLine(true);
        this.c.setBackgroundDrawable(null);
        this.c.setVerticalScrollBarEnabled(false);
        this.c.setHorizontalScrollBarEnabled(false);
        this.c.setTextIsSelectable(false);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setImeOptions(268435462);
        l7 l7Var3 = this.c;
        int i5 = 5;
        if (xd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        l7Var3.setGravity(i | 16);
        this.b.addView(this.c);
        this.c.setHintText(xd6.M0(2131745488, null));
        this.c.setCustomSelectionActionModeCallback(new w18((byte) 4));
        this.c.setOnKeyListener(new le5(this, (byte) 1));
        this.c.addTextChangedListener(new xj6(this, (byte) 23));
        ul4 ul4Var = new ul4(context, null);
        this.e = ul4Var;
        ul4Var.setViewType(10);
        ul4 ul4Var2 = this.e;
        ul4Var2.x = false;
        ul4Var2.setItemsCount(3);
        ul4 ul4Var3 = this.e;
        int i6 = xrb.G8;
        int i7 = xrb.i6;
        ul4Var3.e(i6, i7, i7);
        s8Var.addView(this.e);
        qe5 qe5Var = new qe5(context, this.e, 1, null, (byte) 2);
        this.f = qe5Var;
        qe5Var.e(wv2.r(this.currentAccount).y(), true);
        this.f.d.setText(xd6.M0(2131747946, null));
        s8Var.addView(this.f);
        e76 e76Var = new e76(1, false);
        ra9 ra9Var = new ra9(context, null);
        this.d = ra9Var;
        ra9Var.setFastScrollEnabled(0);
        this.d.setEmptyView(this.f);
        ra9 ra9Var2 = this.d;
        zfc zfcVar = new zfc(this, context);
        this.h = zfcVar;
        ra9Var2.setAdapter(zfcVar);
        this.d.setLayoutManager(e76Var);
        this.d.setVerticalScrollBarEnabled(false);
        ra9 ra9Var3 = this.d;
        if (xd6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        ra9Var3.setVerticalScrollbarPosition(i2);
        this.d.i(new dr1((byte) 16));
        s8Var.addView(this.d);
        this.d.setOnItemClickListener(new l0(this, context, (byte) 24));
        this.d.setOnScrollListener(new c8b(this, (byte) 8));
        this.s = br4.b();
        br4 br4Var = new br4(this.resourceProvider, context, false);
        this.r = br4Var;
        br4Var.setImageResource(2131231201);
        s8Var.addView(this.r, this.s);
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
                        hl.F3(usersSelectActivity.c);
                        return;
                    default:
                        usersSelectActivity.b0();
                        return;
                }
            }
        });
        this.r.setContentDescription(xd6.M0(2131747973, null));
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
                    int i9 = ef7.s5;
                    i3 = 1;
                    str = "contacts";
                } else if (i8 == 2) {
                    int i10 = ef7.s5;
                    i3 = 2;
                } else if (i8 == 3) {
                    int i11 = ef7.s5;
                    str = "groups";
                    i3 = 4;
                } else if (i8 == 4) {
                    int i12 = ef7.s5;
                    str = "channels";
                    i3 = 8;
                } else {
                    int i13 = ef7.s5;
                    str = "bots";
                    i3 = 16;
                }
            } else if (i8 == 1) {
                int i14 = ef7.s5;
                str = "muted";
                i3 = 32;
            } else if (i8 == 2) {
                int i15 = ef7.s5;
                str = "read";
                i3 = 64;
            } else {
                int i16 = ef7.s5;
                str = "archived";
                i3 = 128;
            }
            if ((this.L & i3) != 0) {
                bf5 bf5Var = new bf5(this.c.getContext(), str);
                this.b.a(bf5Var, false);
                bf5Var.setOnClickListener(this);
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
                    bf5 bf5Var2 = new bf5(this.c.getContext(), M0);
                    this.b.a(bf5Var2, false);
                    bf5Var2.setOnClickListener(this);
                }
            }
        }
        c0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.N) {
            qe5 qe5Var = this.f;
            if (qe5Var != null) {
                qe5Var.e(false, true);
            }
            zfc zfcVar = this.h;
            if (zfcVar != null) {
                zfcVar.f();
            }
        } else if (i == 2) {
            if (this.d != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.d.getChildCount();
                int i3 = ef7.s5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.d.getChildAt(i4);
                        if (childAt instanceof df5) {
                            ((df5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == lq7.R) {
            removeSelfFromStack();
        }
    }

    public int getContainerHeight() {
        return this.E;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.a, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.d6));
        arrayList.add(new xsb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.l7));
        arrayList.add(new xsb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.m7));
        arrayList.add(new xsb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.n7));
        arrayList.add(new xsb(this.f, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.c7));
        arrayList.add(new xsb(this.f, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.h6));
        arrayList.add(new xsb(this.c, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Oi));
        arrayList.add(new xsb(this.d, 4, new Class[]{df5.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, xrb.Ri));
        arrayList.add(new xsb(this.d, 4, new Class[]{df5.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.i7));
        arrayList.add(new xsb(this.d, 4, new Class[]{df5.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.j7));
        arrayList.add(new xsb(this.d, 4, new Class[]{df5.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.k7));
        arrayList.add(new xsb(this.b, 0, new Class[]{bf5.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Ti));
        arrayList.add(new xsb(this.b, 0, new Class[]{bf5.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Ui));
        return arrayList;
    }

    @Override
    public final void onClick(View view) {
        bf5 bf5Var = (bf5) view;
        if (bf5Var.E) {
            this.R = null;
            this.b.b(bf5Var);
            if (this.y == 2) {
                if (bf5Var.getUid() == -9223372036854775800L) {
                    this.L &= -2;
                } else if (bf5Var.getUid() == -9223372036854775799L) {
                    this.L &= -3;
                } else if (bf5Var.getUid() == Long.MIN_VALUE) {
                    this.L &= -5;
                } else if (bf5Var.getUid() == -9223372036854775807L) {
                    this.L &= -9;
                }
            } else if (bf5Var.getUid() == Long.MIN_VALUE) {
                int i = this.L;
                int i2 = ef7.s5;
                this.L = i & (-2);
            } else if (bf5Var.getUid() == -9223372036854775807L) {
                int i3 = this.L;
                int i4 = ef7.s5;
                this.L = i3 & (-3);
            } else if (bf5Var.getUid() == -9223372036854775806L) {
                int i5 = this.L;
                int i6 = ef7.s5;
                this.L = i5 & (-5);
            } else if (bf5Var.getUid() == -9223372036854775805L) {
                int i7 = this.L;
                int i8 = ef7.s5;
                this.L = i7 & (-9);
            } else if (bf5Var.getUid() == -9223372036854775804L) {
                int i9 = this.L;
                int i10 = ef7.s5;
                this.L = i9 & (-17);
            } else if (bf5Var.getUid() == -9223372036854775803L) {
                int i11 = this.L;
                int i12 = ef7.s5;
                this.L = i11 & (-33);
            } else if (bf5Var.getUid() == -9223372036854775802L) {
                int i13 = this.L;
                int i14 = ef7.s5;
                this.L = i13 & (-65);
            } else if (bf5Var.getUid() == -9223372036854775801L) {
                int i15 = this.L;
                int i16 = ef7.s5;
                this.L = i15 & (-129);
            }
            c0();
            Z();
            return;
        }
        bf5 bf5Var2 = this.R;
        if (bf5Var2 != null) {
            bf5Var2.a();
        }
        this.R = bf5Var;
        bf5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        lq7.f(this.currentAccount).b(this, lq7.N);
        lq7.f(this.currentAccount).b(this, 2);
        lq7.f(this.currentAccount).b(this, lq7.R);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        lq7.f(this.currentAccount).n(this, lq7.N);
        lq7.f(this.currentAccount).n(this, 2);
        lq7.f(this.currentAccount).n(this, lq7.R);
    }

    @Override
    public final void onResume() {
        super.onResume();
        l7 l7Var = this.c;
        if (l7Var != null) {
            l7Var.requestFocus();
        }
        hl.W2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            l7 l7Var = this.c;
            if (l7Var != null) {
                vsb.l(l7Var, 34, xrb.Oi, null);
                vsb.v(this.c, xrb.Pi, null);
            }
            ra9 ra9Var = this.d;
            if (ra9Var != null) {
                ra9Var.A1();
            }
            yc ycVar = this.a;
            if (ycVar != null) {
                hl.v3(ycVar, xrb.w0(null, xrb.d6, false));
            }
            if (this.b != null) {
                for (int i = 0; i < this.b.getChildCount(); i++) {
                    View childAt = this.b.getChildAt(i);
                    if (childAt instanceof bf5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public void setContainerHeight(int i) {
        this.E = i;
        agc agcVar = this.b;
        if (agcVar != null) {
            agcVar.requestLayout();
        }
    }
}
